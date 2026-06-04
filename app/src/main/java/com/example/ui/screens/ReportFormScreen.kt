package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.security.CryptoManager
import com.example.ui.ReportViewModel
import com.example.ui.theme.CardBorderGray
import com.example.ui.theme.CyberGreen
import com.example.ui.theme.EncryptSafeGreen
import com.example.ui.theme.PureMutedGray
import com.example.ui.theme.ShieldRed
import com.example.ui.theme.TitaniumGray
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReportFormScreen(viewModel: ReportViewModel) {
    val scrollState = rememberScrollState()
    val focusManager = LocalFocusManager.current
    val coroutineScope = rememberCoroutineScope()

    // Form inputs state
    var selectedCategory by remember { mutableStateOf("National Security") }
    var selectedDistrict by remember { mutableStateOf("Colombo") }
    var selectedSeverity by remember { mutableStateOf("HIGH") }
    var reportDescription by remember { mutableStateOf("") }
    
    // Status states
    var categoryDropdownExp by remember { mutableStateOf(false) }
    var districtDropdownExp by remember { mutableStateOf(false) }
    var displaySuccessAlert by remember { mutableStateOf(false) }

    val categories = listOf("National Security", "Corruption", "Public Disturbance", "Other Threats")
    val districts = listOf("Colombo", "Jaffna", "Trincomalee", "Galle", "Kandy")
    val severities = listOf("CRITICAL", "HIGH", "MEDIUM", "LOW")

    // Dynamically calculate cipher representation
    val liveCipher = remember(reportDescription) {
        if (reportDescription.isEmpty()) {
            "Symmetric Cipher Input stream awaiting data..."
        } else {
            CryptoManager.encrypt(reportDescription)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(scrollState)
            .testTag("report_form_container"),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // E2EE Info banner
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(24.dp))
                .background(com.example.ui.theme.GeoPrimaryContainer)
                .border(1.dp, Color(0xFFAAC7EB), RoundedCornerShape(24.dp))
                .padding(20.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "PROTECTION STATUS",
                        color = Color(0xFF001D36).copy(alpha = 0.7f),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.sp
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = "Anonymity Active",
                        color = Color(0xFF001D36),
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Your IP and Device ID are currently masked. Reports are routed through three encrypted nodes.",
                        color = Color(0xFF001D36).copy(alpha = 0.8f),
                        fontSize = 13.sp,
                        lineHeight = 18.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
                Icon(
                    imageVector = Icons.Default.Lock,
                    contentDescription = "Zero-Identifier Fingerprint Mode Active",
                    tint = com.example.ui.theme.GeoPrimaryBlue,
                    modifier = Modifier.size(32.dp)
                )
            }
        }

        // Success Popup
        AnimatedVisibility(visible = displaySuccessAlert) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(8.dp))
                    .background(CyberGreen.copy(alpha = 0.15f))
                    .border(1.dp, CyberGreen, RoundedCornerShape(8.dp))
                    .padding(12.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.CheckCircle,
                        contentDescription = "Success check",
                        tint = CyberGreen,
                        modifier = Modifier.size(22.dp)
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Text(
                            text = "SECURE REPORT SUBMITTED SUCCESSFULLY",
                            color = CyberGreen,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Logged locally and queued to AES Sandbox queue. Auto-sync will run in background.",
                            color = Color.White,
                            fontSize = 10.sp
                        )
                    }
                }
            }
        }

        // Field 1: Category dropdown selection
        Column {
            Text(
                text = "CLASSIFIED THREAT CATEGORY",
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 6.dp)
            )
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(TitaniumGray)
                    .border(1.dp, CardBorderGray, RoundedCornerShape(12.dp))
                    .clickable { categoryDropdownExp = true }
                    .padding(horizontal = 14.dp, vertical = 12.dp)
                    .testTag("category_dropdown_trigger")
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = selectedCategory, color = com.example.ui.theme.GeoTextPrimary, fontSize = 14.sp, fontWeight = FontWeight.Medium)
                    Icon(imageVector = Icons.Default.ArrowDropDown, contentDescription = "Dropdown indicators", tint = PureMutedGray)
                }
                DropdownMenu(
                    expanded = categoryDropdownExp,
                    onDismissRequest = { categoryDropdownExp = false },
                    modifier = Modifier.background(TitaniumGray)
                ) {
                    categories.forEach { category ->
                        DropdownMenuItem(
                            text = { Text(text = category, color = com.example.ui.theme.GeoTextPrimary, fontWeight = FontWeight.Medium) },
                            onClick = {
                                selectedCategory = category
                                categoryDropdownExp = false
                            },
                            modifier = Modifier.testTag("category_item_$category")
                        )
                    }
                }
            }
        }

        // Row containing District Selection & Severity Level Choice
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Field 2: Incident Area Location (District)
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "INCIDENT AREA / REGION",
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 6.dp)
                )
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(TitaniumGray)
                        .border(1.dp, CardBorderGray, RoundedCornerShape(12.dp))
                        .clickable { districtDropdownExp = true }
                        .padding(horizontal = 14.dp, vertical = 12.dp)
                        .testTag("district_dropdown_trigger")
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(text = selectedDistrict, color = com.example.ui.theme.GeoTextPrimary, fontSize = 14.sp, fontWeight = FontWeight.Medium)
                        Icon(imageVector = Icons.Default.ArrowDropDown, contentDescription = "Dropdown indicator", tint = PureMutedGray)
                    }
                    DropdownMenu(
                        expanded = districtDropdownExp,
                        onDismissRequest = { districtDropdownExp = false },
                        modifier = Modifier.background(TitaniumGray)
                    ) {
                        districts.forEach { district ->
                            DropdownMenuItem(
                                text = { Text(text = district, color = com.example.ui.theme.GeoTextPrimary, fontWeight = FontWeight.Medium) },
                                onClick = {
                                    selectedDistrict = district
                                    districtDropdownExp = false
                                },
                                modifier = Modifier.testTag("district_item_$district")
                            )
                        }
                    }
                }
            }

            // Field 3: Threat severity selection
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "DISCRETION SEVERITY",
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 6.dp)
                )
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(TitaniumGray)
                        .border(1.dp, CardBorderGray, RoundedCornerShape(12.dp)),
                    horizontalArrangement = Arrangement.SpaceAround
                ) {
                    severities.forEach { rank ->
                        val isSelected = rank == selectedSeverity
                        val activeColor = when (rank) {
                            "CRITICAL" -> ShieldRed
                            "HIGH" -> Color(0xFFD29922)
                            else -> CyberGreen
                        }
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .clickable { selectedSeverity = rank }
                                .background(if (isSelected) activeColor.copy(alpha = 0.2f) else Color.Transparent)
                                .padding(vertical = 12.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = when(rank) {
                                    "CRITICAL" -> "CRIT"
                                    "HIGH" -> "HIGH"
                                    "MEDIUM" -> "MED"
                                    else -> "LOW"
                                },
                                color = if (isSelected) activeColor else PureMutedGray,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }

        // Field 4: Rich description multi-line Input
        Column {
            Text(
                text = "DETAILED INFORMATION (EVIDENCE OR CORRUPT ACTIVITY)",
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 6.dp)
            )
            OutlinedTextField(
                value = reportDescription,
                onValueChange = { reportDescription = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(130.dp)
                    .testTag("report_description_field"),
                placeholder = {
                    Text(
                        text = "Report bribery, threats, unsafe zones, or illicit acts. Avoid including your own personal names or identification.",
                        color = PureMutedGray.copy(alpha = 0.6f),
                        fontSize = 12.sp,
                        lineHeight = 16.sp
                    )
                },
                maxLines = 6,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = CyberGreen,
                    unfocusedBorderColor = CardBorderGray,
                    focusedTextColor = com.example.ui.theme.GeoTextPrimary,
                    unfocusedTextColor = com.example.ui.theme.GeoTextPrimary
                ),
                shape = RoundedCornerShape(12.dp)
            )
        }

        // Field 5: REAL TIME CIPHER LOG (Awesome premium visual detail!)
        Column {
            Text(
                text = "SYMMETRIC CRYPTOGRAPHIC CONSOLE PREVIEW",
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 6.dp)
            )
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color.Black)
                    .border(1.dp, CardBorderGray, RoundedCornerShape(12.dp))
                    .padding(12.dp)
            ) {
                Column {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "CIPHER TYPE: AES-256-CBC-PKCS5",
                            color = EncryptSafeGreen,
                            fontSize = 9.sp,
                            fontFamily = FontFamily.Monospace,
                            fontWeight = FontWeight.Bold
                        )
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(100.dp))
                                .background(EncryptSafeGreen.copy(alpha = 0.15f))
                                .padding(horizontal = 6.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = "E2EE ENCRYPTED",
                                color = EncryptSafeGreen,
                                fontSize = 8.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = liveCipher,
                        color = Color(0xFFAAB4C4), // Brighter code readable text inside terminal preview
                        fontSize = 10.sp,
                        fontFamily = FontFamily.Monospace,
                        lineHeight = 14.sp
                    )
                }
            }
        }

        // Submission components
        Button(
            onClick = {
                if (reportDescription.isNotBlank()) {
                    focusManager.clearFocus()
                    viewModel.submitAnonymousReport(
                        category = selectedCategory,
                        description = reportDescription,
                        district = selectedDistrict,
                        severity = selectedSeverity
                    )
                    // Reset fields
                    reportDescription = ""
                    // Success flash and decay animation
                    coroutineScope.launch {
                        displaySuccessAlert = true
                        delay(4500)
                        displaySuccessAlert = false
                    }
                } else {
                    viewModel.triggerSystemPulseNotification("Warning: Cannot submit empty evidence payload.")
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
                .testTag("submit_report_button"),
            colors = ButtonDefaults.buttonColors(
                containerColor = com.example.ui.theme.GeoPrimaryBlue,
                contentColor = Color.White
            ),
            shape = RoundedCornerShape(12.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Icon(imageVector = Icons.Default.Send, contentDescription = "Transmit Report details securely")
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "TRANSMIT ANONYMOUS REPORT",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 0.5.sp
                )
            }
        }
    }
}
