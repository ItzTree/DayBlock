package com.dayblock.app.ui.weekly

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.dayblock.app.ui.theme.DayBlockTheme

@Composable
fun WeeklyScreen() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text("주간")
    }
}

@Preview(showBackground = true)
@Composable
private fun WeeklyScreenPreview() {
    DayBlockTheme {
        WeeklyScreen()
    }
}
