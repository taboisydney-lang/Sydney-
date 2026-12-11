package com.example.ui

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.data.content.CoursesCatalog
import com.example.data.model.CheckType
import com.example.ui.components.ServerSettingsDialog
import com.example.ui.screens.CheckResultScreen
import com.example.ui.screens.CheckScreen
import com.example.ui.screens.CommunityScreen
import com.example.ui.screens.CourseDetailScreen
import com.example.ui.screens.CoursesHubScreen
import com.example.ui.screens.HistoryScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.LegitJobsScreen
import com.example.ui.screens.ReportScamScreen
import com.example.ui.screens.ScamAlertsTodayScreen
import com.example.ui.screens.ScamSchoolScreen
import com.example.ui.theme.CrispWhite
import com.example.ui.theme.JetBlack
import com.example.ui.theme.KenyaGreen
import com.example.ui.theme.KenyaGreenSoft

object AppRoutes {
    const val HOME = "home"
    const val CHECK = "check"
    const val CHECK_RESULT = "check_result"
    const val COURSES = "courses"
    const val COURSE_DETAIL = "course_detail/{courseId}"
    const val COMMUNITY = "community"
    const val HISTORY = "history"
    const val SCAM_ALERTS = "scam_alerts"
    const val REPORT_SCAM = "report_scam"
    const val LEGIT_JOBS = "legit_jobs"
    const val SCAM_SCHOOL = "scam_school"

    fun courseDetail(courseId: String) = "course_detail/$courseId"
}

private data class BottomTab(
    val route: String,
    val label: String,
    val icon: ImageVector
)

private val bottomTabs = listOf(
    BottomTab(AppRoutes.HOME, "Home", Icons.Filled.Home),
    BottomTab(AppRoutes.CHECK, "Check 3/-", Icons.Filled.VerifiedUser),
    BottomTab(AppRoutes.COURSES, "Skills 50/-", Icons.Filled.School),
    BottomTab(AppRoutes.COMMUNITY, "Community", Icons.Filled.Groups),
    BottomTab(AppRoutes.HISTORY, "History", Icons.Filled.History)
)

