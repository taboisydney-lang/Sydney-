package com.example.ui

import android.app.Application
import android.graphics.Bitmap
import android.net.Uri
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.ai.GeminiScamAnalyzer
import com.example.data.content.AppStaticContent
import com.example.data.local.AppDatabase
import com.example.data.local.CheckHistoryEntity
import com.example.data.local.CommunityReportEntity
import com.example.data.local.CourseProgressEntity
import com.example.data.local.SettingsStore
import com.example.data.model.CheckResult
import com.example.data.model.CheckType
import com.example.data.model.ScamVerdict
import com.example.data.remote.BackendRepository
import com.example.data.remote.StkPaymentResult
import com.example.data.remote.SubmitReportRequest
import com.example.util.ImageUtils
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import org.json.JSONArray
import java.util.UUID

sealed interface CheckFlowState {
    data object Idle : CheckFlowState
    data class WaitingForMpesaPin(val message: String, val invoiceId: String = "") : CheckFlowState
    data object AnalyzingWithAi : CheckFlowState
    data class Completed(val result: CheckResult) : CheckFlowState
    data class Error(val message: String) : CheckFlowState
}

sealed interface CoursePaymentState {
    data object Idle : CoursePaymentState
    data class WaitingForMpesaPin(val courseId: String, val message: String) : CoursePaymentState
    data class Unlocked(val courseId: String) : CoursePaymentState
    data class Error(val courseId: String, val message: String) : CoursePaymentState
}

sealed interface ReportSubmitState {
    data object Idle : ReportSubmitState
    data object Submitting : ReportSubmitState
    data class Success(val aiSummary: String) : ReportSubmitState
    data class Error(val message: String) : ReportSubmitState
}

class AppViewModel(application: Application) : AndroidViewModel(application) {
    private val db = AppDatabase.getInstance(application)
    private val dao = db.legitDao()
    private val settingsStore = SettingsStore(application)
    private val backendRepository = BackendRepository()
    private val aiAnalyzer = GeminiScamAnalyzer()

