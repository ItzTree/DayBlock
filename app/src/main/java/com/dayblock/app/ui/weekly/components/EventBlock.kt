package com.dayblock.app.ui.weekly.components

import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dayblock.app.ui.theme.CategoryColorUtil
import com.dayblock.app.ui.theme.DayBlockTheme
import com.dayblock.app.ui.weekly.model.DummyEvent
import java.time.DayOfWeek

@Composable
fun EventBlock(
    event: DummyEvent,
    blockHeight: Dp,
    modifier: Modifier = Modifier,
) {
    val isDark = isSystemInDarkTheme()
    val colors = CategoryColorUtil.eventBlockColors(event.categoryHue, isDark, event.id)
    val hasLocation = event.location != null

    // 블록 높이 구간별 줄 수 배분
    // padding 제외 실제 텍스트 영역 ≈ blockHeight - 7dp, 한 줄 ≈ 14dp
    val titleMaxLines: Int
    val locationMaxLines: Int
    when {
        !hasLocation || blockHeight < 34.dp -> {
            titleMaxLines = if (blockHeight < 22.dp) 1 else 2
            locationMaxLines = 0
        }
        blockHeight < 56.dp -> {
            titleMaxLines = 1
            locationMaxLines = 1
        }
        else -> {
            titleMaxLines = 2
            locationMaxLines = 2
        }
    }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(blockHeight)
            .padding(start = 2.dp, end = 2.dp, top = 1.dp)
            .clip(RoundedCornerShape(4.dp))
            .background(colors.bg)
            .padding(horizontal = 5.dp, vertical = 3.dp),
    ) {
        Column {
            Text(
                text = event.title,
                color = colors.fg,
                fontSize = 10.sp,
                fontWeight = FontWeight.SemiBold,
                lineHeight = 12.sp,
                maxLines = titleMaxLines,
                overflow = TextOverflow.Ellipsis,
            )
            if (locationMaxLines > 0) {
                Text(
                    text = event.location!!,
                    color = colors.fg,
                    fontSize = 10.sp,
                    lineHeight = 12.sp,
                    maxLines = locationMaxLines,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun EventBlockPreview() {
    DayBlockTheme {
        EventBlock(
            event = DummyEvent("1", "알고리즘", "공학관 301", DayOfWeek.MONDAY, 9f, 10.5f, 220),
            blockHeight = HOUR_HEIGHT * 1.5f,
        )
    }
}
