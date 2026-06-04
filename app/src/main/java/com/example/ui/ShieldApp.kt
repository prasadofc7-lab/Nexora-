package com.example.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.screens.AdminScreen
import com.example.ui.screens.AlertsScreen
import com.example.ui.screens.AnalyticsScreen
import com.example.ui.screens.FlutterBlueprintScreen
import com.example.ui.screens.ReportFormScreen
import com.example.ui.theme.CardBorderGray
import com.example.ui.theme.CyberGreen
import com.example.ui.theme.EncryptSafeGreen
import com.example.ui.theme.ShieldRed
import com.example.ui.theme.TitaniumGray

enum class Screen {
    Alerts,
    Report,
    Analytics,
    SecureSync,
    FlutterBlueprint
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ShieldApp(viewModel: ReportViewModel) {
    var currentScreen by remember { mutableStateOf(Screen.Report) }
    val isOnline by viewModel.isOnline.collectAsState()
    val toastMessage by viewModel.showToastNotification.collectAsState()
    val isDuressWiped by viewModel.isDuressWiped.collectAsState()

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        // Profile/Brand circle container
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .clip(RoundedCornerShape(20.dp))
                                .background(com.example.ui.theme.GeoPrimaryBlue),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Lock,
                                contentDescription = "Shield Guard",
                                tint = Color.White,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(
                                text = "Shield LK",
                                color = com.example.ui.theme.GeoTextPrimary,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.SemiBold,
                                lineHeight = 18.sp
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Row(
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(6.dp)
                                        .clip(RoundedCornerShape(100.dp))
                                        .background(if (isOnline) Color(0xFF4CAF50) else com.example.ui.theme.GeoRedActive)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = if (isOnline) "Encrypted Connection" else "Offline Sandbox Mode",
                                    color = com.example.ui.theme.GeoTextSecondary,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Medium
                                )
                            }
                        }
                    }
                },
                actions = {
                    // Geometric warning alert button representing quick info / alarm status
                    Box(
                        modifier = Modifier
                            .padding(end = 16.dp)
                            .size(40.dp)
                            .clip(RoundedCornerShape(20.dp))
                            .background(com.example.ui.theme.GeoRedContainer)
                            .clickable {
                                viewModel.triggerSystemPulseNotification("Security alarm channel normal. Encryption active.")
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Warning,
                            contentDescription = "Threat caution warning",
                            tint = com.example.ui.theme.GeoRedText,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = com.example.ui.theme.GeoBg,
                    titleContentColor = com.example.ui.theme.GeoTextPrimary
                )
            )
        },
        bottomBar = {
            NavigationBar(
                containerColor = Color(0xFFF3F4F9),
                tonalElevation = 8.dp,
                modifier = Modifier.border(1.dp, com.example.ui.theme.GeoDividerGray)
            ) {
                // Pin navigation specs
                NavigationBarItem(
                    selected = currentScreen == Screen.Alerts,
                    onClick = { currentScreen = Screen.Alerts },
                    icon = { Icon(Icons.Default.Warning, contentDescription = "Security Zone Alerts Feed") },
                    label = { Text("Geo Alerts", fontSize = 10.sp, fontWeight = if (currentScreen == Screen.Alerts) FontWeight.Bold else FontWeight.Medium) },
                    colors = navigationBarItemColors(),
                    modifier = Modifier.testTag("nav_alerts_tab")
                )
                NavigationBarItem(
                    selected = currentScreen == Screen.Report,
                    onClick = { currentScreen = Screen.Report },
                    icon = { Icon(Icons.Default.Send, contentDescription = "Transmit anonymous reports") },
                    label = { Text("Report", fontSize = 10.sp, fontWeight = if (currentScreen == Screen.Report) FontWeight.Bold else FontWeight.Medium) },
                    colors = navigationBarItemColors(),
                    modifier = Modifier.testTag("nav_report_tab")
                )
                NavigationBarItem(
                    selected = currentScreen == Screen.Analytics,
                    onClick = { currentScreen = Screen.Analytics },
                    icon = { Icon(Icons.Default.Info, contentDescription = "Threat dynamics analytics dashboard") },
                    label = { Text("Analytics", fontSize = 10.sp, fontWeight = if (currentScreen == Screen.Analytics) FontWeight.Bold else FontWeight.Medium) },
                    colors = navigationBarItemColors(),
                    modifier = Modifier.testTag("nav_analytics_tab")
                )
                NavigationBarItem(
                    selected = currentScreen == Screen.SecureSync,
                    onClick = { currentScreen = Screen.SecureSync },
                    icon = { Icon(Icons.Default.Lock, contentDescription = "Sync controls and Panic mode") },
                    label = { Text("Controls", fontSize = 10.sp, fontWeight = if (currentScreen == Screen.SecureSync) FontWeight.Bold else FontWeight.Medium) },
                    colors = navigationBarItemColors(),
                    modifier = Modifier.testTag("nav_controls_tab")
                )
                NavigationBarItem(
                    selected = currentScreen == Screen.FlutterBlueprint,
                    onClick = { currentScreen = Screen.FlutterBlueprint },
                    icon = { Icon(Icons.Default.Refresh, contentDescription = "Flutter and Firebase Development blueprint docs") },
                    label = { Text("Blueprint", fontSize = 10.sp, fontWeight = if (currentScreen == Screen.FlutterBlueprint) FontWeight.Bold else FontWeight.Medium) },
                    colors = navigationBarItemColors(),
                    modifier = Modifier.testTag("nav_blueprint_tab")
                )
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(com.example.ui.theme.SpaceSlate)
                .padding(innerPadding)
        ) {
            // Screen router
            when (currentScreen) {
                Screen.Alerts -> AlertsScreen(viewModel = viewModel)
                Screen.Report -> ReportFormScreen(viewModel = viewModel)
                Screen.Analytics -> AnalyticsScreen(viewModel = viewModel)
                Screen.SecureSync -> AdminScreen(viewModel = viewModel)
                Screen.FlutterBlueprint -> FlutterBlueprintScreen()
            }

            // Custom Notification Slide-In Box
            AnimatedVisibility(
                visible = toastMessage != null,
                enter = slideInVertically(initialOffsetY = { -it }) + fadeIn(),
                exit = slideOutVertically(targetOffsetY = { -it }) + fadeOut(),
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.TopCenter)
                    .padding(12.dp)
            ) {
                toastMessage?.let { msg ->
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(8.dp))
                            .background(TitaniumGray)
                            .border(1.dp, ShieldRed, RoundedCornerShape(8.dp))
                            .clickable { viewModel.dismissNotification() }
                            .padding(12.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(6.dp)
                                    .clip(RoundedCornerShape(100.dp))
                                    .background(ShieldRed)
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(
                                text = msg,
                                color = Color.White,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.weight(1f)
                            )
                            Text(
                                text = "CLOSE [X]",
                                color = ShieldRed,
                                fontSize = 8.sp,
                                fontWeight = FontWeight.Black
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun navigationBarItemColors() = NavigationBarItemDefaults.colors(
    selectedIconColor = com.example.ui.theme.GeoTextPrimary,
    selectedTextColor = com.example.ui.theme.GeoTextPrimary,
    unselectedIconColor = com.example.ui.theme.GeoTextSecondary,
    unselectedTextColor = com.example.ui.theme.GeoTextSecondary,
    indicatorColor = com.example.ui.theme.GeoPrimaryContainer
)
