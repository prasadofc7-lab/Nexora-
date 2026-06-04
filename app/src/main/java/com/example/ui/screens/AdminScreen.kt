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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.ReportEntity
import com.example.security.CryptoManager
import com.example.ui.ReportViewModel
import com.example.ui.theme.AlertAmber
import com.example.ui.theme.CardBorderGray
import com.example.ui.theme.CharcoalSteel
import com.example.ui.theme.CyberGreen
import com.example.ui.theme.EncryptSafeGreen
import com.example.ui.theme.PureMutedGray
import com.example.ui.theme.ShieldRed
import com.example.ui.theme.SpaceSlate
import com.example.ui.theme.TitaniumGray
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun AdminScreen(viewModel: ReportViewModel) {
    val reports by viewModel.allReports.collectAsState()
    val isOnline by viewModel.isOnline.collectAsState()
    val syncState by viewModel.syncState.collectAsState()
    val isDuressWiped by viewModel.isDuressWiped.collectAsState()

    var showPanicConfirmation by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .testTag("admin_screen_container")
    ) {
        // Safe Zone / Duress Wipe State
        if (isDuressWiped) {
            DuressWipedOverlay(viewModel = viewModel)
            return
        }

        // Section A: Dual-State Simulated Connection Panel
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, CardBorderGray, RoundedCornerShape(12.dp)),
            colors = CardDefaults.cardColors(containerColor = TitaniumGray)
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Text(
                    text = "SECURE NETWORK & FIREBASE SYNCHRONIZER",
                    color = com.example.ui.theme.GeoTextPrimary,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 0.5.sp
                )
                Spacer(modifier = Modifier.height(10.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(8.dp)
                                .clip(RoundedCornerShape(100.dp))
                                .background(if (isOnline) EncryptSafeGreen else ShieldRed)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = if (isOnline) "SECURE COMM CHANNEL: ONLINE" else "OFFLINE LOCAL SANDBOX MODE",
                            color = if (isOnline) EncryptSafeGreen else ShieldRed,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }

                    // Trivial switch mimicking state transition
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(8.dp))
                            .background(CharcoalSteel)
                            .border(1.dp, CardBorderGray, RoundedCornerShape(8.dp))
                            .clickable { viewModel.toggleNetwork() }
                            .padding(horizontal = 10.dp, vertical = 6.dp)
                            .testTag("network_toggle_switch"),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = if (isOnline) "GO OFFLINE" else "CONNECT",
                            color = com.example.ui.theme.GeoTextPrimary,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Connection details & trigger manual sync
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "Last status: ${syncState.statusMessage}",
                        color = PureMutedGray,
                        fontSize = 10.sp,
                        modifier = Modifier.weight(1f)
                    )
                    
                    if (isOnline) {
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(CyberGreen.copy(alpha = 0.15f))
                                .border(1.dp, CyberGreen, RoundedCornerShape(8.dp))
                                .clickable { viewModel.syncPendingReports() }
                               .padding(horizontal = 10.dp, vertical = 6.dp)
                               .testTag("manual_sync_trigger"),
                            contentAlignment = Alignment.Center
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Default.Refresh,
                                    contentDescription = "Sync records",
                                    tint = CyberGreen,
                                    modifier = Modifier.size(12.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(text = "SYNC NOW", color = CyberGreen, fontSize = 9.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }

                if (syncState.isSyncing) {
                    Spacer(modifier = Modifier.height(10.dp))
                    LinearProgressIndicator(
                        modifier = Modifier.fillMaxWidth(),
                        color = CyberGreen,
                        trackColor = CharcoalSteel
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Trigger Panic Wipe Option
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(8.dp))
                .background(ShieldRed.copy(alpha = 0.1f))
                .border(1.dp, ShieldRed.copy(alpha = 0.4f), RoundedCornerShape(8.dp))
                .padding(12.dp)
        ) {
            Column {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.Warning,
                            contentDescription = "Threat caution mark",
                            tint = ShieldRed,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "DURESS PROTOCOL ACTIVATION (PANIC WIPE)",
                            color = ShieldRed,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    if (!showPanicConfirmation) {
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(6.dp))
                                .background(ShieldRed)
                                .clickable { showPanicConfirmation = true }
                                .padding(horizontal = 10.dp, vertical = 6.dp)
                                .testTag("panic_trigger_box"),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(text = "ARM DETONATOR", color = Color.White, fontSize = 9.sp, fontWeight = FontWeight.ExtraBold)
                        }
                    }
                }

                AnimatedVisibility(visible = showPanicConfirmation) {
                    Column(modifier = Modifier.padding(top = 10.dp)) {
                        Text(
                            text = "Warning: Arming Panic Mode will instantaneously wipe the entire Room Database and drop all access tokens. This action is irreversible.",
                            color = com.example.ui.theme.GeoRedText,
                            fontSize = 10.sp,
                            lineHeight = 14.sp
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            // Erase Button
                            Button(
                                onClick = {
                                    viewModel.executePanicWipe()
                                    showPanicConfirmation = false
                                },
                                modifier = Modifier
                                    .weight(1f)
                                    .height(36.dp)
                                    .testTag("panic_confirm_erase_btn"),
                                colors = ButtonDefaults.buttonColors(containerColor = ShieldRed)
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(imageVector = Icons.Default.Delete, contentDescription = "Trash wipe", modifier = Modifier.size(14.dp))
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(text = "EXECUTE IMMINENT ERASE", fontSize = 10.sp, fontWeight = FontWeight.Bold)
                                }
                            }

                            // Cancel Button
                            Button(
                                onClick = { showPanicConfirmation = false },
                                modifier = Modifier
                                    .weight(0.6f)
                                    .height(36.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = CharcoalSteel)
                            ) {
                                Text(text = "CANCEL ACTION", fontSize = 10.sp, fontWeight = FontWeight.SemiBold)
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Column list of active local reports
        Text(
            text = "E2EE ACTIVE SANDBOX METRICS (${reports.size})",
            color = com.example.ui.theme.GeoTextPrimary,
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 10.dp)
        )

        if (reports.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(imageVector = Icons.Default.Info, contentDescription = "Info Empty state", tint = PureMutedGray, modifier = Modifier.size(40.dp))
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = "No recorded secure reports inside database.",
                        color = PureMutedGray,
                        fontSize = 12.sp
                    )
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(reports) { report ->
                    DecryptedConsoleCard(report = report)
                }
            }
        }
    }
}

