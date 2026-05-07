package com.dayblock.app.ui.weekly.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowLeft
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.dayblock.app.ui.theme.LocalDayBlockColors
import java.time.LocalDate
import java.time.format.TextStyle
import java.util.Locale

@Composable
fun DayHeader(
    weekStartDate: LocalDate,
    onPreviousWeek: () -> Unit = {},
    onNextWeek: () -> Unit = {},
    modifier: Modifier = Modifier,
) {
    val colors = LocalDayBlockColors.current
    val today = LocalDate.now()

    Column(modifier = modifier) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onPreviousWeek) {
                Icon(
                    imageVector = Icons.Default.KeyboardArrowLeft,
                    contentDescription = "이전 주",
                )
            }
            val weekEnd = weekStartDate.plusDays(6)
            val rangeLabel = "${weekStartDate.monthValue}.${weekStartDate.dayOfMonth} – ${weekEnd.monthValue}.${weekEnd.dayOfMonth}"
            Text(
                text = rangeLabel,
                style = MaterialTheme.typography.titleSmall,
            )
            IconButton(onClick = onNextWeek) {
                Icon(
                    imageVector = Icons.Default.KeyboardArrowRight,
                    contentDescription = "다음 주",
                )
            }
        }
        Row {
            Spacer(modifier = Modifier.width(24.dp))
            repeat(7) { index ->
                val date = weekStartDate.plusDays(index.toLong())
                val dayName = date.dayOfWeek.getDisplayName(TextStyle.SHORT, Locale.KOREAN)
                val isToday = date == today

                Column(
                    modifier = Modifier.weight(1f),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center,
                ) {
                    Text(
                        text = dayName,
                        style = MaterialTheme.typography.labelSmall,
                        color = if (isToday) colors.today else colors.onSurfaceVar,
                    )
                    if (isToday) {
                        Box(
                            modifier = Modifier
                                .size(28.dp)
                                .background(colors.today, CircleShape),
                            contentAlignment = Alignment.Center,
                        ) {
                            Text(
                                text = "${date.dayOfMonth}",
                                style = MaterialTheme.typography.titleSmall,
                                color = colors.onPrimary,
                            )
                        }
                    } else {
                        Text(
                            text = "${date.dayOfMonth}",
                            style = MaterialTheme.typography.titleSmall,
                        )
                    }
                }
            }
        }
    }
}
