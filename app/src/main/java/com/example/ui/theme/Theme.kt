package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val SecureColorScheme = lightColorScheme(
    primary = GeoPrimaryBlue,
    onPrimary = Color.White,
    secondary = GeoPurpleContainer,
    onSecondary = GeoPurpleText,
    tertiary = GeoGreenContainer,
    onTertiary = GeoGreenText,
    background = GeoBg,
    onBackground = GeoTextPrimary,
    surface = GeoWhite,
    onSurface = GeoTextPrimary,
    surfaceVariant = GeoBg,
    onSurfaceVariant = GeoTextSecondary,
    error = GeoRedActive,
    onError = Color.White,
    outline = GeoBorderGray
)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = false, // Conform to Geometric Balance light theme by default
    dynamicColor: Boolean = false, 
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = SecureColorScheme,
        typography = Typography,
        content = content
    )
}

