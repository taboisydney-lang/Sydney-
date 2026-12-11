package com.example.data.remote

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

@JsonClass(generateAdapter = true)
data class StkPushRequest(
    val phone: String,
    val amount: Int,
    val purpose: String, // "check" or "course"
    val reference: String,
    val summary: String = ""
)

@JsonClass(generateAdapter = true)
data class StkPushResponse(
    @Json(name = "invoice_id") val invoiceId: String = "",
    val status: String = "PENDING",
    val message: String? = null
)

@JsonClass(generateAdapter = true)
data class PaymentStatusResponse(
    @Json(name = "invoice_id") val invoiceId: String = "",
    val status: String = "PENDING", // PENDING, COMPLETE, COMPLETED, FAILED, CANCELLED
    val reason: String? = null
)

@JsonClass(generateAdapter = true)
data class RemoteReportDto(
    val id: String = "",
    @Json(name = "business_or_identifier") val businessOrIdentifier: String = "",
    val phone: String = "",
    @Json(name = "till_or_paybill") val tillOrPaybill: String = "",
    val link: String = "",
    val description: String = "",
    @Json(name = "ai_assessment") val aiAssessment: String = "",
    @Json(name = "ai_verdict") val aiVerdict: String = "CAUTION",
    val votes: Int = 1,
    @Json(name = "created_at") val createdAt: Long = System.currentTimeMillis()
)

@JsonClass(generateAdapter = true)
data class SubmitReportRequest(
    val id: String,
    @Json(name = "business_or_identifier") val businessOrIdentifier: String,
    val phone: String,
    @Json(name = "till_or_paybill") val tillOrPaybill: String,
    val link: String,
    val description: String,
    @Json(name = "ai_assessment") val aiAssessment: String,
    @Json(name = "ai_verdict") val aiVerdict: String
)

@JsonClass(generateAdapter = true)
data class VoteResponse(
    val id: String = "",
    val votes: Int = 1
)

@JsonClass(generateAdapter = true)
data class CourseUnlockRequest(
    @Json(name = "course_id") val courseId: String,
    val phone: String,
    @Json(name = "invoice_id") val invoiceId: String,
    val amount: Int = 50
)

@JsonClass(generateAdapter = true)
data class CheckHistorySyncRequest(
    @Json(name = "check_type") val checkType: String,
    @Json(name = "input_summary") val inputSummary: String,
    val verdict: String,
    val score: Int,
    @Json(name = "estimated_saved_kes") val estimatedSavedKes: Int,
    @Json(name = "invoice_id") val invoiceId: String
)

interface BackendApi {
    @POST("api/payments/stk-push")
    suspend fun initiateStkPush(@Body request: StkPushRequest): StkPushResponse

    @GET("api/payments/status/{invoiceId}")
    suspend fun getPaymentStatus(@Path("invoiceId") invoiceId: String): PaymentStatusResponse

    @GET("api/reports")
    suspend fun getCommunityReports(): List<RemoteReportDto>

    @POST("api/reports")
    suspend fun submitReport(@Body request: SubmitReportRequest): RemoteReportDto

    @POST("api/reports/{id}/vote")
    suspend fun voteReport(@Path("id") reportId: String): VoteResponse

    @POST("api/courses/unlock")
    suspend fun recordCourseUnlock(@Body request: CourseUnlockRequest)

    @POST("api/history")
    suspend fun recordCheckHistory(@Body request: CheckHistorySyncRequest)
}
