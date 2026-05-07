package com.dayblock.app.ui.navigation

import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.dayblock.app.ui.daily.DailyScreen
import com.dayblock.app.ui.monthly.MonthlyScreen
import com.dayblock.app.ui.weekly.WeeklyScreen
import kotlinx.coroutines.CoroutineScope

@Composable
fun NavGraph(
    navController: NavHostController,
    snackbarHostState: SnackbarHostState,
    scope: CoroutineScope,
    modifier: Modifier = Modifier,
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Weekly.route,
        modifier = modifier,
    ) {
        composable(Screen.Daily.route) { DailyScreen() }
        composable(Screen.Weekly.route) { WeeklyScreen(snackbarHostState = snackbarHostState, scope = scope) }
        composable(Screen.Monthly.route) { MonthlyScreen() }
    }
}
