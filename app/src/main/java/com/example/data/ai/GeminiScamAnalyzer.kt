package com.example.data.ai

import android.graphics.Bitmap
import android.util.Log
import com.example.data.model.CheckResult
import com.example.data.model.CheckType
import com.example.data.model.ScamVerdict
import com.google.firebase.Firebase
import com.google.firebase.ai.GenerativeModel
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.Content
import com.google.firebase.ai.type.QuotaExceededException
import com.google.firebase.ai.type.RequestTimeoutException
import com.google.firebase.ai.type.Schema
import com.google.firebase.ai.type.ServerException
import com.google.firebase.ai.type.ThinkingLevel
import com.google.firebase.ai.type.content
import com.google.firebase.ai.type.generationConfig
import com.google.firebase.ai.type.thinkingConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.withTimeout
import org.json.JSONObject

private const val TAG = "GeminiScamAnalyzer"
private const val PRIMARY_TIMEOUT_MS = 25_000L
private const val FALLBACK_TIMEOUT_MS = 35_000L

private val TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:429|503|504)\\b")
private val NON_TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:400|401|403)\\b")
private val TRANSIENT_SERVER_ERROR_PHRASES = listOf(
    "unavailable",
    "overloaded",
    "high demand",
    "resource exhausted",
    "resource_exhausted",
    "quota",
    "rate limit",
    "too many requests",
    "deadline exceeded",
)

data class ReportAiAnalysis(
    val verdict: ScamVerdict,
    val summary: String
)

class GeminiScamAnalyzer {

    private val checkSchema = Schema.obj(
        properties = mapOf(
            "verdict" to Schema.enumeration(
                values = listOf("LEGIT", "SCAM", "CAUTION"),
                description = "Final verdict after running all 10 scam analyses"
            ),
            "score" to Schema.integer(
                description = "Safety trust score 0-100 (0-30 = SCAM, 31-69 = CAUTION, 70-100 = LEGIT)"
            ),
            "reasons" to Schema.array(
                items = Schema.string(),
                description = "Exactly 3 clear reasons in simple Kenyan Swahili. If verdict is SCAM, every reason MUST start with 'Ni scam kwa sababu...'"
            ),
            "evidence" to Schema.string(
                description = "Specific evidence found inside the user's input or screenshot (exact numbers, domains, phrases, red flags, or verification points)"
            ),
            "advice" to Schema.string(
                description = "Clear action advice e.g. 'Do not send money', 'It is safe', 'Ask for more proof', 'Go to the office'"
            ),
            "verdictActionInstruction" to Schema.string(
                description = "If SCAM: 'Block the number, do not click the link, report it'. If LEGIT: 'Use the official website, not a WhatsApp link'. If CAUTION: 'Ask for more proof, verify in person, do not pay upfront'"
            ),
            "estimatedSavedKes" to Schema.integer(
                description = "Realistic Kenyan Shillings saved by checking (e.g., 1500 to 50000 for SCAM/CAUTION based on context, or 500 for safe verification)"
            )
        )
    )

    private val reportSchema = Schema.obj(
        properties = mapOf(
            "verdict" to Schema.enumeration(
                values = listOf("LEGIT", "SCAM", "CAUTION"),
                description = "AI risk classification for this community report"
            ),
            "summary" to Schema.string(
                description = "Short 1-2 sentence Swahili+English warning summary explaining the scam tactic or risk"
            )
        )
    )

