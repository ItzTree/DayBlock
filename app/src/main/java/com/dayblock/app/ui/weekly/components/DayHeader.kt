package com.dayblock.app.ui.weekly.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dayblock.app.ui.theme.LocalDayBlockColors
import java.time.LocalDate
import java.time.format.TextStyle
import java.util.Locale

@Composable
fun DayHeader(
    weekStartDate: LocalDate,
    modifier: Modifier = Modifier,
) {
    val colors = LocalDayBlockColors.current
    val today = LocalDate.now()


    Column (modifier = modifier.fillMaxWidth().background(colors.headerBg)) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(top = 6.dp, bottom = 8.dp),
        ) {
            Spacer(modifier = Modifier.width(32.dp))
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
                        fontSize = 10.sp,
                        fontWeight = FontWeight.SemiBold,
                        letterSpacing = 0.4.sp,
                        color = when {
                            isToday -> colors.today
                            date.dayOfWeek == java.time.DayOfWeek.SUNDAY -> colors.today
                            date.dayOfWeek == java.time.DayOfWeek.SATURDAY -> colors.primary
                            else -> colors.onSurfaceVar
                        },
                    )
                    if (isToday) {
                        Box(
                            modifier = Modifier
                                .size(30.dp)
                                .background(colors.today, CircleShape),
                            contentAlignment = Alignment.Center,
                        ) {
                            Text(
                                text = "${date.dayOfMonth}",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = colors.onPrimary,
                            )
                        }
                    } else {
                        Box(
                            modifier = Modifier.size(30.dp),
                            contentAlignment = Alignment.Center,
                        ) {
                            Text(
                                text = "${date.dayOfMonth}",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = colors.onSurface,
                            )
                        }
                    }
                }
            }
        }
        HorizontalDivider(thickness = 1.dp, color = colors.outlineDim)
    }
}
