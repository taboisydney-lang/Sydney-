package com.example.data.remote

import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import kotlinx.coroutines.delay
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import java.util.concurrent.TimeUnit

sealed interface StkPaymentResult {
    data class Confirmed(val invoiceId: String) : StkPaymentResult
    data class Failed(val message: String) : StkPaymentResult
}

object KenyaPhoneValidator {
    fun normalizeKenyanPhone(raw: String): String? {
        val digits = raw.filter { it.isDigit() }
        val normalized = when {
            digits.startsWith("254") && digits.length == 12 -> digits
            digits.startsWith("07") && digits.length == 10 -> "254" + digits.substring(1)
            digits.startsWith("01") && digits.length == 10 -> "254" + digits.substring(1)
            (digits.startsWith("7") || digits.startsWith("1")) && digits.length == 9 -> "254$digits"
            else -> return null
        }
        return if (normalized.startsWith("2547") || normalized.startsWith("2541")) {
            normalized
        } else {
            null
        }
    }
}

class BackendRepository {
    private val moshi: Moshi by lazy {
        Moshi.Builder()
            .addLast(KotlinJsonAdapterFactory())
            .build()
    }

    private val okHttpClient: OkHttpClient by lazy {
        val logger = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BASIC
        }
        OkHttpClient.Builder()
            .connectTimeout(15, TimeUnit.SECONDS)
            .readTimeout(20, TimeUnit.SECONDS)
            .writeTimeout(15, TimeUnit.SECONDS)
            .addInterceptor(logger)
            .build()
    }

    @Volatile
    private var cachedBaseUrl: String? = null

    @Volatile
    private var cachedApi: BackendApi? = null

    private fun apiFor(baseUrl: String): BackendApi {
        val sanitized = (if (baseUrl.startsWith("http://") || baseUrl.startsWith("https://")) {
            baseUrl
        } else {
            "https://$baseUrl"
        }).trimEnd('/') + "/"

        val existing = cachedApi
        if (existing != null && cachedBaseUrl == sanitized) {
            return existing
        }

        val retrofit = Retrofit.Builder()
            .baseUrl(sanitized)
            .client(okHttpClient)
            .addConverterFactory(MoshiConverterFactory.create(moshi))
            .build()

        return retrofit.create(BackendApi::class.java).also {
            cachedBaseUrl = sanitized
            cachedApi = it
        }
    }

    suspend fun triggerStkPushAndWaitForCallback(
        baseUrl: String,
        rawPhone: String,
        amountKes: Int,
        purpose: String,
        reference: String,
        summary: String,
        onPromptSent: (invoiceId: String, statusText: String) -> Unit
    ): StkPaymentResult {
        val normalizedPhone = KenyaPhoneValidator.normalizeKenyanPhone(rawPhone)
            ?: return StkPaymentResult.Failed(
                "Please enter a valid Kenyan M-Pesa number (e.g. 0712345678 or 0112345678)."
            )

        return try {
            val api = apiFor(baseUrl)
            val initResponse = api.initiateStkPush(
                StkPushRequest(
                    phone = normalizedPhone,
                    amount = amountKes,
                    purpose = purpose,
                    reference = reference,
                    summary = summary.take(120)
                )
            )
            val invoiceId = initResponse.invoiceId
            if (invoiceId.isBlank()) {
                return StkPaymentResult.Failed(
                    initResponse.message ?: "IntaSend did not return an invoice ID."
                )
            }

            onPromptSent(
                invoiceId,
                "We are sending a prompt to your phone ($normalizedPhone), enter your M-Pesa PIN..."
            )

            // Wait for IntaSend callback via backend status polling (up to ~75 seconds)
            val maxAttempts = 30
            for (attempt in 1..maxAttempts) {
                delay(2_500L)
                val statusResp = api.getPaymentStatus(invoiceId)
                val statusUpper = statusResp.status.uppercase()
                when (statusUpper) {
                    "COMPLETE", "COMPLETED", "PAID", "SUCCESS" -> {
                        return StkPaymentResult.Confirmed(invoiceId)
                    }
                    "FAILED", "CANCELLED", "DECLINED", "EXPIRED" -> {
                        return StkPaymentResult.Failed(
                            statusResp.reason ?: "M-Pesa payment was cancelled or failed."
                        )
                    }
                }
            }
            StkPaymentResult.Failed(
                "Payment confirmation timed out waiting for M-Pesa PIN callback. Please try again."
            )
        } catch (e: Exception) {
            StkPaymentResult.Failed(
                "Could not reach IntaSend payment server (${e.localizedMessage ?: "network error"}). Check internet or Server Settings."
            )
        }
    }

    suspend fun fetchCommunityReports(baseUrl: String): Result<List<RemoteReportDto>> {
        return try {
            Result.success(apiFor(baseUrl).getCommunityReports())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun submitCommunityReport(baseUrl: String, request: SubmitReportRequest): Result<RemoteReportDto> {
        return try {
            Result.success(apiFor(baseUrl).submitReport(request))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun voteScamOnServer(baseUrl: String, reportId: String): Result<VoteResponse> {
        return try {
            Result.success(apiFor(baseUrl).voteReport(reportId))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun syncCourseUnlock(baseUrl: String, courseId: String, phone: String, invoiceId: String) {
        try {
            val normalized = KenyaPhoneValidator.normalizeKenyanPhone(phone) ?: phone
            apiFor(baseUrl).recordCourseUnlock(
                CourseUnlockRequest(
                    courseId = courseId,
                    phone = normalized,
                    invoiceId = invoiceId,
                    amount = 50
                )
            )
        } catch (_: Exception) {
            // Local Room DB already persisted unlock immediately; remote sync is best-effort.
        }
    }

    suspend fun syncCheckHistory(
        baseUrl: String,
        checkType: String,
        inputSummary: String,
        verdict: String,
        score: Int,
        estimatedSavedKes: Int,
        invoiceId: String
    ) {
        try {
            apiFor(baseUrl).recordCheckHistory(
                CheckHistorySyncRequest(
                    checkType = checkType,
                    inputSummary = inputSummary.take(180),
                    verdict = verdict,
                    score = score,
                    estimatedSavedKes = estimatedSavedKes,
                    invoiceId = invoiceId
                )
            )
        } catch (_: Exception) {
            // Local Room DB already persisted check history; remote sync is best-effort.
        }
    }
}
