package com.alivemusic.joaolucasgds.presentation.features.home.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.alivemusic.joaolucasgds.presentation.theme.AliveTheme

@Composable
fun ForYouCard(
    title: String,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .size(160.dp)
            .clip(RoundedCornerShape(10.dp))
            .background(AliveTheme.colors.surface)
            .clickable { /* */ }
    ) {}
}