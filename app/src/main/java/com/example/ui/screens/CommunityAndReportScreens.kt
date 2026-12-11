package com.example.ui.screens

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Dangerous
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.HowToVote
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.ThumbUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.data.local.CommunityReportEntity
import com.example.ui.ReportSubmitState
import com.example.ui.components.AdaptiveCenteredColumn
import com.example.ui.components.TopScreenHeader
import com.example.ui.components.WhatsAppShareButton
import com.example.ui.theme.CrispWhite
import com.example.ui.theme.JetBlack
import com.example.ui.theme.KenyaGreen
import com.example.ui.theme.KenyaGreenDark
import com.example.ui.theme.KenyaGreenSoft
import com.example.ui.theme.VerdictCaution
import com.example.ui.theme.VerdictCautionBg
import com.example.ui.theme.VerdictScam
import com.example.ui.theme.VerdictScamBg
import com.example.util.ShareUtils

@Composable
fun ReportScamScreen(
    prefillDescription: String,
    submitState: ReportSubmitState,
    onBack: () -> Unit,
    onSubmitReport: (
        businessName: String,
        phone: String,
        tillOrPaybill: String,
        link: String,
        description: String,
        screenshotUri: Uri?
    ) -> Unit,
    onResetState: () -> Unit,
    onGoToCommunity: () -> Unit
) {
    var businessName by rememberSaveable { mutableStateOf("") }
    var phone by rememberSaveable { mutableStateOf("") }
    var tillOrPaybill by rememberSaveable { mutableStateOf("") }
    var link by rememberSaveable { mutableStateOf("") }
    var description by rememberSaveable(prefillDescription) { mutableStateOf(prefillDescription) }
    var screenshotUriString by rememberSaveable { mutableStateOf<String?>(null) }
    val screenshotUri = screenshotUriString?.let { Uri.parse(it) }

    val picker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        if (uri != null) {
            screenshotUriString = uri.toString()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        TopScreenHeader(
            title = "Report Scam — FREE",
            subtitle = "Ripoti tapeli, AI itachambua na kulinda Wakenya wengine",
            onBack = onBack
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            AdaptiveCenteredColumn {
                if (submitState is ReportSubmitState.Success) {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("report_success_card"),
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = KenyaGreenSoft),
                        border = BorderStroke(2.dp, KenyaGreen)
                    ) {
                        Column(
                            modifier = Modifier.padding(20.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Icon(
                                imageVector = Icons.Filled.CheckCircle,
                                contentDescription = "Submitted",
                                tint = KenyaGreen,
                                modifier = Modifier.size(54.dp)
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                            Text(
                                text = "Thank you! You helped 100 people avoid being scammed",
                                style = MaterialTheme.typography.headlineMedium,
                                color = JetBlack,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "AI Analysis: ${submitState.aiSummary}",
                                style = MaterialTheme.typography.bodyLarge,
                                color = KenyaGreenDark
                            )
                            Spacer(modifier = Modifier.height(16.dp))
                            Button(
                                onClick = {
                                    onResetState()
                                    onGoToCommunity()
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = KenyaGreen),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(52.dp)
                                    .testTag("view_community_after_report")
                            ) {
                                Text("View on Community Scam List", style = MaterialTheme.typography.titleMedium)
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                            OutlinedButton(
                                onClick = {
                                    businessName = ""
                                    phone = ""
                                    tillOrPaybill = ""
                                    link = ""
                                    description = ""
                                    screenshotUriString = null
                                    onResetState()
                                },
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text("Report Another Scam")
                            }
                        }
                    }
                } else {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            OutlinedTextField(
                                value = businessName,
                                onValueChange = { businessName = it },
                                label = { Text("Business / Person Name") },
                                placeholder = { Text("e.g. Fast Cash Loans KE") },
                                singleLine = true,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("report_business_input")
                            )
                            OutlinedTextField(
                                value = phone,
                                onValueChange = { phone = it },
                                label = { Text("Phone Number") },
                                placeholder = { Text("e.g. 0712 345 678") },
                                singleLine = true,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("report_phone_input")
                            )
                            OutlinedTextField(
                                value = tillOrPaybill,
                                onValueChange = { tillOrPaybill = it },
                                label = { Text("Till or Paybill Number") },
                                placeholder = { Text("e.g. Till 8492014") },
                                singleLine = true,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("report_till_input")
                            )
                            OutlinedTextField(
                                value = link,
                                onValueChange = { link = it },
                                label = { Text("Suspicious Link (URL)") },
                                placeholder = { Text("e.g. https://fake-promo.xyz") },
                                singleLine = true,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("report_link_input")
                            )

                            OutlinedButton(
                                onClick = {
                                    picker.launch(
                                        PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                                    )
                                },
                                shape = RoundedCornerShape(12.dp),
                                border = BorderStroke(1.dp, KenyaGreen),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(50.dp)
                                    .testTag("report_screenshot_button")
                            ) {
                                Icon(Icons.Filled.Image, contentDescription = null, tint = KenyaGreen)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = if (screenshotUri == null) "Attach Screenshot (Optional)" else "Change Screenshot",
                                    color = KenyaGreen
                                )
                            }

                            if (screenshotUri != null) {
                                AsyncImage(
                                    model = screenshotUri,
                                    contentDescription = "Scam report screenshot",
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(150.dp)
                                        .clip(RoundedCornerShape(12.dp))
                                )
                            }

                            OutlinedTextField(
                                value = description,
                                onValueChange = { description = it },
                                label = { Text("Description (Nini kilitokea?)") },
                                placeholder = { Text("Explain what they asked for, how much, or paste the message...") },
                                minLines = 4,
                                maxLines = 7,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("report_description_input")
                            )

                            if (submitState is ReportSubmitState.Error) {
                                Text(
                                    text = submitState.message,
                                    color = VerdictScam,
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }

                            Button(
                                onClick = {
                                    onSubmitReport(
                                        businessName,
                                        phone,
                                        tillOrPaybill,
                                        link,
                                        description,
                                        screenshotUri
                                    )
                                },
                                enabled = submitState !is ReportSubmitState.Submitting,
                                shape = RoundedCornerShape(16.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = VerdictScam,
                                    contentColor = CrispWhite
                                ),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(56.dp)
                                    .testTag("submit_report_button")
                            ) {
                                if (submitState is ReportSubmitState.Submitting) {
                                    CircularProgressIndicator(
                                        color = CrispWhite,
                                        modifier = Modifier.size(22.dp),
                                        strokeWidth = 2.5.dp
                                    )
                                    Spacer(modifier = Modifier.width(10.dp))
                                    Text("AI Analyzing & Saving...", style = MaterialTheme.typography.titleMedium)
                                } else {
                                    Icon(Icons.Filled.Flag, contentDescription = null)
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text("Submit Report — FREE", style = MaterialTheme.typography.titleMedium)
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
fun CommunityScreen(
    reports: List<CommunityReportEntity>,
    isRefreshing: Boolean,
    onRefresh: () -> Unit,
    onVoteScam: (String) -> Unit,
    onReportNewClick: () -> Unit
) {
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        TopScreenHeader(
            title = "Community Scam Watch",
            subtitle = "10+ votes marks a report as confirmed SCAM • FREE"
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                AdaptiveCenteredColumn {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Button(
                            onClick = onReportNewClick,
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = VerdictScam,
                                contentColor = CrispWhite
                            ),
                            modifier = Modifier
                                .weight(1f)
                                .height(50.dp)
                                .testTag("community_report_new_button")
                        ) {
                            Icon(Icons.Filled.Add, contentDescription = null)
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Report a Scam", style = MaterialTheme.typography.labelLarge)
                        }

                        IconButton(
                            onClick = onRefresh,
                            modifier = Modifier
                                .size(50.dp)
                                .testTag("community_refresh_button")
                        ) {
                            if (isRefreshing) {
                                CircularProgressIndicator(
                                    modifier = Modifier.size(22.dp),
                                    color = KenyaGreen,
                                    strokeWidth = 2.dp
                                )
                            } else {
                                Icon(
                                    imageVector = Icons.Filled.Refresh,
                                    contentDescription = "Refresh Community Reports",
                                    tint = KenyaGreen
                                )
                            }
                        }
                    }
                }
            }

            items(reports, key = { it.id }) { report ->
                AdaptiveCenteredColumn {
                    val isConfirmedScam = report.votes >= 10
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("community_report_${report.id}"),
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(
                            width = if (isConfirmedScam) 2.dp else 1.dp,
                            color = if (isConfirmedScam) VerdictScam else MaterialTheme.colorScheme.outline
                        )
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = report.businessOrIdentifier,
                                    style = MaterialTheme.typography.titleLarge,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.weight(1f)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Surface(
                                    color = if (isConfirmedScam) VerdictScam else VerdictCautionBg,
                                    contentColor = if (isConfirmedScam) CrispWhite else VerdictCaution,
                                    shape = RoundedCornerShape(100.dp)
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        if (isConfirmedScam) {
                                            Icon(
                                                imageVector = Icons.Filled.Dangerous,
                                                contentDescription = "Confirmed SCAM",
                                                modifier = Modifier.size(16.dp)
                                            )
                                            Spacer(modifier = Modifier.width(4.dp))
                                        }
                                        Text(
                                            text = if (isConfirmedScam) "SCAM (10+ Votes)" else "${report.votes}/10 Votes",
                                            style = MaterialTheme.typography.labelMedium,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                            }

                            if (report.phone.isNotBlank() || report.tillOrPaybill.isNotBlank() || report.link.isNotBlank()) {
                                Spacer(modifier = Modifier.height(6.dp))
                                val details = listOfNotNull(
                                    report.phone.takeIf { it.isNotBlank() }?.let { "Phone: $it" },
                                    report.tillOrPaybill.takeIf { it.isNotBlank() }?.let { "Till/Paybill: $it" },
                                    report.link.takeIf { it.isNotBlank() }?.let { "Link: $it" }
                                ).joinToString(" • ")
                                Text(
                                    text = details,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = VerdictScam
                                )
                            }

                            if (report.description.isNotBlank()) {
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = report.description,
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            }

                            if (report.aiAssessment.isNotBlank()) {
                                Spacer(modifier = Modifier.height(8.dp))
                                Surface(
                                    color = VerdictScamBg,
                                    shape = RoundedCornerShape(10.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text(
                                        text = "AI Check: ${report.aiAssessment}",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = JetBlack,
                                        modifier = Modifier.padding(10.dp)
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(10.dp))

                            Text(
                                text = "${report.votes} people voted SCAM",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = if (isConfirmedScam) VerdictScam else MaterialTheme.colorScheme.onSurface
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Button(
                                    onClick = { onVoteScam(report.id) },
                                    enabled = !report.hasVoted,
                                    shape = RoundedCornerShape(12.dp),
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = if (report.hasVoted) MaterialTheme.colorScheme.surfaceVariant else JetBlack,
                                        contentColor = if (report.hasVoted) MaterialTheme.colorScheme.onSurfaceVariant else CrispWhite
                                    ),
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(48.dp)
                                        .testTag("vote_scam_${report.id}")
                                ) {
                                    Icon(
                                        imageVector = if (report.hasVoted) Icons.Filled.ThumbUp else Icons.Filled.HowToVote,
                                        contentDescription = null,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = if (report.hasVoted) "Voted SCAM" else "This is really a scam - Vote",
                                        style = MaterialTheme.typography.labelMedium,
                                        fontWeight = FontWeight.Bold
                                    )
                                }

                                WhatsAppShareButton(
                                    label = "Share",
                                    onClick = {
                                        ShareUtils.shareOnWhatsApp(
                                            context,
                                            "⚠️ *Community Scam Alert — Is This Business Legit?*\n${report.businessOrIdentifier}\nVotes: ${report.votes} people voted SCAM.\n${report.aiAssessment}"
                                        )
                                    },
                                    testTag = "share_community_${report.id}"
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
