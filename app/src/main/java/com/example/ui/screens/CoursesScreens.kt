package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.LockOpen
import androidx.compose.material.icons.filled.PhoneAndroid
import androidx.compose.material.icons.filled.School
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.data.content.CoursesCatalog
import com.example.data.local.CourseProgressEntity
import com.example.data.model.SkillCourse
import com.example.ui.CoursePaymentState
import com.example.ui.components.AdaptiveCenteredColumn
import com.example.ui.components.TopScreenHeader
import com.example.ui.components.WhatsAppShareButton
import com.example.ui.theme.CrispWhite
import com.example.ui.theme.JetBlack
import com.example.ui.theme.KenyaGreen
import com.example.ui.theme.KenyaGreenDark
import com.example.ui.theme.KenyaGreenSoft
import com.example.ui.theme.VerdictCautionBg
import com.example.ui.theme.VerdictScam
import com.example.ui.theme.VerdictScamBg
import com.example.util.ShareUtils

@Composable
fun CoursesHubScreen(
    progressMap: Map<String, CourseProgressEntity>,
    onCourseClick: (String) -> Unit,
    onOpenSettings: () -> Unit
) {
    var selectedTab by rememberSaveable { mutableIntStateOf(0) }
    val allCourses = CoursesCatalog.allCourses
    val unlockedCourses = allCourses.filter { progressMap[it.id]?.isUnlocked == true }
    val lockedCourses = allCourses.filter { progressMap[it.id]?.isUnlocked != true }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        TopScreenHeader(
            title = "Learn Profitable Skills",
            subtitle = "All 15 Kenya Practical Courses • 50 KES Each",
            onOpenSettings = onOpenSettings
        )

        TabRow(
            selectedTabIndex = selectedTab,
            containerColor = MaterialTheme.colorScheme.surface,
            contentColor = KenyaGreen,
            indicator = { tabPositions ->
                TabRowDefaults.SecondaryIndicator(
                    modifier = Modifier.tabIndicatorOffset(tabPositions[selectedTab]),
                    color = KenyaGreen
                )
            }
        ) {
            Tab(
                selected = selectedTab == 0,
                onClick = { selectedTab = 0 },
                text = { Text("All 15 Courses (50 KES)", fontWeight = FontWeight.Bold) },
                modifier = Modifier.testTag("tab_all_courses")
            )
            Tab(
                selected = selectedTab == 1,
                onClick = { selectedTab = 1 },
                text = { Text("My Courses (${unlockedCourses.size})", fontWeight = FontWeight.Bold) },
                modifier = Modifier.testTag("tab_my_courses")
            )
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            if (selectedTab == 0) {
                item {
                    AdaptiveCenteredColumn {
                        Surface(
                            color = KenyaGreenSoft,
                            shape = RoundedCornerShape(14.dp),
                            border = BorderStroke(1.dp, KenyaGreen),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(Icons.Filled.School, contentDescription = null, tint = KenyaGreen)
                                Spacer(modifier = Modifier.width(10.dp))
                                Text(
                                    text = "Real skills only — zero get-rich-quick lies. Pay 50 KES via M-Pesa STK Push to unlock all 5 full step-by-step lessons inside the app.",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = JetBlack
                                )
                            }
                        }
                    }
                }

                items(allCourses, key = { it.id }) { course ->
                    AdaptiveCenteredColumn {
                        CourseSummaryCard(
                            course = course,
                            progress = progressMap[course.id],
                            onClick = { onCourseClick(course.id) }
                        )
                    }
                }
            } else {
                if (unlockedCourses.isNotEmpty()) {
                    item {
                        AdaptiveCenteredColumn {
                            Text(
                                text = "Unlocked Courses (${unlockedCourses.size})",
                                style = MaterialTheme.typography.titleLarge,
                                color = KenyaGreen
                            )
                        }
                    }
                    items(unlockedCourses, key = { "unlocked_${it.id}" }) { course ->
                        AdaptiveCenteredColumn {
                            CourseSummaryCard(
                                course = course,
                                progress = progressMap[course.id],
                                onClick = { onCourseClick(course.id) }
                            )
                        }
                    }
                } else {
                    item {
                        AdaptiveCenteredColumn {
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(16.dp),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                            ) {
                                Column(
                                    modifier = Modifier.padding(20.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Text(
                                        text = "No unlocked courses yet",
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = "Pick any skill below and unlock all 5 step-by-step lessons for 50 KES.",
                                        style = MaterialTheme.typography.bodyMedium
                                    )
                                }
                            }
                        }
                    }
                }

                if (lockedCourses.isNotEmpty()) {
                    item {
                        AdaptiveCenteredColumn {
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = "Locked Courses — 50 KES Each (${lockedCourses.size})",
                                style = MaterialTheme.typography.titleLarge
                            )
                        }
                    }
                    items(lockedCourses, key = { "locked_${it.id}" }) { course ->
                        AdaptiveCenteredColumn {
                            CourseSummaryCard(
                                course = course,
                                progress = progressMap[course.id],
                                onClick = { onCourseClick(course.id) }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun CourseSummaryCard(
    course: SkillCourse,
    progress: CourseProgressEntity?,
    onClick: () -> Unit
) {
    val isUnlocked = progress?.isUnlocked == true
    val completedCount = progress?.completedLessonNumbers()?.size ?: 0
    val totalLessons = course.lessons.size

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .testTag("course_card_${course.id}"),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(
            width = if (isUnlocked) 2.dp else 1.dp,
            color = if (isUnlocked) KenyaGreen else MaterialTheme.colorScheme.outline
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "${course.number}. ${course.title}",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.weight(1f)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Surface(
                    color = if (isUnlocked) KenyaGreen else JetBlack,
                    contentColor = CrispWhite,
                    shape = RoundedCornerShape(100.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = if (isUnlocked) Icons.Filled.LockOpen else Icons.Filled.Lock,
                            contentDescription = null,
                            modifier = Modifier.size(14.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = if (isUnlocked) "UNLOCKED" else "50 KES",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(6.dp))
            Text(text = course.shortSummary, style = MaterialTheme.typography.bodyMedium)
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Level: ${course.level} • Earn: ${course.howMuchYouEarn}",
                style = MaterialTheme.typography.labelMedium,
                color = KenyaGreen
            )

            if (isUnlocked) {
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = "Progress: $completedCount of $totalLessons lessons done",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(4.dp))
                LinearProgressIndicator(
                    progress = { completedCount.toFloat() / totalLessons.toFloat() },
                    color = KenyaGreen,
                    trackColor = KenyaGreenSoft,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp)
                        .clip(RoundedCornerShape(8.dp))
                )
            }
        }
    }
}

@Composable
fun CourseDetailScreen(
    course: SkillCourse,
    progress: CourseProgressEntity?,
    savedPhone: String,
    paymentState: CoursePaymentState,
    onBack: () -> Unit,
    onBuy50KesClick: (String) -> Unit,
    onMarkLessonDone: (Int) -> Unit,
    onLearnAnotherSkill: () -> Unit,
    onOpenSettings: () -> Unit
) {
    val context = LocalContext.current
    var phoneInput by rememberSaveable(savedPhone) { mutableStateOf(savedPhone) }
    var currentLessonIndex by rememberSaveable(course.id) { mutableIntStateOf(0) }

    val isUnlocked = progress?.isUnlocked == true
    val completedSet = progress?.completedLessonNumbers() ?: emptySet()
    val allFinished = isUnlocked && completedSet.size >= course.lessons.size

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        TopScreenHeader(
            title = "${course.number}. ${course.title}",
            subtitle = if (isUnlocked) "Unlocked • ${completedSet.size}/${course.lessons.size} Lessons Done" else "50 KES • Beginner Level",
            onBack = onBack,
            onOpenSettings = onOpenSettings
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            AdaptiveCenteredColumn {
                if (!isUnlocked) {
                    // Course Overview + 50 KES Checkout
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = course.title,
                                style = MaterialTheme.typography.headlineMedium,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(text = course.shortSummary, style = MaterialTheme.typography.bodyLarge)
                            Spacer(modifier = Modifier.height(12.dp))

                            MetadataBadgeLine("How much you can earn:", course.howMuchYouEarn)
                            MetadataBadgeLine("How long it takes:", course.howLongItTakes)
                            MetadataBadgeLine("Level:", course.level)

                            Spacer(modifier = Modifier.height(12.dp))
                            Text(
                                text = "What you will learn (5 Points):",
                                style = MaterialTheme.typography.titleMedium,
                                color = KenyaGreen,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            course.whatYouLearn.forEachIndexed { idx, point ->
                                Text(
                                    text = "${idx + 1}. $point",
                                    style = MaterialTheme.typography.bodyMedium,
                                    modifier = Modifier.padding(vertical = 3.dp)
                                )
                            }

                            Spacer(modifier = Modifier.height(12.dp))
                            Text(
                                text = "5 Full Lessons Inside:",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            course.lessons.forEach { lesson ->
                                Text(
                                    text = "• Lesson ${lesson.lessonNumber}: ${lesson.title}",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.padding(vertical = 2.dp)
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    // Automated 50 KES Payment Card
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = KenyaGreenSoft),
                        border = BorderStroke(2.dp, KenyaGreen)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = "Unlock Full Course — 50 KES Only",
                                style = MaterialTheme.typography.titleLarge,
                                color = JetBlack,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "Enter your Safaricom/Airtel M-Pesa number (07XX...) for instant automated IntaSend STK Push.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color(0xFF284338)
                            )
                            Spacer(modifier = Modifier.height(10.dp))

                            OutlinedTextField(
                                value = phoneInput,
                                onValueChange = { phoneInput = it },
                                label = { Text("Phone Number (07XX...)") },
                                placeholder = { Text("0712345678") },
                                leadingIcon = {
                                    Icon(Icons.Filled.PhoneAndroid, contentDescription = null, tint = KenyaGreen)
                                },
                                singleLine = true,
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(CrispWhite, RoundedCornerShape(14.dp))
                                    .testTag("course_phone_input")
                            )

                            Spacer(modifier = Modifier.height(12.dp))

                            if (paymentState is CoursePaymentState.WaitingForMpesaPin && paymentState.courseId == course.id) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 8.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    CircularProgressIndicator(color = KenyaGreen, modifier = Modifier.size(28.dp))
                                    Spacer(modifier = Modifier.width(12.dp))
                                    Text(
                                        text = "We are sending a prompt to your phone, enter your PIN",
                                        style = MaterialTheme.typography.titleMedium,
                                        color = JetBlack,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            } else {
                                if (paymentState is CoursePaymentState.Error && paymentState.courseId == course.id) {
                                    Surface(
                                        color = VerdictScamBg,
                                        shape = RoundedCornerShape(12.dp),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Text(
                                            text = paymentState.message,
                                            color = VerdictScam,
                                            style = MaterialTheme.typography.bodyMedium,
                                            modifier = Modifier.padding(12.dp)
                                        )
                                    }
                                    Spacer(modifier = Modifier.height(10.dp))
                                }

                                Button(
                                    onClick = { onBuy50KesClick(phoneInput) },
                                    shape = RoundedCornerShape(14.dp),
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = KenyaGreen,
                                        contentColor = CrispWhite
                                    ),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(54.dp)
                                        .testTag("buy_course_50_kes_button")
                                ) {
                                    Icon(Icons.Filled.LockOpen, contentDescription = null)
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = "Buy Course - 50 KES",
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    WhatsAppShareButton(
                        label = "Share on WhatsApp",
                        onClick = {
                            ShareUtils.shareOnWhatsApp(
                                context,
                                "🎓 *Learn ${course.title} (50 KES Only)* on *Is This Business Legit?*\n${course.shortSummary}\nEarn: ${course.howMuchYouEarn}\nReal practical Kenyan skills!"
                            )
                        },
                        modifier = Modifier.fillMaxWidth(),
                        testTag = "share_course_${course.id}"
                    )
                } else {
                    // UNLOCKED FULL IN-APP LESSON READER
                    if (paymentState is CoursePaymentState.Unlocked && paymentState.courseId == course.id) {
                        Surface(
                            color = KenyaGreenSoft,
                            shape = RoundedCornerShape(14.dp),
                            border = BorderStroke(1.5.dp, KenyaGreen),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = 12.dp)
                        ) {
                            Row(
                                modifier = Modifier.padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(Icons.Filled.CheckCircle, contentDescription = null, tint = KenyaGreen)
                                Spacer(modifier = Modifier.width(10.dp))
                                Text(
                                    text = "Course Unlocked! Saved in My Courses — read all 5 lessons below anytime.",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = KenyaGreenDark,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }

                    // Celebration card once all 5 lessons are done
                    if (allFinished) {
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = 14.dp)
                                .testTag("course_finished_banner"),
                            shape = RoundedCornerShape(20.dp),
                            colors = CardDefaults.cardColors(containerColor = JetBlack),
                            border = BorderStroke(2.dp, KenyaGreen)
                        ) {
                            Column(
                                modifier = Modifier.padding(20.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.EmojiEvents,
                                    contentDescription = "Course Finished",
                                    tint = Color(0xFFFBBF24),
                                    modifier = Modifier.size(48.dp)
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = "Congratulations! You finished this skill!",
                                    style = MaterialTheme.typography.headlineMedium,
                                    color = CrispWhite,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = "Hongera! Umekamilisha masomo yote 5 ya ${course.title}. Sasa anza kutumia ujuzi huu kujipatia kipato halali.",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = Color(0xFFA7F3D0)
                                )
                                Spacer(modifier = Modifier.height(14.dp))
                                Button(
                                    onClick = onLearnAnotherSkill,
                                    colors = ButtonDefaults.buttonColors(containerColor = KenyaGreen),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(50.dp)
                                        .testTag("learn_another_skill_button")
                                ) {
                                    Text("Learn Another Skill - 50 KES", style = MaterialTheme.typography.titleMedium)
                                }
                            }
                        }
                    }

                    // Progress indicator: Lesson X of 5
                    val currentLesson = course.lessons[currentLessonIndex.coerceIn(0, course.lessons.lastIndex)]
                    val isCurrentLessonDone = completedSet.contains(currentLesson.lessonNumber)

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "Lesson ${currentLesson.lessonNumber} of ${course.lessons.size}",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = KenyaGreen,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "${completedSet.size}/${course.lessons.size} Done",
                                    style = MaterialTheme.typography.labelLarge
                                )
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                            LinearProgressIndicator(
                                progress = { completedSet.size.toFloat() / course.lessons.size.toFloat() },
                                color = KenyaGreen,
                                trackColor = KenyaGreenSoft,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(8.dp)
                                    .clip(RoundedCornerShape(8.dp))
                            )
                            Spacer(modifier = Modifier.height(10.dp))

                            // Lesson selector pills 1..5
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                course.lessons.forEachIndexed { idx, l ->
                                    val selected = idx == currentLessonIndex
                                    val done = completedSet.contains(l.lessonNumber)
                                    Surface(
                                        onClick = { currentLessonIndex = idx },
                                        shape = CircleShape,
                                        color = when {
                                            selected -> JetBlack
                                            done -> KenyaGreen
                                            else -> MaterialTheme.colorScheme.surfaceVariant
                                        },
                                        modifier = Modifier
                                            .weight(1f)
                                            .height(42.dp)
                                            .testTag("lesson_pill_${l.lessonNumber}")
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Text(
                                                text = if (done && !selected) "✓ ${l.lessonNumber}" else "${l.lessonNumber}",
                                                color = if (selected || done) CrispWhite else MaterialTheme.colorScheme.onSurface,
                                                fontWeight = FontWeight.Bold
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    // Full Step-by-Step Lesson Content
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                    ) {
                        Column(modifier = Modifier.padding(18.dp)) {
                            Text(
                                text = "Lesson ${currentLesson.lessonNumber}: ${currentLesson.title}",
                                style = MaterialTheme.typography.headlineMedium,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(12.dp))

                            currentLesson.steps.forEach { step ->
                                Text(
                                    text = step,
                                    style = MaterialTheme.typography.bodyLarge,
                                    modifier = Modifier.padding(vertical = 5.dp)
                                )
                            }

                            Spacer(modifier = Modifier.height(12.dp))
                            Surface(
                                color = KenyaGreenSoft,
                                shape = RoundedCornerShape(12.dp),
                                border = BorderStroke(1.dp, KenyaGreen),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(modifier = Modifier.padding(12.dp)) {
                                    Text(
                                        text = "Mfano Halisi (Kenya Swahili Example):",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = KenyaGreenDark
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = currentLesson.kenyaSwahiliExample,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = JetBlack
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(10.dp))
                            Surface(
                                color = VerdictCautionBg,
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(modifier = Modifier.padding(12.dp)) {
                                    Text(
                                        text = "Action Step Today:",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = JetBlack
                                    )
                                    Spacer(modifier = Modifier.height(2.dp))
                                    Text(
                                        text = currentLesson.actionTip,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = JetBlack
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(16.dp))

                            Button(
                                onClick = {
                                    onMarkLessonDone(currentLesson.lessonNumber)
                                    if (currentLessonIndex < course.lessons.lastIndex) {
                                        currentLessonIndex += 1
                                    }
                                },
                                shape = RoundedCornerShape(14.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = if (isCurrentLessonDone) JetBlack else KenyaGreen,
                                    contentColor = CrispWhite
                                ),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(54.dp)
                                    .testTag("mark_lesson_done_button")
                            ) {
                                Icon(Icons.Filled.CheckCircle, contentDescription = null)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = if (isCurrentLessonDone) {
                                        "Marked as Done ✓"
                                    } else {
                                        "Mark as Done"
                                    },
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                            }

                            Spacer(modifier = Modifier.height(10.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                OutlinedButton(
                                    onClick = { if (currentLessonIndex > 0) currentLessonIndex -= 1 },
                                    enabled = currentLessonIndex > 0,
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(48.dp)
                                ) {
                                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null)
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text("Prev")
                                }
                                OutlinedButton(
                                    onClick = {
                                        if (currentLessonIndex < course.lessons.lastIndex) currentLessonIndex += 1
                                    },
                                    enabled = currentLessonIndex < course.lessons.lastIndex,
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(48.dp)
                                ) {
                                    Text("Next")
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null)
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))
                    WhatsAppShareButton(
                        label = "Share Course on WhatsApp",
                        onClick = {
                            ShareUtils.shareOnWhatsApp(
                                context,
                                "🎓 I'm learning *${course.title}* for 50 KES on *Is This Business Legit?* — real practical Kenyan skills!"
                            )
                        },
                        modifier = Modifier.fillMaxWidth(),
                        testTag = "share_unlocked_course_${course.id}"
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }
}

@Composable
private fun MetadataBadgeLine(label: String, value: String) {
    Row(modifier = Modifier.padding(vertical = 2.dp)) {
        Text(
            text = "$label ",
            style = MaterialTheme.typography.labelLarge,
            color = KenyaGreen
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.SemiBold
        )
    }
}
