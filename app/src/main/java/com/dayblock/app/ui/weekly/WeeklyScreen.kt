package com.dayblock.app.ui.weekly

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.dayblock.app.ui.theme.DayBlockTheme
import com.dayblock.app.ui.weekly.components.DayColumn
import com.dayblock.app.ui.weekly.components.DayHeader
import com.dayblock.app.ui.weekly.components.TimeColumn
import com.dayblock.app.ui.weekly.model.dummyEvents
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.temporal.TemporalAdjusters

@Composable
fun WeeklyScreen() {
    val today = LocalDate.now()
    val weekStart = today.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY))
    val weekDays = listOf(
        DayOfWeek.MONDAY, DayOfWeek.TUESDAY, DayOfWeek.WEDNESDAY,
        DayOfWeek.THURSDAY, DayOfWeek.FRIDAY, DayOfWeek.SATURDAY, DayOfWeek.SUNDAY,
    )

    Column(modifier = Modifier.fillMaxSize()) {
        DayHeader(weekStartDate = weekStart)
        Row(modifier = Modifier.weight(1f).verticalScroll(rememberScrollState())) {
            TimeColumn()
            weekDays.forEach { day ->
                DayColumn(
                    events = dummyEvents.filter { it.dayOfWeek == day },
                    modifier = Modifier.weight(1f),
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun WeeklyScreenPreview() {
    DayBlockTheme {
        WeeklyScreen()
    }
}
