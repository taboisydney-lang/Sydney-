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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.OpenInNew
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Savings
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.content.AppStaticContent
import com.example.data.model.CheckResult
import com.example.ui.components.AdaptiveCenteredColumn
import com.example.ui.components.TopScreenHeader
import com.example.ui.components.VerdictBadge
import com.example.ui.components.WhatsAppShareButton
import com.example.ui.theme.CrispWhite
import com.example.ui.theme.JetBlack
import com.example.ui.theme.KenyaGreen
import com.example.ui.theme.KenyaGreenDark
import com.example.ui.theme.KenyaGreenSoft
import com.example.ui.theme.VerdictScam
import com.example.ui.theme.VerdictScamBg
import com.example.util.ShareUtils
import java.text.NumberFormat
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun ScamAlertsTodayScreen(
    onBack: () -> Unit
) {
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        TopScreenHeader(
            title = "Scam Alert Today — FREE",
            subtitle = "Tahadhari 5 za utapeli leo Kenya",
            onBack = onBack
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            items(AppStaticContent.scamAlertsToday, key = { it.id }) { alert ->
                AdaptiveCenteredColumn {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("scam_alert_${alert.id}"),
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.5.dp, VerdictScam)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Surface(
                                color = VerdictScam,
                                contentColor = CrispWhite,
                                shape = RoundedCornerShape(100.dp)
                            ) {
                                Text(
                                    text = alert.categoryTag,
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                )
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = alert.title,
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(8.dp))

                            Surface(
                                color = VerdictScamBg,
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(modifier = Modifier.padding(12.dp)) {
                                    Text(
                                        text = "Example Message:",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = VerdictScam,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = alert.exampleMessage,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = JetBlack
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(10.dp))
                            Text(
                                text = "Why it is a scam:",
                                style = MaterialTheme.typography.titleMedium,
                                color = VerdictScam,
                                fontWeight = FontWeight.Bold
                            )
                            Text(text = alert.whyScam, style = MaterialTheme.typography.bodyMedium)

                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "How to avoid:",
                                style = MaterialTheme.typography.titleMedium,
                                color = KenyaGreen,
                                fontWeight = FontWeight.Bold
                            )
                            Text(text = alert.howToAvoid, style = MaterialTheme.typography.bodyMedium)

                            Spacer(modifier = Modifier.height(12.dp))
                            WhatsAppShareButton(
                                label = "Share Alert",
                                onClick = {
                                    ShareUtils.shareOnWhatsApp(
                                        context,
                                        "🚨 *SCAM ALERT TODAY — ${alert.title}*\nExample: ${alert.exampleMessage}\nWhy SCAM: ${alert.whyScam}\nHow to avoid: ${alert.howToAvoid}"
                                    )
                                },
                                modifier = Modifier.fillMaxWidth(),
                                testTag = "share_alert_${alert.id}"
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun LegitJobsScreen(
    onBack: () -> Unit,
    onCheckJobClick: (String) -> Unit
) {
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        TopScreenHeader(
            title = "Legit Online Jobs — FREE",
            subtitle = "Real platforms that NEVER ask you for money",
            onBack = onBack
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(AppStaticContent.legitJobPlatforms, key = { it.id }) { platform ->
                AdaptiveCenteredColumn {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("legit_job_${platform.id}"),
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, KenyaGreen)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = platform.name,
                                    style = MaterialTheme.typography.titleLarge,
                                    fontWeight = FontWeight.Bold
                                )
                                Surface(
                                    color = KenyaGreenSoft,
                                    contentColor = KenyaGreenDark,
                                    shape = RoundedCornerShape(100.dp)
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Icon(
                                            imageVector = Icons.Filled.CheckCircle,
                                            contentDescription = null,
                                            tint = KenyaGreen,
                                            modifier = Modifier.size(16.dp)
                                        )
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text(
                                            text = "LEGIT",
                                            style = MaterialTheme.typography.labelMedium,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                            }

                            Spacer(modifier = Modifier.height(6.dp))
                            Text(text = platform.description, style = MaterialTheme.typography.bodyMedium)
                            Spacer(modifier = Modifier.height(8.dp))

                            Text(
                                text = "Does it ask for money? ${platform.asksForMoney}",
                                style = MaterialTheme.typography.titleMedium,
                                color = KenyaGreen,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "Official Link: ${platform.joinUrl}",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )

                            Spacer(modifier = Modifier.height(12.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                OutlinedButton(
                                    onClick = { ShareUtils.openExternalUrl(context, platform.joinUrl) },
                                    shape = RoundedCornerShape(12.dp),
                                    border = BorderStroke(1.5.dp, KenyaGreen),
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(48.dp)
                                        .testTag("join_${platform.id}")
                                ) {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Filled.OpenInNew,
                                        contentDescription = null,
                                        tint = KenyaGreen,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text("Join Free", color = KenyaGreen)
                                }

                                Button(
                                    onClick = { onCheckJobClick(platform.checkPreFill) },
                                    shape = RoundedCornerShape(12.dp),
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = JetBlack,
                                        contentColor = CrispWhite
                                    ),
                                    modifier = Modifier
                                        .weight(1.3f)
                                        .height(48.dp)
                                        .testTag("check_job_${platform.id}")
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.VerifiedUser,
                                        contentDescription = null,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text("Check this job - 3 KES", maxLines = 1)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ScamSchoolScreen(
    onBack: () -> Unit
) {
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        TopScreenHeader(
            title = "Scam School — FREE",
            subtitle = "10 lessons (1 minute each) to protect your money",
            onBack = onBack
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(AppStaticContent.scamSchoolLessons, key = { it.number }) { lesson ->
                AdaptiveCenteredColumn {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("scam_school_lesson_${lesson.number}"),
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    modifier = Modifier
                                        .size(38.dp)
                                        .clip(CircleShape)
                                        .background(KenyaGreen),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = "${lesson.number}",
                                        style = MaterialTheme.typography.titleMedium,
                                        color = CrispWhite,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                Spacer(modifier = Modifier.width(12.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = lesson.title,
                                        style = MaterialTheme.typography.titleLarge,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = "1 min lesson",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = KenyaGreen
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(10.dp))
                            lesson.lines.forEach { line ->
                                Text(
                                    text = "• $line",
                                    style = MaterialTheme.typography.bodyLarge,
                                    modifier = Modifier.padding(vertical = 2.dp)
                                )
                            }

                            Spacer(modifier = Modifier.height(8.dp))
                            Surface(
                                color = VerdictScamBg,
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = lesson.example,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = JetBlack,
                                    modifier = Modifier.padding(10.dp)
                                )
                            }

                            Spacer(modifier = Modifier.height(10.dp))
                            WhatsAppShareButton(
                                label = "Share Lesson on WhatsApp",
                                onClick = {
                                    ShareUtils.shareOnWhatsApp(
                                        context,
                                        "📚 *Scam School #${lesson.number}: ${lesson.title}*\n${lesson.lines.joinToString("\n")}\n${lesson.example}"
                                    )
                                },
                                modifier = Modifier.fillMaxWidth(),
                                testTag = "share_lesson_${lesson.number}"
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun HistoryScreen(
    historyList: List<CheckResult>,
    totalSavedKes: Int,
    scamsAvoidedCount: Int,
    onHistoryItemClick: (CheckResult) -> Unit,
    onStartNewCheckClick: () -> Unit,
    onOpenScamSchool: () -> Unit
) {
    val kesFormat = NumberFormat.getNumberInstance(Locale.US)
    val dateFormat = SimpleDateFormat("dd MMM, HH:mm", Locale.getDefault())

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        TopScreenHeader(
            title = "My History — FREE",
            subtitle = "All checks done & money protected"
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                AdaptiveCenteredColumn {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = KenyaGreenSoft),
                        border = BorderStroke(2.dp, KenyaGreen)
                    ) {
                        Row(
                            modifier = Modifier.padding(18.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(54.dp)
                                    .clip(CircleShape)
                                    .background(KenyaGreen),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Savings,
                                    contentDescription = "Total Saved",
                                    tint = CrispWhite,
                                    modifier = Modifier.size(30.dp)
                                )
                            }
                            Spacer(modifier = Modifier.width(14.dp))
                            Column {
                                Text(
                                    text = "You saved ~${kesFormat.format(totalSavedKes)} KES",
                                    style = MaterialTheme.typography.headlineMedium,
                                    color = JetBlack,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "$scamsAvoidedCount scams/risks avoided • ${historyList.size} total checks",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = Color(0xFF284338)
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    OutlinedButton(
                        onClick = onOpenScamSchool,
                        shape = RoundedCornerShape(14.dp),
                        border = BorderStroke(1.5.dp, KenyaGreen),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("history_open_scam_school")
                    ) {
                        Icon(Icons.Filled.School, contentDescription = null, tint = KenyaGreen)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Read Scam School (10 Free Lessons)", color = KenyaGreen)
                    }
                }
            }

            if (historyList.isEmpty()) {
                item {
                    AdaptiveCenteredColumn {
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(18.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(24.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.History,
                                    contentDescription = null,
                                    tint = KenyaGreen,
                                    modifier = Modifier.size(48.dp)
                                )
                                Spacer(modifier = Modifier.height(10.dp))
                                Text(
                                    text = "No checks yet",
                                    style = MaterialTheme.typography.titleLarge,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "Check any business name, M-Pesa Till, link, or WhatsApp job for 3 KES before sending your money.",
                                    style = MaterialTheme.typography.bodyMedium
                                )
                                Spacer(modifier = Modifier.height(14.dp))
                                Button(
                                    onClick = onStartNewCheckClick,
                                    colors = ButtonDefaults.buttonColors(containerColor = KenyaGreen)
                                ) {
                                    Text("Do Your First Check — 3 KES")
                                }
                            }
                        }
                    }
                }
            } else {
                items(historyList, key = { it.id }) { item ->
                    AdaptiveCenteredColumn {
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { onHistoryItemClick(item) }
                                .testTag("history_item_${item.id}"),
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = item.checkType.title,
                                        style = MaterialTheme.typography.labelLarge,
                                        color = KenyaGreen
                                    )
                                    VerdictBadge(verdict = item.verdict)
                                }
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = item.inputSummary,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "Score: ${item.score}/100 • Saved ~${kesFormat.format(item.estimatedSavedKes)} KES • ${dateFormat.format(Date(item.timestamp))}",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
