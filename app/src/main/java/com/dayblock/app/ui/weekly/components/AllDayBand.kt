package com.dayblock.app.ui.weekly.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dayblock.app.ui.theme.LocalDayBlockColors

data class AllDayItem(
    val title: String,
    val dayIndex: Int,
)

@Composable
fun AllDayBand (
    items: List<AllDayItem>,
    modifier: Modifier = Modifier,
) {
    val colors = LocalDayBlockColors.current

    Column(modifier = modifier.fillMaxWidth().background(colors.headerBg)) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .defaultMinSize(minHeight = 38.dp)
                .padding(top = 4.dp, bottom = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(
                modifier = Modifier.width(24.dp),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = "종일",
                    fontSize = 9.sp,
                    fontWeight = FontWeight.SemiBold,
                    letterSpacing = 0.4.sp,
                    color = colors.onSurfaceMuted,
                )
            }
            repeat(7) { index ->
                Box(
                    modifier = Modifier.weight(1f).padding(horizontal = 1.dp),
                    contentAlignment = Alignment.CenterStart,
                ) {
                    val dayItems = items.filter { it.dayIndex == index }
                    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        dayItems.forEach { item ->
                            Text(
                                text = item.title,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Medium,
                                color = colors.primary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier
                                    .clip(RoundedCornerShape(4.dp))
                                    .background(colors.primary.copy(alpha = 0.10f))
                                    .padding(horizontal = 5.dp, vertical = 2.dp),
                            )
                        }
                    }
                }
            }
        }
        HorizontalDivider(thickness = 1.dp, color = colors.outline)
    }
}