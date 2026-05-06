package com.dayblock.app.ui.weekly.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.dayblock.app.ui.theme.DayBlockTheme

val HOUR_HEIGHT = 44.dp

@Composable
fun TimeColumn(modifier: Modifier = Modifier) {
    Column(modifier = modifier.width(24.dp)) {
        repeat(24) { hour ->
            Box(
                modifier = Modifier.height(HOUR_HEIGHT),
                contentAlignment = Alignment.TopCenter,
            ) {
                Text(
                    text = "$hour",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun TimeColumnPreview() {
    DayBlockTheme {
        TimeColumn()
    }
}
