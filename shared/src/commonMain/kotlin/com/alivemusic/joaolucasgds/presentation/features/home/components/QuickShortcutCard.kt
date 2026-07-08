package com.alivemusic.joaolucasgds.presentation.features.home.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.alivemusic.joaolucasgds.presentation.theme.AliveTheme
import com.alivemusic.joaolucasgds.presentation.theme.getAliveTypography

@Composable
fun QuickShortcutCard(
    title: String,
    subtitle: String,
    modifier: Modifier = Modifier
) {
    val typography = getAliveTypography()

    Row(
        modifier = modifier
            .height(50.dp)
            .clip(RoundedCornerShape(10.dp))
            .background(AliveTheme.colors.surface)
            .clickable { /* Ação futura */ },
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(50.dp)
                .background(AliveTheme.colors.textSecondary.copy(alpha = 0.2f))
        )

        Column(
            modifier = Modifier
                .padding(start = 12.dp, end = 8.dp)
                .weight(1f),
            verticalArrangement = Arrangement.Center
        ) {
            Text(text = title, style = typography.titleSmall, maxLines = 1)
            if (subtitle.isNotEmpty()) {
                Text(text = subtitle, style = typography.bodySmall, maxLines = 1)
            }
        }
    }
}