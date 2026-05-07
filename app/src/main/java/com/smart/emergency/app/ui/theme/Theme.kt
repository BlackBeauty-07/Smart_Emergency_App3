package com.smart.emergency.app.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// UKZN Westville Brand Colors
val UKZNBlue = Color(0xFF003B8E)
val UKZNBlue2 = Color(0xFF0056C8)
val UKZNGold = Color(0xFFFFB800)
val UKZNGoldLight = Color(0xFFFFD451)
val CriticalRed = Color(0xFFE24B4A)
val ModerateAmber = Color(0xFFBA7517)
val SafeGreen = Color(0xFF2E7D32)
val BackgroundLight = Color(0xFFF4F6FB)
val BackgroundDark = Color(0xFF050A18)
val SurfaceDark = Color(0xFF0D1628)
val CardDark = Color(0xFF112040)

private val LightColorScheme = lightColorScheme(
    primary = UKZNBlue,
    onPrimary = Color.White,
    secondary = UKZNGold,
    onSecondary = Color.Black,
    background = BackgroundLight,
    surface = Color.White,
    onBackground = Color(0xFF0A0A2E),
    onSurface = Color(0xFF0A0A2E),
    surfaceVariant = Color(0xFFEEF2FF),
    outline = Color(0xFFDDE3F0)
)

private val DarkColorScheme = darkColorScheme(
    primary = UKZNGold,
    onPrimary = Color.Black,
    secondary = UKZNBlue2,
    onSecondary = Color.White,
    background = BackgroundDark,
    surface = SurfaceDark,
    onBackground = Color.White,
    onSurface = Color.White,
    surfaceVariant = CardDark,
    outline = Color(0xFF1E3A6E)
)

@Composable
fun SmartEmergencyAppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}