@Composable
fun DecryptedConsoleCard(report: ReportEntity) {
    // Standard toggler enabling administrative decryption preview
    var isDecrypted by remember { mutableStateOf(false) }

    val statusString = if (report.isSynced) "SYNCED" else "PENDING QUEUE"
    val badgeColor = if (report.isSynced) EncryptSafeGreen else ShieldRed
    val severityColor = when (report.severity) {
        "CRITICAL" -> ShieldRed
        "HIGH" -> AlertAmber
        else -> CyberGreen
    }

    val displayDate = remember(report.timestamp) {
        try {
            val sdf = SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault())
            sdf.format(Date(report.timestamp))
        } catch (e: Exception) {
            "Time check failed"
        }
    }

    // Decrypt on demand
    val messageText = remember(report.encryptedPayload, isDecrypted) {
        if (isDecrypted) {
            CryptoManager.decrypt(report.encryptedPayload)
        } else {
            report.encryptedPayload
        }
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, CardBorderGray, RoundedCornerShape(12.dp)),
        colors = CardDefaults.cardColors(containerColor = TitaniumGray)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            // Card Header row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(6.dp)
                            .clip(RoundedCornerShape(100.dp))
                            .background(severityColor)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = report.category.uppercase(),
                        color = com.example.ui.theme.GeoTextPrimary,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.ExtraBold
                    )
                }

                // Sync Queue Badge
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(4.dp))
                        .background(badgeColor.copy(alpha = 0.15f))
                        .border(1.dp, badgeColor, RoundedCornerShape(4.dp))
                        .padding(horizontal = 6.dp, vertical = 2.dp)
                ) {
                    Text(
                        text = statusString,
                        color = badgeColor,
                        fontSize = 8.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Metadata summary details
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Column {
                    Text(text = "DISTRICT LOC", color = PureMutedGray, fontSize = 8.sp, fontWeight = FontWeight.Bold)
                    Text(text = report.district, color = com.example.ui.theme.GeoTextPrimary, fontSize = 11.sp)
                }
                Column {
                    Text(text = "TIME REGISTERED", color = PureMutedGray, fontSize = 8.sp, fontWeight = FontWeight.Bold)
                    Text(text = displayDate, color = com.example.ui.theme.GeoTextPrimary, fontSize = 11.sp)
                }
                Column {
                    Text(text = "THREAT CLASS", color = PureMutedGray, fontSize = 8.sp, fontWeight = FontWeight.Bold)
                    Text(text = report.severity, color = severityColor, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Message encryption console pane
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(8.dp))
                    .background(Color.Black)
                    .border(1.dp, CardBorderGray, RoundedCornerShape(8.dp))
                    .clickable { isDecrypted = !isDecrypted }
                    .padding(10.dp)
                    .testTag("decrypt_card_trigger_${report.id}")
            ) {
                Column {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = if (isDecrypted) "SECURE LOG: PLAINTEXT VIEW" else "E2EE CIPHER TEXT LOADED",
                            color = if (isDecrypted) EncryptSafeGreen else CyberGreen,
                            fontSize = 8.sp,
                            fontFamily = FontFamily.Monospace,
                            fontWeight = FontWeight.Bold
                        )
                        Icon(
                            imageVector = Icons.Default.Lock,
                            contentDescription = "Shield decryption lock status indicator",
                            tint = if (isDecrypted) EncryptSafeGreen else CyberGreen,
                            modifier = Modifier.size(12.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = messageText,
                        color = if (isDecrypted) com.example.ui.theme.GeoTextPrimary else PureMutedGray,
                        fontSize = 11.sp,
                        fontFamily = FontFamily.Monospace,
                        lineHeight = 14.sp
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Tap block stream to toggle secure client-side decryption",
                        color = PureMutedGray.copy(alpha = 0.5f),
                        fontSize = 8.sp,
                        fontStyle = androidx.compose.ui.text.font.FontStyle.Italic
                    )
                }
            }
        }
    }
}

@Composable
fun DuressWipedOverlay(viewModel: ReportViewModel) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(SpaceSlate),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(20.dp)
        ) {
            Icon(
                imageVector = Icons.Default.Delete,
                contentDescription = "Wipe icon details",
                tint = ShieldRed,
                modifier = Modifier.size(60.dp)
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "DURESS protocol executed successfully.",
                style = MaterialTheme.typography.titleLarge,
                color = ShieldRed,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "All sandboxed databases, symmetric keys, log buffers, and network sync pools have been entirely wiped and destroyed from the local system.",
                color = PureMutedGray,
                fontSize = 11.sp,
                lineHeight = 16.sp,
                textAlign = androidx.compose.ui.text.style.TextAlign.Center
            )
            Spacer(modifier = Modifier.height(24.dp))
            Button(
                onClick = { viewModel.restoreFromDuress() },
                colors = ButtonDefaults.buttonColors(containerColor = CyberGreen),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.testTag("panic_restore_trigger")
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(imageVector = Icons.Default.Refresh, contentDescription = "Restore", modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(text = "Restructure Sandbox and Database Seeds", color = Color.Black, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}
