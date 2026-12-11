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
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.Savings
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material.icons.filled.Work
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.content.AppStaticContent
import com.example.data.content.WeeklyTopScam
import com.example.ui.components.AdaptiveCenteredColumn
import com.example.ui.theme.CrispWhite
import com.example.ui.theme.JetBlack
import com.example.ui.theme.KenyaGreen
import com.example.ui.theme.KenyaGreenDark
import com.example.ui.theme.KenyaGreenSoft
import com.example.ui.theme.VerdictScam
import com.example.ui.theme.VerdictScamBg
import java.text.NumberFormat
import java.util.Locale

@Composable
fun HomeScreen(
    totalSavedKes: Int,
    scamsAvoidedCount: Int,
    totalChecksCount: Int,
    onSearchSubmit: (String) -> Unit,
    onCheckNowClick: () -> Unit,
    onScamAlertsClick: () -> Unit,
    onReportScamClick: () -> Unit,
    onLegitJobsClick: () -> Unit,
    onLearnSkillsClick: () -> Unit,
    onScamSchoolClick: () -> Unit,
    onCommunityClick: () -> Unit,
    onHistoryClick: () -> Unit,
    onQuickCheckWeeklyScam: (String) -> Unit,
    onOpenSettings: () -> Unit
) {
    var searchQuery by rememberSaveable { mutableStateOf("") }
    val kesFormatter = NumberFormat.getNumberInstance(Locale.US)

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(bottom = 24.dp)
    ) {
        item {
            // Bold Truecaller-style Green & Black Header + Search Bar
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(JetBlack, KenyaGreenDark)
                        )
                    )
                    .padding(horizontal = 16.dp, vertical = 18.dp)
            ) {
                AdaptiveCenteredColumn {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(48.dp)
                                .clip(CircleShape)
                                .background(KenyaGreen),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Shield,
                                contentDescription = "Kenya Scam Shield",
                                tint = CrispWhite,
                                modifier = Modifier.size(28.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Is This Business Legit?",
                                style = MaterialTheme.typography.headlineMedium,
                                color = CrispWhite
                            )
                            Text(
                                text = "Linda pesa yako Kenya • Live AI Check (3 KES)",
                                style = MaterialTheme.typography.labelMedium,
                                color = Color(0xFFA7F3D0)
                            )
                        }
                        IconButton(
                            onClick = onOpenSettings,
                            modifier = Modifier
                                .size(48.dp)
                                .testTag("home_settings_button")
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Settings,
                                contentDescription = "Server Settings",
                                tint = CrispWhite
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // Big Search Bar
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = { searchQuery = it },
                        placeholder = {
                            Text(
                                text = "Enter name, number, link, Till, message...",
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Filled.Search,
                                contentDescription = "Search",
                                tint = KenyaGreen
                            )
                        },
                        trailingIcon = {
                            Button(
                                onClick = {
                                    if (searchQuery.isNotBlank()) {
                                        onSearchSubmit(searchQuery.trim())
                                    } else {
                                        onCheckNowClick()
                                    }
                                },
                                shape = RoundedCornerShape(12.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = KenyaGreen,
                                    contentColor = CrispWhite
                                ),
                                contentPadding = PaddingValues(horizontal = 14.dp, vertical = 10.dp),
                                modifier = Modifier
                                    .padding(end = 6.dp)
                                    .testTag("home_search_go_button")
                            ) {
                                Text("CHECK", style = MaterialTheme.typography.labelLarge)
                            }
                        },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                        keyboardActions = KeyboardActions(
                            onSearch = {
                                if (searchQuery.isNotBlank()) {
                                    onSearchSubmit(searchQuery.trim())
                                } else {
                                    onCheckNowClick()
                                }
                            }
                        ),
                        shape = RoundedCornerShape(18.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = CrispWhite,
                            unfocusedContainerColor = CrispWhite,
                            focusedTextColor = JetBlack,
                            unfocusedTextColor = JetBlack,
                            focusedBorderColor = KenyaGreen,
                            unfocusedBorderColor = CrispWhite
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("home_search_input")
                    )
                }
            }
        }

        item {
            AdaptiveCenteredColumn(
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 16.dp)
            ) {
                // 4 BIG BUTTONS
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    BigHomeActionCard(
                        title = "CHECK NOW",
                        subtitle = "Live AI • 3 KES",
                        icon = Icons.Filled.VerifiedUser,
                        containerColor = KenyaGreen,
                        contentColor = CrispWhite,
                        onClick = onCheckNowClick,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("btn_check_now")
                    )
                    BigHomeActionCard(
                        title = "SCAM ALERT\nTODAY",
                        subtitle = "5 Hot Scams • FREE",
                        icon = Icons.Filled.NotificationsActive,
                        containerColor = VerdictScam,
                        contentColor = CrispWhite,
                        onClick = onScamAlertsClick,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("btn_scam_alert_today")
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    BigHomeActionCard(
                        title = "REPORT SCAM",
                        subtitle = "Okoa Wakenya • FREE",
                        icon = Icons.Filled.Flag,
                        containerColor = JetBlack,
                        contentColor = CrispWhite,
                        onClick = onReportScamClick,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("btn_report_scam")
                    )
                    BigHomeActionCard(
                        title = "LEGIT JOBS",
                        subtitle = "Zero Fees • FREE",
                        icon = Icons.Filled.Work,
                        containerColor = MaterialTheme.colorScheme.surface,
                        contentColor = MaterialTheme.colorScheme.onSurface,
                        border = BorderStroke(2.dp, KenyaGreen),
                        iconTint = KenyaGreen,
                        onClick = onLegitJobsClick,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("btn_legit_jobs")
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))

                // BIG BUTTON: LEARN PROFITABLE SKILLS - 50 KES PER COURSE
                Button(
                    onClick = onLearnSkillsClick,
                    shape = RoundedCornerShape(18.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = JetBlack,
                        contentColor = CrispWhite
                    ),
                    border = BorderStroke(2.dp, KenyaGreen),
                    contentPadding = PaddingValues(horizontal = 18.dp, vertical = 16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("btn_learn_skills")
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .clip(CircleShape)
                                .background(KenyaGreen),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Filled.School,
                                contentDescription = null,
                                tint = CrispWhite
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "LEARN PROFITABLE SKILLS",
                                style = MaterialTheme.typography.titleMedium,
                                color = CrispWhite,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "15 Practical Courses • 50 KES PER COURSE",
                                style = MaterialTheme.typography.labelMedium,
                                color = Color(0xFFA7F3D0)
                            )
                        }
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = "Open Courses",
                            tint = Color(0xFFA7F3D0)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Quick Free Tools Row: Scam School, Community, My History
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    QuickFreeChip(
                        label = "Scam School",
                        icon = Icons.Filled.School,
                        onClick = onScamSchoolClick,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("chip_scam_school")
                    )
                    QuickFreeChip(
                        label = "Community",
                        icon = Icons.Filled.Groups,
                        onClick = onCommunityClick,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("chip_community")
                    )
                    QuickFreeChip(
                        label = "My History",
                        icon = Icons.Filled.History,
                        onClick = onHistoryClick,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("chip_history")
                    )
                }

                Spacer(modifier = Modifier.height(22.dp))

                Text(
                    text = "Top 5 Scams This Week",
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = "Gusa moja kuangalia au kujifunza jinsi wanavyoiba Kenya",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(10.dp))
            }
        }

        items(AppStaticContent.top5ScamsThisWeek, key = { it.rank }) { scam ->
            AdaptiveCenteredColumn(modifier = Modifier.padding(horizontal = 16.dp, vertical = 5.dp)) {
                TopScamRowCard(
                    scam = scam,
                    onClick = { onQuickCheckWeeklyScam(scam.quickCheckQuery) }
                )
            }
        }

        // Bottom: "How much money have you saved?" counter
        item {
            AdaptiveCenteredColumn(modifier = Modifier.padding(horizontal = 16.dp, vertical = 16.dp)) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable(onClick = onHistoryClick)
                        .testTag("saved_money_counter_card"),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = KenyaGreenSoft,
                        contentColor = JetBlack
                    ),
                    border = BorderStroke(2.dp, KenyaGreen)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(18.dp),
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
                                contentDescription = "Money Saved",
                                tint = CrispWhite,
                                modifier = Modifier.size(30.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(14.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "How much money have you saved?",
                                style = MaterialTheme.typography.labelLarge,
                                color = KenyaGreenDark
                            )
                            Text(
                                text = if (totalSavedKes > 0) {
                                    "You saved ~${kesFormatter.format(totalSavedKes)} KES"
                                } else {
                                    "0 KES yet — Check before paying!"
                                },
                                style = MaterialTheme.typography.headlineMedium,
                                color = JetBlack,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "$totalChecksCount checks done • $scamsAvoidedCount risks caught",
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color(0xFF284338)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun BigHomeActionCard(
    title: String,
    subtitle: String,
    icon: ImageVector,
    containerColor: Color,
    contentColor: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    border: BorderStroke? = null,
    iconTint: Color = contentColor
) {
    Card(
        modifier = modifier
            .height(126.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = containerColor,
            contentColor = contentColor
        ),
        border = border,
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Icon(
                imageVector = icon,
                contentDescription = title,
                tint = iconTint,
                modifier = Modifier.size(30.dp)
            )
            Column {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    maxLines = 2
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.labelMedium,
                    color = contentColor.copy(alpha = 0.85f),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Composable
private fun QuickFreeChip(
    label: String,
    icon: ImageVector,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        onClick = onClick,
        modifier = modifier.height(48.dp),
        shape = RoundedCornerShape(14.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = KenyaGreen,
                modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun TopScamRowCard(
    scam: WeeklyTopScam,
    onClick: () -> Unit
) {
    OutlinedCard(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .testTag("weekly_scam_${scam.rank}"),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.outlinedCardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(38.dp)
                    .clip(CircleShape)
                    .background(VerdictScamBg),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "#${scam.rank}",
                    style = MaterialTheme.typography.titleMedium,
                    color = VerdictScam,
                    fontWeight = FontWeight.Bold
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = scam.title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = "${scam.warningTag} • ${scam.reportedCountLabel}",
                    style = MaterialTheme.typography.labelMedium,
                    color = VerdictScam
                )
            }
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                contentDescription = "Check this scam",
                tint = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
