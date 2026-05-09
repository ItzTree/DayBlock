package com.dayblock.app.ui.weekly.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp
import com.dayblock.app.ui.theme.LocalDayBlockColors
import com.dayblock.app.ui.weekly.model.DummyEvent

@Composable
fun DayColumn(
    events: List<DummyEvent>,
    isToday: Boolean = false,
    onEventClick: (DummyEvent) -> Unit = {},
    modifier: Modifier = Modifier,
) {
    val density = LocalDensity.current
    val hourHeightPx = with(density) { HOUR_HEIGHT.toPx() }
    val colors = LocalDayBlockColors.current
    val bgColor = if (isToday) colors.surfaceDim else colors.surface

    Box(
        modifier = modifier
            .height(HOUR_HEIGHT * 24)
            .background(bgColor),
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
