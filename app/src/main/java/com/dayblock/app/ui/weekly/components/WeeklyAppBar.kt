package com.dayblock.app.ui.weekly.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dayblock.app.ui.theme.LocalDayBlockColors
import java.time.LocalDate

@Composable
fun WeeklyAppBar(
    weekStartDate: LocalDate,
    onTitleClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = LocalDayBlockColors.current
    val thursday = weekStartDate.plusDays(3)
    val year = "${thursday.year}"
    val month = "${thursday.monthValue}월"
    val weekOfMonth = (thursday.dayOfMonth - 1) / 7 + 1
    val weekOrdinal = listOf("첫째", "둘째", "셋째", "넷째", "다섯째")
        .getOrElse(weekOfMonth - 1) { "${weekOfMonth}째" }
    val weekTitle = "$month $weekOrdinal 주"

    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(colors.headerBg)
            .padding(start = 16.dp, end = 16.dp, top = 10.dp, bottom = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(
            modifier = Modifier
                .clip(RoundedCornerShape(8.dp))
                .clickable { onTitleClick() }
                .padding(4.dp),
        ) {
            Text(
                text = year,
                fontSize = 11.sp,
                fontWeight = FontWeight.Medium,
                letterSpacing = 0.4.sp,
                color = colors.onSurfaceVar,
            )
            Text(
                text = weekTitle,
                fontSize = 22.sp,
                fontWeight = FontWeight.SemiBold,
                letterSpacing = (-0.3).sp,
                color = colors.onSurface,
            )
        }
        Row {
            IconButton(onClick = { }) {
                Icon(
                    imageVector = Icons.Outlined.Schedule,
                    contentDescription = null,
                    tint = colors.onSurfaceVar,
                )
            }
            IconButton(onClick = { }) {
                Icon(
                    imageVector = Icons.Outlined.Settings,
                    contentDescription = null,
                    tint = colors.onSurfaceVar,
                )
            }
        }
    }
}