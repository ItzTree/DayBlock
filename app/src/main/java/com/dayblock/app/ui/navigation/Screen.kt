package com.dayblock.app.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Today
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Screen(
    val route: String,
    val label: String,
    val icon: ImageVector,
) {
    data object Daily : Screen("daily", "오늘", Icons.Default.Today)
    data object Weekly : Screen("weekly", "주간", Icons.Default.DateRange)
    data object Monthly : Screen("monthly", "월간", Icons.Default.CalendarMonth)
}

val bottomTabs = listOf(Screen.Daily, Screen.Weekly, Screen.Monthly)
