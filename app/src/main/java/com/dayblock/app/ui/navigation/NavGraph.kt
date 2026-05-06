package com.dayblock.app.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.dayblock.app.ui.daily.DailyScreen
import com.dayblock.app.ui.monthly.MonthlyScreen
import com.dayblock.app.ui.weekly.WeeklyScreen

@Composable
fun NavGraph(navController: NavHostController, modifier: Modifier = Modifier) {
    NavHost(
        navController = navController,
        startDestination = Screen.Weekly.route,
        modifier = modifier,
    ) {
        composable(Screen.Daily.route) { DailyScreen() }
        composable(Screen.Weekly.route) { WeeklyScreen() }
        composable(Screen.Monthly.route) { MonthlyScreen() }
    }
}
