package com.dayblock.app.ui.weekly

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.dayblock.app.ui.weekly.components.AllDayBand
import com.dayblock.app.ui.weekly.components.AllDayItem
import com.dayblock.app.ui.weekly.components.DayColumn
import com.dayblock.app.ui.weekly.components.DayHeader
import com.dayblock.app.ui.weekly.components.TimeColumn
import com.dayblock.app.ui.weekly.components.WeeklyAppBar
import com.dayblock.app.ui.weekly.model.dummyEvents
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.temporal.TemporalAdjusters

@Composable
fun WeeklyScreen(snackbarHostState: SnackbarHostState, scope: CoroutineScope) {
    val today = LocalDate.now()
    val todayMonday = today.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY))
    val initialPage = 5200
    val pagerState = rememberPagerState(initialPage = initialPage) { 10400 }
    val currentWeekStart = todayMonday.plusWeeks((pagerState.currentPage - initialPage).toLong())
    val weekDays = listOf(
        DayOfWeek.MONDAY, DayOfWeek.TUESDAY, DayOfWeek.WEDNESDAY,
        DayOfWeek.THURSDAY, DayOfWeek.FRIDAY, DayOfWeek.SATURDAY, DayOfWeek.SUNDAY,
    )
    val dummyAllDayItems = listOf(
        AllDayItem("석가탄신일", 0),
        AllDayItem("팀 회식", 3),
    )

    Column(modifier = Modifier.fillMaxSize()) {
        WeeklyAppBar(
            weekStartDate = currentWeekStart,
            onTitleClick = {
                scope.launch { pagerState.animateScrollToPage(initialPage) }
            },
        )
        DayHeader(
            weekStartDate = currentWeekStart,
        )
        AllDayBand(items = dummyAllDayItems)
        val scrollState = rememberScrollState()
        HorizontalPager(
            state = pagerState,
            modifier = Modifier.weight(1f),
        ) { page ->
            val weekStart = todayMonday.plusWeeks((page - initialPage).toLong())
            Box(modifier = Modifier.fillMaxSize().verticalScroll(scrollState).padding(top = 8.dp, bottom = 72.dp)) {
                Row {
                    TimeColumn()
                    weekDays.forEachIndexed { index, day ->
                        val date = weekStart.plusDays(index.toLong())
                        DayColumn(
                            events = dummyEvents.filter { it.dayOfWeek == day },
                            isToday = date == today,
                            isLastColumn = index == 6,
                            onEventClick = { event ->
                                scope.launch { snackbarHostState.showSnackbar(event.title) }
                            },
                            modifier = Modifier.weight(1f),
                        )
                    }
                }
            }
        }
    }
}
