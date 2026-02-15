package com.example.attendancemanager.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

// Light theme
private val LightColorScheme = lightColorScheme(
    primary = MutedGreen,
    onPrimary = CreamLight,
    primaryContainer = SageGreen,
    onPrimaryContainer = DeepOlive,
    secondary = InfoBlue,
    onSecondary = CreamLight,
    secondaryContainer = SageGreen,
    onSecondaryContainer = DeepOlive,
    tertiary = WarningOrange,
    onTertiary = CreamLight,
    tertiaryContainer = SageGreen,
    onTertiaryContainer = DeepOlive,
    error = ErrorRed,
    onError = CreamLight,
    errorContainer = Color(0xFFF9DEDC),
    onErrorContainer = ErrorRed,
    background = CreamLight,
    onBackground = DeepOlive,
    surface = Color(0xFFFEFCF7),
    onSurface = DeepOlive,
    surfaceVariant = SageGreen,
    onSurfaceVariant = DeepOlive,
    outline = Color(0xFF6B9E80),
    outlineVariant = SageGreen,
    scrim = Color(0xFF000000)
)

// Dark theme
private val DarkColorScheme = darkColorScheme(
    primary = SageGreen,
    onPrimary = DeepOlive,
    primaryContainer = MutedGreen,
    onPrimaryContainer = CreamLight,
    secondary = InfoBlue,
    onSecondary = DeepOlive,
    secondaryContainer = Color(0xFF0E5248),
    onSecondaryContainer = CreamLight,
    tertiary = WarningOrange,
    onTertiary = DeepOlive,
    tertiaryContainer = Color(0xFF6D4F2B),
    onTertiaryContainer = CreamLight,
    error = ErrorRed,
    onError = DeepOlive,
    errorContainer = Color(0xFF6F1D1B),
    onErrorContainer = Color(0xFFF9DEDC),
    background = DarkBackground,
    onBackground = CreamLight,
    surface = DarkSurface,
    onSurface = CreamLight,
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = SageGreen,
    outline = SageGreen,
    outlineVariant = DarkSurfaceVariant,
    scrim = Color(0xFF000000)
)

@Composable
fun AttendanceManagerTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