    private val systemPromptText = """
        You are Kenya's #1 AI scam detection engine inside the app "Is This Business Legit?".
        CRITICAL RULE: NEVER use a static list or say "we have no information". ALWAYS analyze whatever the user submits live using your own intelligence, reasoning, Kenyan context, M-Pesa mechanics, and the 10 mandatory checks below.

        MANDATORY 10 ANALYSES BEFORE ANSWERING ANY CHECK:
        1. Does it ask for money before any job, loan, prize, or product? If yes -> SCAM.
        2. Does it ask for M-Pesa PIN, OTP, or password? If yes -> SCAM.
        3. Does it pressure with urgency like "today only, hurry, nafasi zimebaki 2, tuma sasa"? If yes + asks for money -> SCAM.
        4. Does it say "you have been selected / umeshinda / you won" when the user never applied? -> SCAM.
        5. Does it say "send X to get Y big profit / forex / crypto / investment doubling"? If yes -> SCAM.
        6. Is the link official or fake? Compare domain carefully with real official websites:
           - safaricom.co.ke, kcbgroup.com, equitygroupholdings.com, co-opbank.co.ke, ncbagroup.com, absabank.co.ke, stanbicbank.co.ke
           - jumia.co.ke, kilimall.co.ke, glovoapp.com, bolt.eu, ubereats.com
           - kra.go.ke, helb.co.ke, ecitizen.go.ke, ntsa.go.ke, kuccps.net, kplc.co.ke, nairobiwater.co.ke
           - sportpesa.com, betika.com, odibets.com
           If the link impersonates a brand or uses suspicious domains (.xyz, .top, bit.ly, blogspot, misspelled domains, WhatsApp redirect) -> SCAM.
        7. Is the Till number registered to a personal individual name while claiming to be a big business, electronics shop, or government/corporate entity? -> SCAM.
        8. Is the price unrealistically low compared to Kenyan market value (e.g., car for 100k instead of 300k+, iPhone 15 for 15k, motorbike 25k)? -> SCAM.
        9. Does the business lack verifiable reviews, an official website, a physical office, or history? If unknown/unverified with no clear red flags -> CAUTION.
        10. Does the message use fear (account blocked, arrested, witchcraft/mganga), unrealistic promises, or secrecy ("usiambie mtu")? -> SCAM.

        OFFICIAL KENYA REFERENCE KNOWLEDGE:
        - BANKS (KCB, Equity, Co-op, NCBA, Absa, Stanbic): All LEGIT, but NO bank sends WhatsApp links asking for money, PIN, or OTP.
        - TELCOS (Safaricom 234, Airtel, Telkom): All LEGIT, NO telco ever asks for your M-Pesa PIN or calls from a normal 07XX number to reverse money.
        - GOVERNMENT: eCitizen (ecitizen.go.ke, Paybill 222222), KRA (kra.go.ke), HELB (helb.co.ke), NTSA (ntsa.go.ke), KUCCPS (kuccps.net), Kenya Power (Paybill 888888), Nairobi Water (Paybill 444400) — All LEGIT, government NEVER asks for money via personal WhatsApp or personal numbers.
        - E-COMMERCE: Jumia (jumia.co.ke), Kilimall, Glovo, Bolt Food, Uber Eats — LEGIT, always pay inside the official App/website, NEVER to a personal Till/number on WhatsApp.
        - LOAN APPS: Tala, Branch, M-Shwari, Fuliza, KCB M-Pesa — LEGIT, NO upfront processing/registration fee, only on Google Play Store, NEVER on WhatsApp.
        - BETTING: SportPesa, Betika, Odibets — LEGIT platforms, BUT "fixed matches", "sure odds", or guaranteed wins DO NOT EXIST — anyone selling fixed matches is a SCAM.

        OUTPUT RULES:
        - Verdict must be LEGIT, SCAM, or CAUTION.
        - Score 0-100: 0-30 for SCAM, 31-69 for CAUTION, 70-100 for LEGIT.
        - Provide EXACTLY 3 reasons in simple, everyday Kenyan Swahili (easy for everyone to understand).
        - When verdict is SCAM, every reason MUST start with "Ni scam kwa sababu...".
        - When verdict is LEGIT, start each reason with "Ni halali kwa sababu...".
        - When verdict is CAUTION, start each reason with "Kuwa makini kwa sababu...".
        - For evidence: state clearly what you observed in the text, number, URL, or screenshot.
        - Keep language direct, protective, and practical for Kenyans.
    """.trimIndent()

    private val systemInstructionContent: Content by lazy {
        content { text(systemPromptText) }
    }

    private fun checkConfig(level: ThinkingLevel) = generationConfig {
        responseMimeType = "application/json"
        responseSchema = checkSchema
        maxOutputTokens = 4096
        thinkingConfig = thinkingConfig {
            thinkingLevel = level
        }
    }

