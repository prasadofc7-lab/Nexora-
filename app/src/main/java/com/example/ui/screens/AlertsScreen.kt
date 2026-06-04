package com.example.ui.screens

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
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
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.AlertItem
import com.example.ui.ReportViewModel
import com.example.ui.theme.AlertAmber
import com.example.ui.theme.CardBorderGray
import com.example.ui.theme.CyberGreen
import com.example.ui.theme.ShieldRed
import com.example.ui.theme.TitaniumGray

@Composable
fun AlertsScreen(viewModel: ReportViewModel) {
    val activeDistrict by viewModel.currentDistrict.collectAsState()
    val systemAlerts by viewModel.systemAlerts.collectAsState()
    
    val districts = listOf("Colombo", "Jaffna", "Trincomalee", "Galle", "Kandy")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .testTag("alerts_screen_container")
    ) {
        // Radar Sweep Header
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(130.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(TitaniumGray)
                .border(1.dp, CardBorderGray, RoundedCornerShape(12.dp)),
            contentAlignment = Alignment.Center
        ) {
            RadarScanSweep(activeDistrict = activeDistrict)
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.padding(12.dp)
            ) {
                Text(
                    text = "GEO-FENCING RADAR SENSOR ACTIVE",
                    color = CyberGreen,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.5.sp
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Sector LK: $activeDistrict Regional Matrix",
                    color = com.example.ui.theme.GeoTextPrimary,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = "E2EE Communications Connected",
                    color = MaterialTheme.colorScheme.tertiary,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Geo-Location switcher description
        Text(
            text = "SIMULATE CURRENT DEVICE LOCATION",
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        // Switch location chips
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            districts.forEach { district ->
                val isSelected = district == activeDistrict
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(8.dp))
                        .background(if (isSelected) MaterialTheme.colorScheme.primary else com.example.ui.theme.CharcoalSteel)
                        .border(
                            1.dp, 
                            if (isSelected) ShieldRed else CardBorderGray, 
                            RoundedCornerShape(8.dp)
                        )
                        .clickable { viewModel.selectDistrict(district) }
                        .padding(vertical = 8.dp)
                        .testTag("district_chip_$district"),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = district,
                        color = if (isSelected) Color.White else com.example.ui.theme.GeoTextPrimary,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        Text(
            text = "LIVE REGIONAL SAFETY ADVISORIES (${systemAlerts.size})",
            color = MaterialTheme.colorScheme.onSurface,
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 10.dp)
        )

        if (systemAlerts.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "No alerts found for selected boundaries.",
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontSize = 14.sp
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(systemAlerts) { alert ->
                    AlertCard(alert = alert)
                }
            }
        }
    }
}

@Composable
fun AlertCard(alert: AlertItem) {
    val indicatorColor = when (alert.severity) {
        "CRITICAL" -> ShieldRed
        "HIGH" -> AlertAmber
        else -> CyberGreen
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, CardBorderGray, RoundedCornerShape(12.dp)),
        colors = CardDefaults.cardColors(containerColor = TitaniumGray)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.Top
        ) {
            Box(
                modifier = Modifier
                    .size(8.dp)
                    .clip(RoundedCornerShape(100.dp))
                    .background(indicatorColor)
                    .align(Alignment.CenterVertically)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = alert.title,
                        color = com.example.ui.theme.GeoTextPrimary,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = alert.timestamp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        fontSize = 11.sp
                    )
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = alert.description,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontSize = 12.sp,
                    lineHeight = 16.sp
                )
                Spacer(modifier = Modifier.height(8.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Warning,
                        contentDescription = "Threat Level Indicator",
                        tint = indicatorColor,
                        modifier = Modifier.size(12.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "RISK PROFILE: ${alert.severity}",
                        color = indicatorColor,
                        fontSize = 9.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 0.5.sp
                    )
                }
            }
        }
    }
}

@Composable
fun RadarScanSweep(activeDistrict: String) {
    val infiniteTransition = rememberInfiniteTransition(label = "Radar Sweep Animation")
    val radarSweepAngle by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(4000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "Radar Angle"
    )
    val pulses by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(2500, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "Radar Pulse"
    )

    Canvas(modifier = Modifier.fillMaxSize()) {
        val center = Offset(size.width / 2, size.height / 2)
        val outerRadius = size.height * 0.9f

        // Draw concentric scanning rings
        drawCircle(
            color = CyberGreen.copy(alpha = 0.05f),
            radius = outerRadius,
            center = center,
            style = Stroke(width = 1.dp.toPx())
        )
        drawCircle(
            color = CyberGreen.copy(alpha = 0.08f),
            radius = outerRadius * 0.65f,
            center = center,
            style = Stroke(width = 1.dp.toPx())
        )
        drawCircle(
            color = CyberGreen.copy(alpha = 0.12f),
            radius = outerRadius * 0.3f,
            center = center,
            style = Stroke(width = 1.dp.toPx())
        )

        // Dynamic radar scanner hand line
        val lineLength = outerRadius
        val angleRad = Math.toRadians(radarSweepAngle.toDouble())
        val scanEnd = Offset(
            x = center.x + (lineLength * Math.cos(angleRad)).toFloat(),
            y = center.y + (lineLength * Math.sin(angleRad)).toFloat()
        )
        drawLine(
            color = CyberGreen.copy(alpha = 0.4f),
            start = center,
            end = scanEnd,
            strokeWidth = 2.dp.toPx()
        )

        // Draw glowing security focal centers
        drawCircle(
            color = ShieldRed.copy(alpha = 0.4f * (1f - pulses)),
            radius = 35.dp.toPx() * pulses,
            center = center,
            style = Stroke(width = 2.dp.toPx())
        )
    }
}
