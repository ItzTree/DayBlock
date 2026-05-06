package com.dayblock.app.ui.monthly

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.dayblock.app.ui.theme.DayBlockTheme

@Composable
fun MonthlyScreen() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text("월간")
    }
}

@Preview(showBackground = true)
@Composable
private fun MonthlyScreenPreview() {
    DayBlockTheme {
        MonthlyScreen()
    }
}
