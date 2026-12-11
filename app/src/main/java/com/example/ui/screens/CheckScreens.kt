package com.example.ui.screens

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Dangerous
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.PhoneAndroid
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.data.model.CheckResult
import com.example.data.model.CheckType
import com.example.data.model.ScamVerdict
import com.example.ui.CheckFlowState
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
import com.example.ui.theme.VerdictLegit
import com.example.ui.theme.VerdictLegitBg
import com.example.ui.theme.VerdictScam
import com.example.ui.theme.VerdictScamBg
import com.example.util.ShareUtils
import java.text.NumberFormat
import java.util.Locale

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun CheckScreen(
    selectedType: CheckType,
    inputText: String,
    screenshotUri: Uri?,
    savedPhone: String,
    flowState: CheckFlowState,
    onSelectType: (CheckType) -> Unit,
    onInputChange: (String) -> Unit,
    onScreenshotPicked: (Uri?) -> Unit,
    onPay3KesClick: (String) -> Unit,
    onResetFlow: () -> Unit,
    onOpenSettings: () -> Unit,
    onResultReady: (CheckResult) -> Unit
) {
    var phoneInput by rememberSaveable(savedPhone) { mutableStateOf(savedPhone) }

    LaunchedEffect(flowState) {
        if (flowState is CheckFlowState.Completed) {
            onResultReady(flowState.result)
        }
    }

    val photoPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        if (uri != null) {
            onScreenshotPicked(uri)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        TopScreenHeader(
            title = "Live AI Check — 3 KES",
            subtitle = "Chagua aina ya ukaguzi • IntaSend M-Pesa STK Push",
            onOpenSettings = onOpenSettings
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            AdaptiveCenteredColumn {
                Text(
                    text = "1. Select Check Type (All 3 KES)",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(8.dp))

                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    CheckType.entries.forEachIndexed { idx, type ->
                        val isSelected = type == selectedType
                        FilterChip(
                            selected = isSelected,
                            onClick = { onSelectType(type) },
                            label = {
                                Text(
                                    text = "${idx + 1}. ${type.title} - 3 KES",
                                    style = MaterialTheme.typography.labelMedium
                                )
                            },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = KenyaGreen,
                                selectedLabelColor = CrispWhite
                            ),
                            modifier = Modifier.testTag("check_type_${type.name.lowercase()}")
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Selected Check Input Card
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = selectedType.title,
                            style = MaterialTheme.typography.titleLarge,
                            color = KenyaGreen
                        )
                        Text(
                            text = selectedType.swahiliSubtitle,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        if (selectedType.isScreenshot) {
                            OutlinedButton(
                                onClick = {
                                    photoPickerLauncher.launch(
                                        PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                                    )
                                },
                                shape = RoundedCornerShape(14.dp),
                                border = BorderStroke(1.5.dp, KenyaGreen),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(54.dp)
                                    .testTag("pick_screenshot_button")
                            ) {
                                Icon(Icons.Filled.Image, contentDescription = null, tint = KenyaGreen)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = if (screenshotUri == null) {
                                        "Upload Screenshot (WhatsApp / SMS / Poster)"
                                    } else {
                                        "Change Screenshot"
                                    },
                                    style = MaterialTheme.typography.labelLarge,
                                    color = KenyaGreen
                                )
                            }

                            if (screenshotUri != null) {
                                Spacer(modifier = Modifier.height(10.dp))
                                AsyncImage(
                                    model = screenshotUri,
                                    contentDescription = "Selected screenshot preview",
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(170.dp)
                                        .clip(RoundedCornerShape(12.dp))
                                )
                            }
                            Spacer(modifier = Modifier.height(12.dp))
                        }

                        OutlinedTextField(
                            value = inputText,
                            onValueChange = onInputChange,
                            label = { Text(selectedType.inputLabel) },
                            placeholder = { Text(selectedType.inputPlaceholder) },
                            minLines = if (selectedType.isMultiline) 4 else 1,
                            maxLines = if (selectedType.isMultiline) 8 else 2,
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("check_details_input")
                        )

                        Spacer(modifier = Modifier.height(14.dp))

                        Text(
                            text = "2. Enter M-Pesa Phone Number (3 KES STK Push)",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(6.dp))

                        OutlinedTextField(
                            value = phoneInput,
                            onValueChange = { phoneInput = it },
                            label = { Text("Phone Number (07XX... or 01XX...)") },
                            placeholder = { Text("0712345678") },
                            leadingIcon = {
                                Icon(Icons.Filled.PhoneAndroid, contentDescription = null, tint = KenyaGreen)
                            },
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("check_phone_input")
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        when (flowState) {
                            is CheckFlowState.WaitingForMpesaPin -> {
                                Card(
                                    modifier = Modifier.fillMaxWidth(),
                                    colors = CardDefaults.cardColors(containerColor = KenyaGreenSoft),
                                    border = BorderStroke(1.5.dp, KenyaGreen),
                                    shape = RoundedCornerShape(16.dp)
                                ) {
                                    Column(
                                        modifier = Modifier.padding(18.dp),
                                        horizontalAlignment = Alignment.CenterHorizontally
                                    ) {
                                        CircularProgressIndicator(color = KenyaGreen)
                                        Spacer(modifier = Modifier.height(12.dp))
                                        Text(
                                            text = "We are sending a prompt to your phone, enter your PIN",
                                            style = MaterialTheme.typography.titleMedium,
                                            color = JetBlack,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Spacer(modifier = Modifier.height(4.dp))
                                        Text(
                                            text = "Weka PIN yako ya M-Pesa (3 KES). Matokeo yatatokea moja kwa moja baada ya malipo.",
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = KenyaGreenDark
                                        )
                                        if (flowState.invoiceId.isNotBlank()) {
                                            Spacer(modifier = Modifier.height(6.dp))
                                            Text(
                                                text = "IntaSend Ref: ${flowState.invoiceId}",
                                                style = MaterialTheme.typography.labelMedium,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        }
                                    }
                                }
                            }

                            is CheckFlowState.AnalyzingWithAi -> {
                                Card(
                                    modifier = Modifier.fillMaxWidth(),
                                    colors = CardDefaults.cardColors(containerColor = JetBlack),
                                    shape = RoundedCornerShape(16.dp)
                                ) {
                                    Column(
                                        modifier = Modifier.padding(18.dp),
                                        horizontalAlignment = Alignment.CenterHorizontally
                                    ) {
                                        CircularProgressIndicator(color = KenyaGreen)
                                        Spacer(modifier = Modifier.height(12.dp))
                                        Text(
                                            text = "Payment Confirmed! AI Checking Live...",
                                            style = MaterialTheme.typography.titleMedium,
                                            color = CrispWhite
                                        )
                                        Spacer(modifier = Modifier.height(4.dp))
                                        Text(
                                            text = "AI inakagua mbinu 10 za utapeli na kulinganisha na taarifa rasmi za Kenya...",
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = Color(0xFFA7F3D0)
                                        )
                                    }
                                }
                            }

                            is CheckFlowState.Error -> {
                                Card(
                                    modifier = Modifier.fillMaxWidth(),
                                    colors = CardDefaults.cardColors(containerColor = VerdictScamBg),
                                    border = BorderStroke(1.5.dp, VerdictScam),
                                    shape = RoundedCornerShape(14.dp)
                                ) {
                                    Column(modifier = Modifier.padding(14.dp)) {
                                        Text(
                                            text = flowState.message,
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = VerdictScam,
                                            fontWeight = FontWeight.SemiBold
                                        )
                                        Spacer(modifier = Modifier.height(8.dp))
                                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                            OutlinedButton(onClick = onOpenSettings) {
                                                Text("Server Settings")
                                            }
                                            Button(
                                                onClick = onResetFlow,
                                                colors = ButtonDefaults.buttonColors(containerColor = VerdictScam)
                                            ) {
                                                Text("Try Again")
                                            }
                                        }
                                    }
                                }
                                Spacer(modifier = Modifier.height(12.dp))
                                Pay3KesButton(onClick = { onPay3KesClick(phoneInput) })
                            }

                            else -> {
                                Pay3KesButton(onClick = { onPay3KesClick(phoneInput) })
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Transparent info strip explaining the 10 live AI checks
                Surface(
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Filled.AutoAwesome,
                            contentDescription = null,
                            tint = KenyaGreen
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = "No static lists! Gemini AI inspects domains, personal Tills, job fees, M-Pesa traps, unrealistic prices & Swahili/English scam patterns live.",
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun Pay3KesButton(onClick: () -> Unit) {
    Button(
        onClick = onClick,
        shape = RoundedCornerShape(16.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = KenyaGreen,
            contentColor = CrispWhite
        ),
        contentPadding = PaddingValues(vertical = 16.dp),
        modifier = Modifier
            .fillMaxWidth()
            .height(58.dp)
            .testTag("pay_3_kes_button")
    ) {
        Icon(Icons.Filled.Shield, contentDescription = null)
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = "PAY 3 KES — CHECK NOW",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun CheckResultScreen(
    result: CheckResult,
    onBack: () -> Unit,
    onCheckAnother: () -> Unit,
    onReportThis: () -> Unit
) {
    val context = LocalContext.current
    val kesFormat = NumberFormat.getNumberInstance(Locale.US)

    val (bannerBg, bannerFg, bannerIcon, headlineText) = when (result.verdict) {
        ScamVerdict.LEGIT -> listOf(VerdictLegitBg, VerdictLegit, Icons.Filled.CheckCircle, "LEGIT")
        ScamVerdict.SCAM -> listOf(VerdictScamBg, VerdictScam, Icons.Filled.Dangerous, "SCAM")
        ScamVerdict.CAUTION -> listOf(VerdictCautionBg, VerdictCaution, Icons.Filled.Warning, "CAUTION")
    }
    val bgColor = bannerBg as Color
    val fgColor = bannerFg as Color
    val iconVec = bannerIcon as androidx.compose.ui.graphics.vector.ImageVector
    val verdictTitle = headlineText as String

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        TopScreenHeader(
            title = "AI Check Result",
            subtitle = result.checkType.title,
            onBack = onBack
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            AdaptiveCenteredColumn {
                // 1. BIG ANSWER: LEGIT / SCAM / CAUTION + 2. SCORE 0-100
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("result_verdict_card"),
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = bgColor),
                    border = BorderStroke(2.5.dp, fgColor)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            imageVector = iconVec,
                            contentDescription = verdictTitle,
                            tint = fgColor,
                            modifier = Modifier.size(54.dp)
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = verdictTitle,
                            style = MaterialTheme.typography.displayLarge,
                            color = fgColor,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Trust Score: ${result.score} / 100",
                            style = MaterialTheme.typography.titleLarge,
                            color = JetBlack,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        LinearProgressIndicator(
                            progress = { result.score / 100f },
                            color = fgColor,
                            trackColor = CrispWhite,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(10.dp)
                                .clip(RoundedCornerShape(10.dp))
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = "Checked: ${result.inputSummary}",
                            style = MaterialTheme.typography.bodyMedium,
                            color = JetBlack
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // 7. "You saved your money!" banner
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = KenyaGreenSoft),
                    border = BorderStroke(1.5.dp, KenyaGreen)
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Filled.Shield, contentDescription = null, tint = KenyaGreen)
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Text(
                                text = "You saved your money!",
                                style = MaterialTheme.typography.titleMedium,
                                color = KenyaGreenDark,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "Estimated protected value: ~${kesFormat.format(result.estimatedSavedKes)} KES",
                                style = MaterialTheme.typography.bodyMedium,
                                color = JetBlack
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // 3. 3 Reasons in simple Swahili
                ResultSectionCard(title = "Sababu 3 (Simple Swahili)") {
                    result.reasons.forEachIndexed { idx, reason ->
                        Row(
                            modifier = Modifier.padding(vertical = 4.dp),
                            verticalAlignment = Alignment.Top
                        ) {
                            Text(
                                text = "${idx + 1}. ",
                                style = MaterialTheme.typography.titleMedium,
                                color = fgColor,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = reason,
                                style = MaterialTheme.typography.bodyLarge
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // 4. Evidence
                ResultSectionCard(title = "Evidence Found by AI") {
                    Text(
                        text = result.evidence,
                        style = MaterialTheme.typography.bodyLarge
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                // 5 & 6. Advice + Specific Verdict Action
                ResultSectionCard(title = "Advice & Action") {
                    Text(
                        text = result.advice,
                        style = MaterialTheme.typography.titleMedium,
                        color = fgColor,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = result.verdictActionInstruction,
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.SemiBold
                    )
                }

                Spacer(modifier = Modifier.height(18.dp))

                // 8. Action Buttons: Check Another 3 KES, Share on WhatsApp, Report
                Button(
                    onClick = onCheckAnother,
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = KenyaGreen,
                        contentColor = CrispWhite
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp)
                        .testTag("check_another_button")
                ) {
                    Icon(Icons.Filled.Refresh, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Check Another - 3 KES", style = MaterialTheme.typography.titleMedium)
                }

                Spacer(modifier = Modifier.height(10.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    WhatsAppShareButton(
                        label = "Share on WhatsApp",
                        onClick = {
                            val shareMsg = buildString {
                                append("🛡️ *Is This Business Legit? — Kenya Scam Check*\n")
                                append("Checked: ${result.inputSummary}\n")
                                append("Verdict: *${result.verdict.name}* (Score ${result.score}/100)\n")
                                result.reasons.forEach { append("• $it\n") }
                                append("Advice: ${result.advice}\n")
                                append("Check before you pay!")
                            }
                            ShareUtils.shareOnWhatsApp(context, shareMsg)
                        },
                        modifier = Modifier.weight(1f),
                        testTag = "result_share_whatsapp"
                    )

                    Button(
                        onClick = onReportThis,
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = VerdictScam,
                            contentColor = CrispWhite
                        ),
                        modifier = Modifier
                            .weight(1f)
                            .height(50.dp)
                            .testTag("result_report_button")
                    ) {
                        Icon(Icons.Filled.Flag, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Report", style = MaterialTheme.typography.labelLarge)
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }
}

@Composable
private fun ResultSectionCard(
    title: String,
    content: @Composable () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = KenyaGreen,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(6.dp))
            content()
        }
    }
}
