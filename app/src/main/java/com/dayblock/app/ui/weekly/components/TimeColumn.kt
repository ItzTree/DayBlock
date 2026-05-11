package com.dayblock.app.ui.weekly.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dayblock.app.ui.theme.LocalDayBlockColors

val HOUR_HEIGHT = 44.dp

@Composable
fun TimeColumn(modifier: Modifier = Modifier) {
    val colors = LocalDayBlockColors.current
    val gridLineColor = colors.gridLine

    Column(
        modifier = modifier
            .width(24.dp)
            .drawBehind {
                drawLine(
                    color = gridLineColor,
                    start = Offset(size.width, 0f),
                    end = Offset(size.width, size.height),
                    strokeWidth = 1.dp.toPx(),
                )
            }
    ) {
        repeat(24) { hour ->
            Box(
                modifier = Modifier.height(HOUR_HEIGHT),
                contentAlignment = Alignment.TopCenter,
            ) {
                Text(
                    text = "$hour",
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Medium,
                    color = colors.onSurfaceMuted,
                    modifier = Modifier.offset(y = (-6).dp),
                )
            }
        }
    }
}
