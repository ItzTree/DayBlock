package com.dayblock.app.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider

private val LightColorScheme = lightColorScheme(
    primary = LightDayBlockColors.primary,
    onPrimary = LightDayBlockColors.onPrimary,
    background = LightDayBlockColors.bg,
    surface = LightDayBlockColors.surface,
    onSurface = LightDayBlockColors.onSurface,
    onSurfaceVariant = LightDayBlockColors.onSurfaceVar,
    outline = LightDayBlockColors.outline,
    outlineVariant = LightDayBlockColors.outlineDim,
    surfaceContainer = LightDayBlockColors.surfaceContainer,
    surfaceContainerHigh = LightDayBlockColors.surfaceContainerHigh,
    surfaceDim = LightDayBlockColors.surfaceDim,
    error = LightDayBlockColors.today,
)

private val DarkColorScheme = darkColorScheme(
    primary = DarkDayBlockColors.primary,
    onPrimary = DarkDayBlockColors.onPrimary,
    background = DarkDayBlockColors.bg,
    surface = DarkDayBlockColors.surface,
    onSurface = DarkDayBlockColors.onSurface,
    onSurfaceVariant = DarkDayBlockColors.onSurfaceVar,
    outline = DarkDayBlockColors.outline,
    outlineVariant = DarkDayBlockColors.outlineDim,
    surfaceContainer = DarkDayBlockColors.surfaceContainer,
    surfaceContainerHigh = DarkDayBlockColors.surfaceContainerHigh,
    surfaceDim = DarkDayBlockColors.surfaceDim,
    error = DarkDayBlockColors.today,
)

@Composable
fun DayBlockTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val dayBlockColors = if (darkTheme) DarkDayBlockColors else LightDayBlockColors
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    CompositionLocalProvider(LocalDayBlockColors provides dayBlockColors) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = Typography,
            content = content,
        )
    }
}

object DayBlockThemeAccess {
    val colors: DayBlockColors
        @Composable get() = LocalDayBlockColors.current
}
