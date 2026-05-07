package com.dayblock.app.ui.weekly.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp
import com.dayblock.app.ui.theme.DayBlockTheme
import com.dayblock.app.ui.theme.LocalDayBlockColors
import kotlinx.coroutines.delay
import java.time.LocalTime

@Composable
fun CurrentTimeLine(modifier: Modifier = Modifier) {
    val colors = LocalDayBlockColors.current
    val density = LocalDensity.current
    val hourHeightPx = with(density) { HOUR_HEIGHT.toPx() }

    var currentFraction by remember {
        val now = LocalTime.now()
        mutableFloatStateOf(now.hour + now.minute / 60f)
    }

    LaunchedEffect(Unit) {
        while (true) {
            delay(60_000)
            val now = LocalTime.now()
            currentFraction = now.hour + now.minute / 60f
        }
    }

    val offsetY = with(density) { (currentFraction * hourHeightPx).toDp() }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .offset(y = offsetY),
    ) {
        // 원형 점
        Box(
            modifier = Modifier
                .size(10.dp)
                .align(Alignment.CenterStart)
                .background(colors.primary, CircleShape),
        )
        // 수평선
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 5.dp)
                .height(2.dp)
                .align(Alignment.Center)
                .background(colors.primary),
        )
    }
}
