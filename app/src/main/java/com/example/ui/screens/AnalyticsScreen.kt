package com.example.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.ReportViewModel
import com.example.ui.theme.AlertAmber
import com.example.ui.theme.CardBorderGray
import com.example.ui.theme.CharcoalSteel
import com.example.ui.theme.CyberGreen
import com.example.ui.theme.EncryptSafeGreen
import com.example.ui.theme.PureMutedGray
import com.example.ui.theme.ShieldRed
import com.example.ui.theme.TitaniumGray

@Composable
fun AnalyticsScreen(viewModel: ReportViewModel) {
    val scrollState = rememberScrollState()
    val reports by viewModel.allReports.collectAsState()

    // 1. Compute Severity metrics
    val criticalCount = remember(reports) { reports.count { it.severity == "CRITICAL" } }
    val highCount = remember(reports) { reports.count { it.severity == "HIGH" } }
    val mediumCount = remember(reports) { reports.count { it.severity == "MEDIUM" } }
    val lowCount = remember(reports) { reports.count { it.severity == "LOW" } }
    val totalCount = reports.size

    // 2. Compute Category metrics
    val natSecCount = remember(reports) { reports.count { it.category == "National Security" } }
    val corruptionCount = remember(reports) { reports.count { it.category == "Corruption" } }
    val disturbanceCount = remember(reports) { reports.count { it.category == "Public Disturbance" } }
    val otherCount = remember(reports) { reports.count { it.category == "Other Threats" } }

    // 3. Compute District metrics
    val colomboCount = remember(reports) { reports.count { it.district == "Colombo" } }
    val jaffnaCount = remember(reports) { reports.count { it.district == "Jaffna" } }
    val trincoCount = remember(reports) { reports.count { it.district == "Trincomalee" } }
    val galleCount = remember(reports) { reports.count { it.district == "Galle" } }
    val kandyCount = remember(reports) { reports.count { it.district == "Kandy" } }

    val pendingSyncs = remember(reports) { reports.count { !it.isSynced } }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(scrollState)
            .testTag("analytics_screen_container"),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        
        Text(
            text = "REAL-TIME SECURE THREAT INTEL",
            color = com.example.ui.theme.GeoTextPrimary,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )

        // Metadata grid stats
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Widget 1: Total Classified Threats
            Card(
                modifier = Modifier
                    .weight(1f)
                    .border(1.dp, CardBorderGray, RoundedCornerShape(12.dp)),
                colors = CardDefaults.cardColors(containerColor = TitaniumGray)
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text(text = "SANDBOX REVIEWS", color = PureMutedGray, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(text = totalCount.toString(), color = com.example.ui.theme.GeoTextPrimary, fontSize = 24.sp, fontWeight = FontWeight.ExtraBold)
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(text = "Total localized logs", color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 9.sp)
                }
            }

            // Widget 2: Pending Sync queue items
            Card(
                modifier = Modifier
                    .weight(1f)
                    .border(1.dp, CardBorderGray, RoundedCornerShape(12.dp)),
                colors = CardDefaults.cardColors(containerColor = TitaniumGray)
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text(text = "SYNCING BACKLOG", color = PureMutedGray, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(4.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(text = pendingSyncs.toString(), color = if (pendingSyncs > 0) ShieldRed else EncryptSafeGreen, fontSize = 24.sp, fontWeight = FontWeight.ExtraBold)
                        if (pendingSyncs > 0) {
                            Spacer(modifier = Modifier.width(6.dp))
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(4.dp))
                                    .background(ShieldRed.copy(alpha = 0.2f))
                                    .padding(horizontal = 4.dp, vertical = 2.dp)
                            ) {
                                Text(text = "OFFLINE", color = ShieldRed, fontSize = 8.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(text = "Unsynchronized reports", color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 9.sp)
                }
            }
        }

        // Section: Threat Severity bar chart
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, CardBorderGray, RoundedCornerShape(12.dp)),
            colors = CardDefaults.cardColors(containerColor = TitaniumGray)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "SEVERITY SPECTRUM MATRIX",
                    color = com.example.ui.theme.GeoTextPrimary,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 0.5.sp
                )
                Spacer(modifier = Modifier.height(14.dp))

                // Canvas drawing chart row bar
                Canvas(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(30.dp)
                ) {
                    val width = size.width
                    val height = size.height

                    // Percentages
                    val total = if (totalCount == 0) 1f else totalCount.toFloat()
                    val critRatio = criticalCount.toFloat() / total
                    val highRatio = highCount.toFloat() / total
                    val medRatio = mediumCount.toFloat() / total
                    val lowRatio = lowCount.toFloat() / total

                    var startX = 0f

                    // 1. Critical Seg (Red)
                    if (critRatio > 0) {
                        val segmentWidth = width * critRatio
                        drawRect(
                            color = ShieldRed,
                            topLeft = Offset(startX, 0f),
                            size = Size(segmentWidth, height)
                        )
                        startX += segmentWidth
                    }
                    // 2. High Seg (Amber)
                    if (highRatio > 0) {
                        val segmentWidth = width * highRatio
                        drawRect(
                            color = AlertAmber,
                            topLeft = Offset(startX, 0f),
                            size = Size(segmentWidth, height)
                        )
                        startX += segmentWidth
                    }
                    // 3. Medium Seg (Green)
                    if (medRatio > 0) {
                        val segmentWidth = width * medRatio
                        drawRect(
                            color = EncryptSafeGreen,
                            topLeft = Offset(startX, 0f),
                            size = Size(segmentWidth, height)
                        )
                        startX += segmentWidth
                    }
                    // 4. Low Seg (Blue)
                    if (lowRatio > 0) {
                        val segmentWidth = width * lowRatio
                        drawRect(
                            color = CyberGreen,
                            topLeft = Offset(startX, 0f),
                            size = Size(segmentWidth, height)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Severity legend descriptions
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    LegendLineItem(color = ShieldRed, label = "CRITICAL SECURITY THREATS", count = criticalCount)
                    LegendLineItem(color = AlertAmber, label = "HIGH PRIORITY INQUIRIES", count = highCount)
                    LegendLineItem(color = EncryptSafeGreen, label = "REGULAR CORRUPTION ALERTS", count = mediumCount)
                    LegendLineItem(color = CyberGreen, label = "GENERAL PUBLIC INCIDENTS", count = lowCount)
                }
            }
        }

        // Section: Regional Hotspots analysis
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, CardBorderGray, RoundedCornerShape(12.dp)),
            colors = CardDefaults.cardColors(containerColor = TitaniumGray)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "GEOGRAPHICAL DENSITY SCORECARD",
                    color = com.example.ui.theme.GeoTextPrimary,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(12.dp))

                val maxCount = maxOf(colomboCount, jaffnaCount, trincoCount, galleCount, kandyCount, 1)

                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    GeographicProgressRow(label = "Colombo District", count = colomboCount, maxCount = maxCount)
                    GeographicProgressRow(label = "Jaffna Sector", count = jaffnaCount, maxCount = maxCount)
                    GeographicProgressRow(label = "Trincomalee Coast", count = trincoCount, maxCount = maxCount)
                    GeographicProgressRow(label = "Galle Province", count = galleCount, maxCount = maxCount)
                    GeographicProgressRow(label = "Kandy Highlands", count = kandyCount, maxCount = maxCount)
                }
            }
        }

        // Sector classification overview (National security vs corruption, etc.)
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, CardBorderGray, RoundedCornerShape(12.dp)),
            colors = CardDefaults.cardColors(containerColor = TitaniumGray)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "TACTICAL THREAT CLASSIFICATIONS",
                    color = com.example.ui.theme.GeoTextPrimary,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.weight(1f)) {
                        Text(text = "NATIONAL SEC", color = PureMutedGray, fontSize = 9.sp, fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(text = natSecCount.toString(), color = ShieldRed, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                    }
                    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.weight(1f)) {
                        Text(text = "CORRUPTION", color = PureMutedGray, fontSize = 9.sp, fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(text = corruptionCount.toString(), color = AlertAmber, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                    }
                    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.weight(1f)) {
                        Text(text = "DISTURBANCE", color = PureMutedGray, fontSize = 9.sp, fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(text = disturbanceCount.toString(), color = CyberGreen, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                    }
                    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.weight(1f)) {
                        Text(text = "OTHER", color = PureMutedGray, fontSize = 9.sp, fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(text = otherCount.toString(), color = com.example.ui.theme.GeoPrimaryBlue, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }

        // Informational disclaimer for authorities
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Default.Info,
                contentDescription = "Tactical Intel Notice",
                tint = PureMutedGray,
                modifier = Modifier.size(16.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "These aggregates are populated from active cryptographic sandboxes in real time. Payloads are strictly encrypted on device.",
                color = PureMutedGray,
                fontSize = 9.sp,
                lineHeight = 12.sp,
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
fun LegendLineItem(color: Color, label: String, count: Int) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(10.dp)
                    .background(color, RoundedCornerShape(2.dp))
            )
            Spacer(modifier = Modifier.width(10.dp))
            Text(text = label, color = PureMutedGray, fontSize = 10.sp, fontWeight = FontWeight.Bold)
        }
        Text(text = "$count cases", color = com.example.ui.theme.GeoTextPrimary, fontSize = 11.sp, fontWeight = FontWeight.ExtraBold)
    }
}

@Composable
fun GeographicProgressRow(label: String, count: Int, maxCount: Int) {
    val barRatio = count.toFloat() / maxCount.toFloat()
    Column {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = label, color = PureMutedGray, fontSize = 11.sp)
            Text(text = "$count reports", color = com.example.ui.theme.GeoTextPrimary, fontSize = 11.sp, fontWeight = FontWeight.Bold)
        }
        Spacer(modifier = Modifier.height(4.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(6.dp)
                .clip(RoundedCornerShape(3.dp))
                .background(CharcoalSteel)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(barRatio)
                    .height(6.dp)
                    .background(CyberGreen)
            )
        }
    }
}
