package com.example.data.model

enum class CheckType(
    val title: String,
    val swahiliSubtitle: String,
    val inputLabel: String,
    val inputPlaceholder: String,
    val isMultiline: Boolean = false,
    val isScreenshot: Boolean = false
) {
    BUSINESS_NAME(
        title = "Check Business Name",
        swahiliSubtitle = "Angalia kama biashara au kampuni ni halali",
        inputLabel = "Business or Company Name",
        inputPlaceholder = "e.g. QuickCars Nairobi Ltd or M-Pesa agent shop"
    ),
    PHONE_NUMBER(
        title = "Check Phone Number",
        swahiliSubtitle = "Angalia namba inayokupigia au kutuma SMS",
        inputLabel = "Phone Number (+ optional context)",
        inputPlaceholder = "e.g. 0712 345 678 - claims to be from Safaricom"
    ),
    TILL_NUMBER(
        title = "Check Till Number",
        swahiliSubtitle = "Angalia jina linalotokea kwa Till ya M-Pesa",
        inputLabel = "Till Number & Business Claimed",
        inputPlaceholder = "e.g. Till 8492014 (shows personal name John Kamau for laptop shop)"
    ),
    PAYBILL(
        title = "Check Paybill",
        swahiliSubtitle = "Hakikisha Paybill na Account ni ya kweli",
        inputLabel = "Paybill Number & Account / Purpose",
        inputPlaceholder = "e.g. Paybill 222222 or Paybill 522522 for loan fee"
    ),
    LINK(
        title = "Check Link",
        swahiliSubtitle = "Angalia kama website ni ya kweli au bandia",
        inputLabel = "Website or Link (URL)",
        inputPlaceholder = "e.g. https://ecitizen-grant-kenya.xyz/apply",
        isMultiline = true
    ),
    WHATSAPP_MESSAGE(
        title = "Check WhatsApp Message",
        swahiliSubtitle = "Bandika ujumbe wote wa WhatsApp hapa",
        inputLabel = "Full WhatsApp Message",
        inputPlaceholder = "Paste the full WhatsApp message you received...",
        isMultiline = true
    ),
    EMAIL(
        title = "Check Email",
        swahiliSubtitle = "Angalia barua pepe (sender email + ujumbe)",
        inputLabel = "Email Address & Content",
        inputPlaceholder = "e.g. careers@kcb-kenya-hr.com - You won a job...",
        isMultiline = true
    ),
    JOB_OFFER(
        title = "Check Job Offer",
        swahiliSubtitle = "Angalia kazi kabla hujalipa registration fee",
        inputLabel = "Job Offer Details",
        inputPlaceholder = "Paste job ad, salary, company name & any fee requested...",
        isMultiline = true
    ),
    SCREENSHOT(
        title = "Check Screenshot",
        swahiliSubtitle = "Pakia picha ya chat, tangazo, au SMS",
        inputLabel = "Optional note about screenshot",
        inputPlaceholder = "e.g. They asked for 1,500 KES activation fee on WhatsApp",
        isMultiline = true,
        isScreenshot = true
    ),
    PERSON_NAME(
        title = "Check Person Name",
        swahiliSubtitle = "Angalia mtu anayekuuzia kitu au kukopa",
        inputLabel = "Person Name & Situation",
        inputPlaceholder = "e.g. Brian Otieno selling iPhone 14 for 20k deposit first",
        isMultiline = true
    );

    companion object {
        fun detectFromQuery(query: String): CheckType {
            val q = query.trim().lowercase()
            return when {
                q.startsWith("http") || q.contains(".com") || q.contains(".co.ke") || q.contains(".go.ke") || q.contains(".xyz") || q.contains("www.") -> LINK
                q.contains("@") -> EMAIL
                q.contains("till") -> TILL_NUMBER
                q.contains("paybill") -> PAYBILL
                q.matches(Regex("^[+0-9\\s-]{7,15}$")) -> PHONE_NUMBER
                q.length > 60 -> WHATSAPP_MESSAGE
                else -> BUSINESS_NAME
            }
        }
    }
}

enum class ScamVerdict {
    LEGIT,
    SCAM,
    CAUTION
}

data class CheckResult(
    val id: Long = 0L,
    val checkType: CheckType,
    val inputSummary: String,
    val verdict: ScamVerdict,
    val score: Int,
    val reasons: List<String>,
    val evidence: String,
    val advice: String,
    val verdictActionInstruction: String,
    val estimatedSavedKes: Int,
    val timestamp: Long = System.currentTimeMillis()
)

data class ScamAlertItem(
    val id: String,
    val title: String,
    val exampleMessage: String,
    val whyScam: String,
    val howToAvoid: String,
    val categoryTag: String
)

data class LegitJobPlatform(
    val id: String,
    val name: String,
    val description: String,
    val asksForMoney: String,
    val joinUrl: String,
    val checkPreFill: String
)

data class ScamSchoolLesson(
    val number: Int,
    val title: String,
    val lines: List<String>,
    val example: String
)

data class SkillCourse(
    val id: String,
    val number: Int,
    val title: String,
    val shortSummary: String,
    val whatYouLearn: List<String>,
    val howMuchYouEarn: String,
    val howLongItTakes: String,
    val level: String = "Beginner",
    val lessons: List<CourseLesson>
)

data class CourseLesson(
    val lessonNumber: Int,
    val title: String,
    val steps: List<String>,
    val kenyaSwahiliExample: String,
    val actionTip: String
)