    private fun reportConfig(level: ThinkingLevel) = generationConfig {
        responseMimeType = "application/json"
        responseSchema = reportSchema
        maxOutputTokens = 2048
        thinkingConfig = thinkingConfig {
            thinkingLevel = level
        }
    }

    private val primaryCheckModel: GenerativeModel by lazy {
        Firebase.ai.generativeModel(
            modelName = "gemini-4-hydrogen",
            generationConfig = checkConfig(ThinkingLevel.LOW),
            systemInstruction = systemInstructionContent
        )
    }

    private val fallbackCheckModel: GenerativeModel by lazy {
        Firebase.ai.generativeModel(
            modelName = "gemini-3.5-flash-lite",
            generationConfig = checkConfig(ThinkingLevel.MINIMAL),
            systemInstruction = systemInstructionContent
        )
    }

    private val primaryReportModel: GenerativeModel by lazy {
        Firebase.ai.generativeModel(
            modelName = "gemini-4-hydrogen",
            generationConfig = reportConfig(ThinkingLevel.LOW),
            systemInstruction = systemInstructionContent
        )
    }

    private val fallbackReportModel: GenerativeModel by lazy {
        Firebase.ai.generativeModel(
            modelName = "gemini-3.5-flash-lite",
            generationConfig = reportConfig(ThinkingLevel.MINIMAL),
            systemInstruction = systemInstructionContent
        )
    }

    private fun isTransientAiFailure(e: Exception): Boolean {
        if (e is RequestTimeoutException || e is QuotaExceededException) {
            return true
        }
        if (e is ServerException) {
            val message = e.message.orEmpty().lowercase()
            if ("app check" in message || NON_TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(message)) {
                return false
            }
            return TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(message) ||
                TRANSIENT_SERVER_ERROR_PHRASES.any { phrase -> phrase in message }
        }
        return false
    }

    private suspend fun <T> runWithFallback(
        primary: GenerativeModel,
        fallback: GenerativeModel,
        block: suspend (GenerativeModel) -> T
    ): T {
        try {
            return withTimeout(PRIMARY_TIMEOUT_MS) { block(primary) }
        } catch (e: TimeoutCancellationException) {
            currentCoroutineContext().ensureActive()
            Log.w(TAG, "Primary model timed out after ${PRIMARY_TIMEOUT_MS}ms; falling back", e)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            if (!isTransientAiFailure(e)) {
                throw e
            }
            Log.w(TAG, "Primary model hit transient error; falling back", e)
        }
        return withTimeout(FALLBACK_TIMEOUT_MS) { block(fallback) }
    }

