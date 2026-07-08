package com.alivemusic.joaolucasgds.presentation.features.home.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.alivemusic.joaolucasgds.presentation.theme.AliveTheme
import com.alivemusic.joaolucasgds.presentation.theme.getAliveTypography

@Composable
fun RecentlyPlayedItem(
    trackName: String,
    artist: String,
    modifier: Modifier = Modifier
) {
    val typography = getAliveTypography()

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .width(160.dp)
            .clickable { /* */ }
    ) {
        Box(
            modifier = Modifier
                .size(160.dp)
                .clip(CircleShape)
                .background(AliveTheme.colors.surface)
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(text = trackName, style = typography.titleSmall, maxLines = 1)
        Text(text = artist, style = typography.bodySmall, maxLines = 1)
    }
}