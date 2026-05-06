package com.dayblock.app.ui.weekly.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.dayblock.app.ui.theme.DayBlockTheme

@Composable
fun DayColumn(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .height(HOUR_HEIGHT * 24)
            .background(MaterialTheme.colorScheme.surfaceVariant),
    )
}

@Preview(showBackground = true)
@Composable
private fun DayColumnPreview() {
    DayBlockTheme {
        DayColumn()
    }
}