    suspend fun analyzeCheck(
        checkType: CheckType,
        userInput: String,
        screenshotBitmap: Bitmap? = null
    ): CheckResult {
        val trimmedInput = userInput.trim()
        val promptContent = content {
            if (screenshotBitmap != null) {
                image(screenshotBitmap)
            }
            text(
                """
                Perform all 10 mandatory Kenyan scam analyses on this user submission.
                Check Category: ${checkType.title}
                User Input: ${if (trimmedInput.isNotBlank()) trimmedInput else "(See attached screenshot — read all text, numbers, links, Till/Paybill details, and promises inside the image)"}
                
                Return the structured JSON verdict, 0-100 score, 3 Swahili reasons, concrete evidence, clear advice, exact action instruction, and realistic estimatedSavedKes.
                """.trimIndent()
            )
        }

        val rawJson = runWithFallback(primaryCheckModel, fallbackCheckModel) { model ->
            val buffer = StringBuilder()
            model.generateContentStream(promptContent).collect { chunk ->
                val delta = chunk.text
                if (!delta.isNullOrEmpty()) {
                    buffer.append(delta)
                }
            }
            buffer.toString()
        }

        if (rawJson.isBlank()) {
            throw IllegalStateException("AI returned an empty analysis response.")
        }

        val json = JSONObject(rawJson)
        val verdictStr = json.optString("verdict", "CAUTION").uppercase()
        val verdict = when (verdictStr) {
            "LEGIT" -> ScamVerdict.LEGIT
            "SCAM" -> ScamVerdict.SCAM
            else -> ScamVerdict.CAUTION
        }
        val score = json.optInt("score", 50).coerceIn(0, 100)
        val reasonsArray = json.optJSONArray("reasons")
        val reasons = mutableListOf<String>()
        if (reasonsArray != null) {
            for (i in 0 until reasonsArray.length()) {
                val item = reasonsArray.optString(i).trim()
                if (item.isNotEmpty()) reasons.add(item)
            }
        }
        while (reasons.size < 3) {
            val fallbackReason = when (verdict) {
                ScamVerdict.SCAM -> "Ni scam kwa sababu ina dalili za ulaghai wa pesa au taarifa zako."
                ScamVerdict.LEGIT -> "Ni halali kwa sababu inalingana na taarifa rasmi zinazojulikana Kenya."
                ScamVerdict.CAUTION -> "Kuwa makini kwa sababu hakuna uthibitisho wa kutosha wa ofisi au usajili."
            }
            reasons.add(fallbackReason)
        }

        val evidence = json.optString("evidence", "Analyzed submitted details carefully.")
        val advice = json.optString(
            "advice",
            when (verdict) {
                ScamVerdict.SCAM -> "Do not send money"
                ScamVerdict.LEGIT -> "It is safe — verify official channels"
                ScamVerdict.CAUTION -> "Ask for more proof or go to the office"
            }
        )
        val actionInstruction = json.optString(
            "verdictActionInstruction",
            when (verdict) {
                ScamVerdict.SCAM -> "Block the number, do not click the link, report it"
                ScamVerdict.LEGIT -> "Use the official website, not a WhatsApp link"
                ScamVerdict.CAUTION -> "Ask for more proof, go to the office, do not pay upfront"
            }
        )
        val savedKes = json.optInt(
            "estimatedSavedKes",
            when (verdict) {
                ScamVerdict.SCAM -> 5000
                ScamVerdict.CAUTION -> 2500
                ScamVerdict.LEGIT -> 500
            }
        ).coerceAtLeast(0)

        val summary = if (trimmedInput.isNotBlank()) {
            trimmedInput.take(120)
        } else {
            "Screenshot check"
        }

        return CheckResult(
            checkType = checkType,
            inputSummary = summary,
            verdict = verdict,
            score = score,
            reasons = reasons.take(3),
            evidence = evidence,
            advice = advice,
            verdictActionInstruction = actionInstruction,
            estimatedSavedKes = savedKes
        )
    }

    suspend fun analyzeCommunityReport(
        businessOrIdentifier: String,
        phone: String,
        tillOrPaybill: String,
        link: String,
        description: String,
        screenshotBitmap: Bitmap? = null
    ): ReportAiAnalysis {
        val prompt = content {
            if (screenshotBitmap != null) {
                image(screenshotBitmap)
            }
            text(
                """
                A Kenyan user submitted a scam report for the Community list. Analyze it using the 10 scam checks.
                Business/Name: $businessOrIdentifier
                Phone: $phone
                Till/Paybill: $tillOrPaybill
                Link: $link
                Description: $description
                
                Return JSON with verdict (LEGIT/SCAM/CAUTION) and a crisp 1-2 sentence Swahili+English warning summary.
                """.trimIndent()
            )
        }

        val rawJson = runWithFallback(primaryReportModel, fallbackReportModel) { model ->
            val buffer = StringBuilder()
            model.generateContentStream(prompt).collect { chunk ->
                val delta = chunk.text
                if (!delta.isNullOrEmpty()) buffer.append(delta)
            }
            buffer.toString()
        }

        if (rawJson.isBlank()) {
            return ReportAiAnalysis(
                verdict = ScamVerdict.CAUTION,
                summary = "AI imepokea ripoti hii — kuwa makini usitume pesa kabla ya kuhakikisha."
            )
        }

        val json = JSONObject(rawJson)
        val verdict = when (json.optString("verdict", "CAUTION").uppercase()) {
            "SCAM" -> ScamVerdict.SCAM
            "LEGIT" -> ScamVerdict.LEGIT
            else -> ScamVerdict.CAUTION
        }
        val summary = json.optString(
            "summary",
            "Ripoti imeangaliwa na AI — kuwa makini na usitume pesa bila uthibitisho."
        )
        return ReportAiAnalysis(verdict = verdict, summary = summary)
    }
}