@Composable
fun LegitCheckApp(viewModel: AppViewModel = viewModel()) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    var showServerSettings by rememberSaveable { mutableStateOf(false) }

    val backendUrl by viewModel.backendUrl.collectAsStateWithLifecycle()
    val savedPhone by viewModel.savedPhone.collectAsStateWithLifecycle()
    val historyList by viewModel.historyList.collectAsStateWithLifecycle()
    val totalSavedKes by viewModel.totalSavedKes.collectAsStateWithLifecycle()
    val scamsAvoidedCount by viewModel.scamsAvoidedCount.collectAsStateWithLifecycle()
    val communityReports by viewModel.communityReports.collectAsStateWithLifecycle()
    val courseProgressMap by viewModel.courseProgressMap.collectAsStateWithLifecycle()

    val selectedCheckType by viewModel.selectedCheckType.collectAsStateWithLifecycle()
    val checkInputText by viewModel.checkInputText.collectAsStateWithLifecycle()
    val checkScreenshotUri by viewModel.checkScreenshotUri.collectAsStateWithLifecycle()
    val checkFlowState by viewModel.checkFlowState.collectAsStateWithLifecycle()
    val activeResult by viewModel.activeResult.collectAsStateWithLifecycle()
    val coursePaymentState by viewModel.coursePaymentState.collectAsStateWithLifecycle()
    val reportSubmitState by viewModel.reportSubmitState.collectAsStateWithLifecycle()
    val reportPrefillText by viewModel.reportPrefillText.collectAsStateWithLifecycle()
    val isRefreshingCommunity by viewModel.isRefreshingCommunity.collectAsStateWithLifecycle()

    fun navigateTopTab(route: String) {
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    val showBottomBar = currentRoute in bottomTabs.map { it.route }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        bottomBar = {
            if (showBottomBar) {
                NavigationBar(
                    containerColor = MaterialTheme.colorScheme.surface,
                    contentColor = JetBlack
                ) {
                    bottomTabs.forEach { tab ->
                        val selected = currentRoute == tab.route
                        NavigationBarItem(
                            selected = selected,
                            onClick = { navigateTopTab(tab.route) },
                            icon = {
                                Icon(
                                    imageVector = tab.icon,
                                    contentDescription = tab.label
                                )
                            },
                            label = {
                                Text(
                                    text = tab.label,
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = CrispWhite,
                                selectedTextColor = KenyaGreen,
                                indicatorColor = KenyaGreen,
                                unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                            ),
                            modifier = Modifier.testTag("nav_${tab.route}")
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = AppRoutes.HOME,
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            composable(AppRoutes.HOME) {
                HomeScreen(
                    totalSavedKes = totalSavedKes,
                    scamsAvoidedCount = scamsAvoidedCount,
                    totalChecksCount = historyList.size,
                    onSearchSubmit = { query ->
                        viewModel.prepareQuickCheck(query)
                        navigateTopTab(AppRoutes.CHECK)
                    },
                    onCheckNowClick = {
                        navigateTopTab(AppRoutes.CHECK)
                    },
                    onScamAlertsClick = {
                        navController.navigate(AppRoutes.SCAM_ALERTS)
                    },
                    onReportScamClick = {
                        viewModel.clearReportState()
                        navController.navigate(AppRoutes.REPORT_SCAM)
                    },
                    onLegitJobsClick = {
                        navController.navigate(AppRoutes.LEGIT_JOBS)
                    },
                    onLearnSkillsClick = {
                        navigateTopTab(AppRoutes.COURSES)
                    },
                    onScamSchoolClick = {
                        navController.navigate(AppRoutes.SCAM_SCHOOL)
                    },
                    onCommunityClick = {
                        navigateTopTab(AppRoutes.COMMUNITY)
                    },
                    onHistoryClick = {
                        navigateTopTab(AppRoutes.HISTORY)
                    },
                    onQuickCheckWeeklyScam = { query ->
                        viewModel.prepareQuickCheck(query, CheckType.WHATSAPP_MESSAGE)
                        navigateTopTab(AppRoutes.CHECK)
                    },
                    onOpenSettings = { showServerSettings = true }
                )
            }

            composable(AppRoutes.CHECK) {
                CheckScreen(
                    selectedType = selectedCheckType,
                    inputText = checkInputText,
                    screenshotUri = checkScreenshotUri,
                    savedPhone = savedPhone,
                    flowState = checkFlowState,
                    onSelectType = viewModel::selectCheckType,
                    onInputChange = viewModel::updateCheckInput,
                    onScreenshotPicked = viewModel::updateCheckScreenshot,
                    onPay3KesClick = viewModel::pay3KesAndRunLiveAiCheck,
                    onResetFlow = viewModel::resetCheckForAnother,
                    onOpenSettings = { showServerSettings = true },
                    onResultReady = {
                        viewModel.resetCheckForAnother()
                        navController.navigate(AppRoutes.CHECK_RESULT)
                    }
                )
            }

            composable(AppRoutes.CHECK_RESULT) {
                val result = activeResult
                if (result != null) {
                    CheckResultScreen(
                        result = result,
                        onBack = { navController.popBackStack() },
                        onCheckAnother = {
                            viewModel.resetCheckForAnother()
                            navController.popBackStack()
                            navigateTopTab(AppRoutes.CHECK)
                        },
                        onReportThis = {
                            viewModel.prepareReportFromResult(result)
                            navController.navigate(AppRoutes.REPORT_SCAM)
                        }
                    )
                }
            }

            composable(AppRoutes.COURSES) {
                CoursesHubScreen(
                    progressMap = courseProgressMap,
                    onCourseClick = { courseId ->
                        viewModel.resetCoursePaymentState()
                        navController.navigate(AppRoutes.courseDetail(courseId))
                    },
                    onOpenSettings = { showServerSettings = true }
                )
            }

            composable(
                route = AppRoutes.COURSE_DETAIL,
                arguments = listOf(navArgument("courseId") { type = NavType.StringType })
            ) { entry ->
                val courseId = entry.arguments?.getString("courseId").orEmpty()
                val course = CoursesCatalog.findById(courseId)
                if (course != null) {
                    CourseDetailScreen(
                        course = course,
                        progress = courseProgressMap[course.id],
                        savedPhone = savedPhone,
                        paymentState = coursePaymentState,
                        onBack = { navController.popBackStack() },
                        onBuy50KesClick = { phone ->
                            viewModel.pay50KesToUnlockCourse(course.id, course.title, phone)
                        },
                        onMarkLessonDone = { lessonNum ->
                            viewModel.markCourseLessonDone(course.id, lessonNum)
                        },
                        onLearnAnotherSkill = {
                            navController.popBackStack()
                        },
                        onOpenSettings = { showServerSettings = true }
                    )
                }
            }

            composable(AppRoutes.COMMUNITY) {
                CommunityScreen(
                    reports = communityReports,
                    isRefreshing = isRefreshingCommunity,
                    onRefresh = viewModel::refreshCommunityFromBackend,
                    onVoteScam = viewModel::voteCommunityScam,
                    onReportNewClick = {
                        viewModel.clearReportState()
                        navController.navigate(AppRoutes.REPORT_SCAM)
                    }
                )
            }

            composable(AppRoutes.HISTORY) {
                HistoryScreen(
                    historyList = historyList,
                    totalSavedKes = totalSavedKes,
                    scamsAvoidedCount = scamsAvoidedCount,
                    onHistoryItemClick = { item ->
                        viewModel.openResultFromHistory(item)
                        navController.navigate(AppRoutes.CHECK_RESULT)
                    },
                    onStartNewCheckClick = {
                        navigateTopTab(AppRoutes.CHECK)
                    },
                    onOpenScamSchool = {
                        navController.navigate(AppRoutes.SCAM_SCHOOL)
                    }
                )
            }

            composable(AppRoutes.SCAM_ALERTS) {
                ScamAlertsTodayScreen(onBack = { navController.popBackStack() })
            }

            composable(AppRoutes.REPORT_SCAM) {
                ReportScamScreen(
                    prefillDescription = reportPrefillText,
                    submitState = reportSubmitState,
                    onBack = { navController.popBackStack() },
                    onSubmitReport = viewModel::submitScamReport,
                    onResetState = viewModel::clearReportState,
                    onGoToCommunity = {
                        navController.popBackStack()
                        navigateTopTab(AppRoutes.COMMUNITY)
                    }
                )
            }

            composable(AppRoutes.LEGIT_JOBS) {
                LegitJobsScreen(
                    onBack = { navController.popBackStack() },
                    onCheckJobClick = { prefill ->
                        viewModel.prepareQuickCheck(prefill, CheckType.JOB_OFFER)
                        navController.popBackStack()
                        navigateTopTab(AppRoutes.CHECK)
                    }
                )
            }

            composable(AppRoutes.SCAM_SCHOOL) {
                ScamSchoolScreen(onBack = { navController.popBackStack() })
            }
        }
    }

    if (showServerSettings) {
        ServerSettingsDialog(
            currentUrl = backendUrl,
            onDismiss = { showServerSettings = false },
            onSave = viewModel::saveBackendUrl
        )
    }
}
