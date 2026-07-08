package com.alivemusic.joaolucasgds.presentation.theme

import androidx.compose.ui.graphics.Color
data class AliveColors(
    val background: Color,
    val surface: Color,
    val primary: Color,
    val textPrimary: Color,
    val textSecondary: Color,
    val icons: Color,
    val isDark: Boolean
)

// Default Theme
val DefaultBlackColors = AliveColors(
    background = Color(0xFF0A0A10),
    surface = Color(0xFF1E1E1E),
    textPrimary = Color(0xFFFFFFFF),
    primary = Color(0xFFE0D8C8),
    textSecondary = Color(0x80FFFFFF),
    icons = Color(0xFFE0D8C8),
    isDark = true
)

// Amoled Theme
val AmoledColors = AliveColors(
    background = Color(0xFF000000),
    surface = Color(0xFF121212),
    textPrimary = Color(0xFFFFFFFF),
    primary = Color(0xFFE0D8C8),
    textSecondary = Color(0x80FFFFFF),
    icons = Color(0xFFE0D8C8),
    isDark = true
)

// Burgundy Theme