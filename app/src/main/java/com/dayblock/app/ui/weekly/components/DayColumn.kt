package com.dayblock.app.ui.weekly.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp
import com.dayblock.app.ui.theme.LocalDayBlockColors
import com.dayblock.app.ui.weekly.model.DummyEvent

@Composable
fun DayColumn(
    events: List<DummyEvent>,
    isToday: Boolean = false,
    isLastColumn: Boolean = false,
    onEventClick: (DummyEvent) -> Unit = {},
    modifier: Modifier = Modifier,
) {
    val density = LocalDensity.current
    val hourHeightPx = with(density) { HOUR_HEIGHT.toPx() }
    val colors = LocalDayBlockColors.current
    val bgColor = if (isToday) colors.surfaceDim else colors.surface
    val gridLineColor = colors.gridLine

    Box(
        modifier = modifier
            .height(HOUR_HEIGHT * 24)
            .background(bgColor)
            .drawBehind {
                val lineWidth = 1.dp.toPx()
                // 매 정시 가로선
                for (h in 0..23) {
                    val y = h * hourHeightPx
                    drawLine(
                        gridLineColor,
                        Offset(0f, y),
                        Offset(size.width, y),
                        lineWidth,
                    )
                }
                // 오른쪽 세로 구분선
                if (!isLastColumn) {
                    drawLine(
                        gridLineColor,
                        Offset(size.width, 0f),
                        Offset(size.width, size.height),
                        lineWidth,
                    )
                }
            }
    ) {
        events.forEach { event ->
            val offsetY = with(density) { (event.startHour * hourHeightPx).toDp() }
            val blockHeight = with(density) { ((event.endHour - event.startHour) * hourHeightPx).toDp() }

            EventBlock(
                event = event,
                blockHeight = blockHeight,
                onClick = { onEventClick(event) },
                modifier = Modifier.offset(y = offsetY),
            )
        }

        if (isToday) {
            CurrentTimeLine()
        }
    }

}
