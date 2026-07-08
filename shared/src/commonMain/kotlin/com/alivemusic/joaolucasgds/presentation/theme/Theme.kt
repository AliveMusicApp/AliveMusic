package com.alivemusic.joaolucasgds.presentation.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf

enum class AliveThemeType {
    DEFAULT_BLACK, AMOLED
}

val LocalAliveColors = staticCompositionLocalOf<AliveColors> {
    error("Nenhum tema AliveMusic fornecido!")
}

@Composable
fun AliveMusicTheme(
    themeType: AliveThemeType = AliveThemeType.DEFAULT_BLACK,
    content: @Composable () -> Unit
) {
    val colors = when (themeType) {
        AliveThemeType.DEFAULT_BLACK -> DefaultBlackColors
        AliveThemeType.AMOLED -> AmoledColors
    }

    CompositionLocalProvider(
        LocalAliveColors provides colors
    ) {
        content()
    }
}

object AliveTheme {
    val colors: AliveColors
        @Composable get() = LocalAliveColors.current
}