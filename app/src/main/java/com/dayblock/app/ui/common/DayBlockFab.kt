package com.dayblock.app.ui.common

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.unit.dp
import com.dayblock.app.ui.theme.DayBlockThemeAccess

@Composable
fun DayBlockFab(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = DayBlockThemeAccess.colors
    val shape = RoundedCornerShape(18.dp)
    val shadowColor = colors.fabShadow

    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .shadow(
                elevation = 10.dp,
                shape = shape,
                ambientColor = shadowColor,
                spotColor = shadowColor,
            )
            .size(56.dp)
            .clip(shape)
            .background(colors.primary)
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = onClick,
            ),
    ) {
        Icon(
            imageVector = Icons.Default.Add,
            contentDescription = "일정 추가",
            tint = colors.onPrimary,
        )
    }
}