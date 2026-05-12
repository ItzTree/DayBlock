package com.dayblock.app.ui.weekly.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.roundToInt
import com.dayblock.app.ui.theme.LocalDayBlockColors

val HOUR_HEIGHT = 44.dp

@Composable
fun TimeColumn(modifier: Modifier = Modifier) {
    val colors = LocalDayBlockColors.current
    val gridLineColor = colors.gridLine
    val density = LocalDensity.current
    val hourHeightPx = with(density) { HOUR_HEIGHT.toPx() }
    val labelOffsetPx = with(density) { 6.dp.toPx() }

    Box(
        modifier = modifier
            .width(24.dp)
            .height(HOUR_HEIGHT * 24)
            .drawBehind {
                drawLine(
                    color = gridLineColor,
                    start = Offset(size.width, 0f),
                    end = Offset(size.width, size.height),
                    strokeWidth = 1.dp.toPx(),
                )
            }
    ) {
        for (hour in 0..23) {
            Text(
                text = "$hour",
                style = TextStyle(
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Medium,
                    color = colors.onSurfaceMuted,
                    fontFeatureSettings = "tnum",
                ),
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .offset { IntOffset(0, (hour * hourHeightPx - labelOffsetPx).roundToInt()) },
            )
        }
    }
}
