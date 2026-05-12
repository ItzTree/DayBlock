package com.dayblock.app.ui.theme

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

@Immutable
data class DayBlockColors(
    val bg: Color,
    val surface: Color,
    val surfaceDim: Color,
    val surfaceContainer: Color,
    val surfaceContainerHigh: Color,
    val outline: Color,
    val outlineDim: Color,
    val onSurface: Color,
    val onSurfaceVar: Color,
    val onSurfaceMuted: Color,
    val primary: Color,
    val onPrimary: Color,
    val today: Color,
    val todoCheckBorder: Color,
    val headerBg: Color,
    val gridLine: Color,
    val gridLineStrong: Color,
    val pillActive: Color,
    val fabShadow: Color,
)

val LightDayBlockColors = DayBlockColors(
    bg = Color(0xFFFBFBFB),
    surface = Color(0xFFFFFFFF),
    surfaceDim = Color(0xFFF3F4F6),
    surfaceContainer = Color(0xFFF6F7F8),
    surfaceContainerHigh = Color(0xFFEEF0F2),
    outline = Color(0xFFDCDEE2),
    outlineDim = Color(0xFFE8EAED),
    onSurface = Color(0xFF1C1D1F),
    onSurfaceVar = Color(0xFF5E6266),
    onSurfaceMuted = Color(0xFF8A8E93),
    primary = Color(0xFF2A6DF4),
    onPrimary = Color(0xFFFFFFFF),
    today = Color(0xFFD93025),
    todoCheckBorder = Color(0xFF7A7E83),
    headerBg = Color(0xFFFFFFFF),
    gridLine = Color(0xFFEEF0F2),
    gridLineStrong = Color(0xFFE1E3E7),
    pillActive = Color(0xFF2A6DF4).copy(alpha = 0.10f),
    fabShadow = Color(0xFF2A6DF4).copy(alpha = 0.35f),
)

val DarkDayBlockColors = DayBlockColors(
    bg = Color(0xFF0F1012),
    surface = Color(0xFF16181B),
    surfaceDim = Color(0xFF101113),
    surfaceContainer = Color(0xFF1B1D20),
    surfaceContainerHigh = Color(0xFF23262A),
    outline = Color(0xFF2A2D31),
    outlineDim = Color(0xFF202327),
    onSurface = Color(0xFFE6E7E9),
    onSurfaceVar = Color(0xFFA3A7AC),
    onSurfaceMuted = Color(0xFF6F7378),
    primary = Color(0xFF7AA6FF),
    onPrimary = Color(0xFF0A1830),
    today = Color(0xFFFF5B4C),
    todoCheckBorder = Color(0xFFA3A7AC),
    headerBg = Color(0xFF16181B),
    gridLine = Color(0xFF1B1D20),
    gridLineStrong = Color(0xFF23262A),
    pillActive = Color(0xFF7AA6FF).copy(alpha = 0.18f),
    fabShadow = Color.Black.copy(alpha = 0.5f),
)

val LocalDayBlockColors = staticCompositionLocalOf { LightDayBlockColors }

@Immutable
data class CategoryHue(
    val id: String,
    val name: String,
    val hue: Int,
)

val DefaultCategories = listOf(
    CategoryHue("class", "수업", 220),
    CategoryHue("exam", "시험", 18),
    CategoryHue("meeting", "미팅", 152),
    CategoryHue("workout", "운동", 35),
    CategoryHue("club", "동아리", 285),
    CategoryHue("study", "공부", 195),
    CategoryHue("meal", "식사", 80),
    CategoryHue("personal", "개인", 320),
)