    val backendUrl: StateFlow<String> = settingsStore.backendUrlFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), "")

    val savedPhone: StateFlow<String> = settingsStore.lastPhoneFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), "")

    val historyList: StateFlow<List<CheckResult>> = dao.observeHistory()
        .map { rows -> rows.map { it.toDomain() } }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val totalSavedKes: StateFlow<Int> = historyList
        .map { items -> items.sumOf { it.estimatedSavedKes } }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

    val scamsAvoidedCount: StateFlow<Int> = historyList
        .map { items -> items.count { it.verdict == ScamVerdict.SCAM || it.verdict == ScamVerdict.CAUTION } }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

    val communityReports: StateFlow<List<CommunityReportEntity>> = dao.observeCommunityReports()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val courseProgressMap: StateFlow<Map<String, CourseProgressEntity>> = dao.observeAllCourseProgress()
        .map { list -> list.associateBy { it.courseId } }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyMap())

    private val _selectedCheckType = MutableStateFlow(CheckType.BUSINESS_NAME)
    val selectedCheckType: StateFlow<CheckType> = _selectedCheckType.asStateFlow()

    private val _checkInputText = MutableStateFlow("")
    val checkInputText: StateFlow<String> = _checkInputText.asStateFlow()

    private val _checkScreenshotUri = MutableStateFlow<Uri?>(null)
    val checkScreenshotUri: StateFlow<Uri?> = _checkScreenshotUri.asStateFlow()

    private val _checkFlowState = MutableStateFlow<CheckFlowState>(CheckFlowState.Idle)
    val checkFlowState: StateFlow<CheckFlowState> = _checkFlowState.asStateFlow()

    private val _activeResult = MutableStateFlow<CheckResult?>(null)
    val activeResult: StateFlow<CheckResult?> = _activeResult.asStateFlow()

    private val _coursePaymentState = MutableStateFlow<CoursePaymentState>(CoursePaymentState.Idle)
    val coursePaymentState: StateFlow<CoursePaymentState> = _coursePaymentState.asStateFlow()

    private val _reportSubmitState = MutableStateFlow<ReportSubmitState>(ReportSubmitState.Idle)
    val reportSubmitState: StateFlow<ReportSubmitState> = _reportSubmitState.asStateFlow()

    private val _reportPrefillText = MutableStateFlow("")
    val reportPrefillText: StateFlow<String> = _reportPrefillText.asStateFlow()

    private val _isRefreshingCommunity = MutableStateFlow(false)
    val isRefreshingCommunity: StateFlow<Boolean> = _isRefreshingCommunity.asStateFlow()

    init {
        viewModelScope.launch {
            if (dao.getCommunityReportCount() == 0) {
                dao.insertReportsIfAbsent(AppStaticContent.initialSeedReports)
            }
            refreshCommunityFromBackend()
        }
    }

    fun selectCheckType(type: CheckType) {
        _selectedCheckType.value = type
        if (_checkFlowState.value is CheckFlowState.Error) {
            _checkFlowState.value = CheckFlowState.Idle
        }
    }

    fun updateCheckInput(text: String) {
        _checkInputText.value = text
    }

    fun updateCheckScreenshot(uri: Uri?) {
        _checkScreenshotUri.value = uri
    }

    fun prepareQuickCheck(query: String, explicitType: CheckType? = null) {
        val type = explicitType ?: CheckType.detectFromQuery(query)
        _selectedCheckType.value = type
        _checkInputText.value = query
        _checkScreenshotUri.value = null
        _checkFlowState.value = CheckFlowState.Idle
    }

    fun resetCheckForAnother() {
        _checkInputText.value = ""
        _checkScreenshotUri.value = null
        _checkFlowState.value = CheckFlowState.Idle
    }

    fun openResultFromHistory(result: CheckResult) {
        _activeResult.value = result
    }

    fun prepareReportFromResult(result: CheckResult) {
        _reportPrefillText.value = buildString {
            append("${result.checkType.title}: ${result.inputSummary}\n")
            append("Evidence: ${result.evidence}")
        }
        _reportSubmitState.value = ReportSubmitState.Idle
    }

    fun clearReportState() {
        _reportSubmitState.value = ReportSubmitState.Idle
    }

    fun resetCoursePaymentState() {
        _coursePaymentState.value = CoursePaymentState.Idle
    }

    fun saveBackendUrl(url: String) {
        viewModelScope.launch {
            settingsStore.saveBackendUrl(url)
        }
    }

    fun pay3KesAndRunLiveAiCheck(phoneInput: String) {
        val type = _selectedCheckType.value
        val input = _checkInputText.value.trim()
        val screenshotUri = _checkScreenshotUri.value

        if (type.isScreenshot && screenshotUri == null && input.isBlank()) {
            _checkFlowState.value = CheckFlowState.Error(
                "Please upload a screenshot first (or paste details) before paying 3 KES."
            )
            return
        }
        if (!type.isScreenshot && input.isBlank()) {
            _checkFlowState.value = CheckFlowState.Error(
                "Please enter what you want to check before paying 3 KES."
            )
            return
        }

        viewModelScope.launch {
            settingsStore.saveLastPhone(phoneInput)
            val baseUrl = settingsStore.backendUrlFlow.first()

            _checkFlowState.value = CheckFlowState.WaitingForMpesaPin(
                message = "We are sending a prompt to your phone, enter your PIN..."
            )

            val paymentOutcome = backendRepository.triggerStkPushAndWaitForCallback(
                baseUrl = baseUrl,
                rawPhone = phoneInput,
                amountKes = 3,
                purpose = "check",
                reference = type.name,
                summary = if (input.isNotBlank()) input else "Screenshot verification",
                onPromptSent = { invoiceId, msg ->
                    _checkFlowState.value = CheckFlowState.WaitingForMpesaPin(
                        message = msg,
                        invoiceId = invoiceId
                    )
                }
            )

            when (paymentOutcome) {
                is StkPaymentResult.Failed -> {
                    _checkFlowState.value = CheckFlowState.Error(paymentOutcome.message)
                }
                is StkPaymentResult.Confirmed -> {
                    _checkFlowState.value = CheckFlowState.AnalyzingWithAi
                    try {
                        val bitmap: Bitmap? = if (screenshotUri != null) {
                            ImageUtils.loadScaledBitmap(getApplication(), screenshotUri)
                        } else {
                            null
                        }
                        if (type.isScreenshot && screenshotUri != null && bitmap == null) {
                            _checkFlowState.value = CheckFlowState.Error(
                                "Could not read the selected screenshot. Please choose another image."
                            )
                            return@launch
                        }

                        val result = aiAnalyzer.analyzeCheck(
                            checkType = type,
                            userInput = input,
                            screenshotBitmap = bitmap
                        )

                        val insertedId = dao.insertHistory(result.toEntity())
                        val savedResult = result.copy(id = insertedId)
                        _activeResult.value = savedResult
                        _checkFlowState.value = CheckFlowState.Completed(savedResult)

                        backendRepository.syncCheckHistory(
                            baseUrl = baseUrl,
                            checkType = type.name,
                            inputSummary = savedResult.inputSummary,
                            verdict = savedResult.verdict.name,
                            score = savedResult.score,
                            estimatedSavedKes = savedResult.estimatedSavedKes,
                            invoiceId = paymentOutcome.invoiceId
                        )
                    } catch (e: CancellationException) {
                        throw e
                    } catch (e: Exception) {
                        Log.e("AppViewModel", "Live Gemini check failed", e)
                        _checkFlowState.value = CheckFlowState.Error(
                            e.localizedMessage ?: "AI check failed. Please check internet connection and retry."
                        )
                    }
                }
            }
        }
    }

    fun pay50KesToUnlockCourse(courseId: String, courseTitle: String, phoneInput: String) {
        viewModelScope.launch {
            settingsStore.saveLastPhone(phoneInput)
            val baseUrl = settingsStore.backendUrlFlow.first()

            _coursePaymentState.value = CoursePaymentState.WaitingForMpesaPin(
                courseId = courseId,
                message = "We are sending a prompt to your phone, enter your PIN..."
            )

            val outcome = backendRepository.triggerStkPushAndWaitForCallback(
                baseUrl = baseUrl,
                rawPhone = phoneInput,
                amountKes = 50,
                purpose = "course",
                reference = courseId,
                summary = courseTitle,
                onPromptSent = { _, msg ->
                    _coursePaymentState.value = CoursePaymentState.WaitingForMpesaPin(
                        courseId = courseId,
                        message = msg
                    )
                }
            )

            when (outcome) {
                is StkPaymentResult.Failed -> {
                    _coursePaymentState.value = CoursePaymentState.Error(courseId, outcome.message)
                }
                is StkPaymentResult.Confirmed -> {
                    val existing = dao.getCourseProgress(courseId)
                    dao.upsertCourseProgress(
                        CourseProgressEntity(
                            courseId = courseId,
                            isUnlocked = true,
                            completedLessonsCsv = existing?.completedLessonsCsv.orEmpty(),
                            unlockedAt = System.currentTimeMillis(),
                            mpesaPhone = phoneInput.trim()
                        )
                    )
                    backendRepository.syncCourseUnlock(
                        baseUrl = baseUrl,
                        courseId = courseId,
                        phone = phoneInput,
                        invoiceId = outcome.invoiceId
                    )
                    _coursePaymentState.value = CoursePaymentState.Unlocked(courseId)
                }
            }
        }
    }

    fun markCourseLessonDone(courseId: String, lessonNumber: Int) {
        viewModelScope.launch {
            val current = dao.getCourseProgress(courseId) ?: return@launch
            val updated = current.completedLessonNumbers().toMutableSet().apply {
                add(lessonNumber)
            }
            val csv = updated.sorted().joinToString(",")
            dao.upsertCourseProgress(current.copy(completedLessonsCsv = csv))
        }
    }

    fun submitScamReport(
        businessOrIdentifier: String,
        phone: String,
        tillOrPaybill: String,
        link: String,
        description: String,
        screenshotUri: Uri?
    ) {
        if (businessOrIdentifier.isBlank() && phone.isBlank() && tillOrPaybill.isBlank() && link.isBlank() && description.isBlank()) {
            _reportSubmitState.value = ReportSubmitState.Error(
                "Please fill in at least one identifier or description of the scam."
            )
            return
        }

        viewModelScope.launch {
            _reportSubmitState.value = ReportSubmitState.Submitting
            try {
                val bitmap = if (screenshotUri != null) {
                    ImageUtils.loadScaledBitmap(getApplication(), screenshotUri)
                } else null

                val aiResult = aiAnalyzer.analyzeCommunityReport(
                    businessOrIdentifier = businessOrIdentifier.trim(),
                    phone = phone.trim(),
                    tillOrPaybill = tillOrPaybill.trim(),
                    link = link.trim(),
                    description = description.trim(),
                    screenshotBitmap = bitmap
                )

                val reportId = "rep_${UUID.randomUUID().toString().take(12)}"
                val displayIdentifier = listOf(
                    businessOrIdentifier.trim(),
                    phone.trim(),
                    tillOrPaybill.trim(),
                    link.trim()
                ).firstOrNull { it.isNotBlank() } ?: "Reported Suspicious Offer"

                val entity = CommunityReportEntity(
                    id = reportId,
                    businessOrIdentifier = displayIdentifier,
                    phone = phone.trim(),
                    tillOrPaybill = tillOrPaybill.trim(),
                    link = link.trim(),
                    description = description.trim(),
                    aiAssessment = aiResult.summary,
                    aiVerdict = aiResult.verdict.name,
                    votes = 1,
                    hasVoted = true,
                    createdAt = System.currentTimeMillis(),
                    isSynced = false
                )

                dao.upsertReport(entity)
                _reportPrefillText.value = ""

                val baseUrl = settingsStore.backendUrlFlow.first()
                val remoteResult = backendRepository.submitCommunityReport(
                    baseUrl = baseUrl,
                    request = SubmitReportRequest(
                        id = entity.id,
                        businessOrIdentifier = entity.businessOrIdentifier,
                        phone = entity.phone,
                        tillOrPaybill = entity.tillOrPaybill,
                        link = entity.link,
                        description = entity.description,
                        aiAssessment = entity.aiAssessment,
                        aiVerdict = entity.aiVerdict
                    )
                )
                if (remoteResult.isSuccess) {
                    dao.upsertReport(entity.copy(isSynced = true))
                }

                _reportSubmitState.value = ReportSubmitState.Success(aiResult.summary)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e("AppViewModel", "Failed to analyze/submit report", e)
                _reportSubmitState.value = ReportSubmitState.Error(
                    e.localizedMessage ?: "Failed to analyze report. Please check your connection."
                )
            }
        }
    }

    fun voteCommunityScam(reportId: String) {
        viewModelScope.launch {
            val changed = dao.voteScam(reportId)
            if (changed > 0) {
                val baseUrl = settingsStore.backendUrlFlow.first()
                backendRepository.voteScamOnServer(baseUrl, reportId)
            }
        }
    }

    fun refreshCommunityFromBackend() {
        viewModelScope.launch {
            _isRefreshingCommunity.value = true
            val baseUrl = settingsStore.backendUrlFlow.first()
            val remote = backendRepository.fetchCommunityReports(baseUrl)
            remote.onSuccess { list ->
                list.forEach { dto ->
                    if (dto.id.isNotBlank()) {
                        dao.upsertReport(
                            CommunityReportEntity(
                                id = dto.id,
                                businessOrIdentifier = dto.businessOrIdentifier,
                                phone = dto.phone,
                                tillOrPaybill = dto.tillOrPaybill,
                                link = dto.link,
                                description = dto.description,
                                aiAssessment = dto.aiAssessment,
                                aiVerdict = dto.aiVerdict,
                                votes = dto.votes,
                                hasVoted = false,
                                createdAt = dto.createdAt,
                                isSynced = true
                            )
                        )
                    }
                }
            }
            _isRefreshingCommunity.value = false
        }
    }

    private fun CheckResult.toEntity(): CheckHistoryEntity {
        val arr = JSONArray()
        reasons.forEach { arr.put(it) }
        return CheckHistoryEntity(
            checkTypeName = checkType.name,
            inputSummary = inputSummary,
            verdictName = verdict.name,
            score = score,
            reasonsJson = arr.toString(),
            evidence = evidence,
            advice = advice,
            verdictActionInstruction = verdictActionInstruction,
            estimatedSavedKes = estimatedSavedKes,
            timestamp = timestamp
        )
    }

    private fun CheckHistoryEntity.toDomain(): CheckResult {
        val type = runCatching { CheckType.valueOf(checkTypeName) }.getOrDefault(CheckType.BUSINESS_NAME)
        val verdict = runCatching { ScamVerdict.valueOf(verdictName) }.getOrDefault(ScamVerdict.CAUTION)
        val reasons = mutableListOf<String>()
        runCatching {
            val arr = JSONArray(reasonsJson)
            for (i in 0 until arr.length()) {
                reasons.add(arr.getString(i))
            }
        }
        return CheckResult(
            id = id,
            checkType = type,
            inputSummary = inputSummary,
            verdict = verdict,
            score = score,
            reasons = reasons,
            evidence = evidence,
            advice = advice,
            verdictActionInstruction = verdictActionInstruction,
            estimatedSavedKes = estimatedSavedKes,
            timestamp = timestamp
        )
    }
}
