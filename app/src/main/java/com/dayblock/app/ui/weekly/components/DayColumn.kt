package com.dayblock.app.ui.weekly.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.dayblock.app.ui.theme.DayBlockTheme
import com.dayblock.app.ui.weekly.model.DummyEvent
import com.dayblock.app.ui.weekly.model.dummyEvents
import java.time.DayOfWeek

@Composable
fun DayColumn(
    events: List<DummyEvent>,
    modifier: Modifier = Modifier,
) {
    val density = LocalDensity.current
    val hourHeightPx = with(density) { HOUR_HEIGHT.toPx() }

    Box(
        modifier = modifier
            .height(HOUR_HEIGHT * 24)
            .background(MaterialTheme.colorScheme.surfaceVariant),
    ) {
        events.forEach { event ->
            val offsetY = with(density) { (event.startHour * hourHeightPx).toDp() }
            val blockHeight = with(density) { ((event.endHour - event.startHour) * hourHeightPx).toDp() }

            EventBlock(
                event = event,
                blockHeight = blockHeight,
                modifier = Modifier.offset(y = offsetY),
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun DayColumnPreview() {
    DayBlockTheme {
        DayColumn(
            events = dummyEvents.filter { it.dayOfWeek == DayOfWeek.MONDAY },
            modifier = Modifier.height(HOUR_HEIGHT * 24),
        )
    }
}
