package com.matrusneh.health.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

/** Baby Pink theme — spec: primary #F4C2C2, secondary #FFD1DC, background #FFF5F7 (pastel, no harsh coral). */
private val BabyPinkPrimary = Color(0xFFF4C2C2)
private val BabyPinkSecondary = Color(0xFFFFD1DC)
private val BabyPinkBackground = Color(0xFFFFF5F7)
private val BabyPinkSurface = Color(0xFFFFFBFC)
private val OnBabyPinkPrimary = Color(0xFF4A3838)
private val OnBabyPinkSecondary = Color(0xFF4A3838)
private val OnBabyPinkBackground = Color(0xFF3D3235)

val MatruSnehLightColorScheme: ColorScheme = lightColorScheme(
    primary = BabyPinkPrimary,
    onPrimary = OnBabyPinkPrimary,
    primaryContainer = Color(0xFFFFE0E6),
    onPrimaryContainer = Color(0xFF5C4548),
    secondary = BabyPinkSecondary,
    onSecondary = OnBabyPinkSecondary,
    secondaryContainer = Color(0xFFFFE8EE),
    onSecondaryContainer = Color(0xFF5C4A4E),
    tertiary = Color(0xFFE8C4D4),
    onTertiary = Color(0xFF4A3838),
    background = BabyPinkBackground,
    onBackground = OnBabyPinkBackground,
    surface = BabyPinkSurface,
    onSurface = OnBabyPinkBackground,
    surfaceVariant = Color(0xFFFFEEF2),
    onSurfaceVariant = Color(0xFF6B5A5E),
    outline = Color(0xFFD4BFC4),
    error = Color(0xFFC74B5C),
    onError = Color.White,
    errorContainer = Color(0xFFFFDAD9),
    onErrorContainer = Color(0xFF5C1F28),
)

private val MatruSnehDarkColorScheme: ColorScheme = darkColorScheme(
    primary = Color(0xFFFFB4B4),
    onPrimary = Color(0xFF442626),
    primaryContainer = Color(0xFF5C3838),
    onPrimaryContainer = Color(0xFFFFD9D9),
    secondary = Color(0xFFFFB7C5),
    onSecondary = Color(0xFF44262C),
    secondaryContainer = Color(0xFF5D3D47),
    onSecondaryContainer = Color(0xFFFFD8E4),
    background = Color(0xFF1C1B1B),
    onBackground = Color(0xFFE6E1E2),
    surface = Color(0xFF1C1B1B),
    onSurface = Color(0xFFE6E1E2),
    error = Color(0xFFFFB4AB),
    onError = Color(0xFF690005),
)

/** Larger defaults for first-time smartphone users — pair with minimum 48.dp touch targets in UI. */
private val MatruSnehTypography = Typography(
    displayLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = 36.sp,
        lineHeight = 44.sp,
    ),
    headlineLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.SemiBold,
        fontSize = 28.sp,
        lineHeight = 36.sp,
    ),
    titleLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.SemiBold,
        fontSize = 22.sp,
        lineHeight = 28.sp,
    ),
    bodyLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = 18.sp,
        lineHeight = 26.sp,
    ),
    labelLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Medium,
        fontSize = 16.sp,
        lineHeight = 22.sp,
    ),
)

@Composable
fun MatruSnehTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val colorScheme = if (darkTheme) MatruSnehDarkColorScheme else MatruSnehLightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = MatruSnehTypography,
        content = content,
    )
}
