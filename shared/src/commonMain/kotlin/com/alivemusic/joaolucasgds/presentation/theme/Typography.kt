package com.alivemusic.joaolucasgds.presentation.theme

import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import org.jetbrains.compose.resources.Font
import alivemusic.shared.generated.resources.Res
import alivemusic.shared.generated.resources.*

val ManropeFontFamily
    @Composable get() = FontFamily(
        Font(Res.font.manrope_light, FontWeight.Light),
        Font(Res.font.manrope_regular, FontWeight.Normal),
        Font(Res.font.manrope_bold, FontWeight.Bold),
        Font(Res.font.manrope_extrabold, FontWeight.ExtraBold)
    )

@Composable
fun getAliveTypography(): Typography {
    val manrope = ManropeFontFamily

    return Typography(
        // "Hello user"
        titleLarge = TextStyle(
            fontFamily = manrope,
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp,
            color = AliveTheme.colors.textPrimary
        ),
        // Títulos de seção
        titleMedium = TextStyle(
            fontFamily = manrope,
            fontWeight = FontWeight.ExtraBold,
            fontSize = 15.sp,
            color = AliveTheme.colors.textPrimary
        ),
        // Títulos de itens (músicas/playlists)
        titleSmall = TextStyle(
            fontFamily = manrope,
            fontWeight = FontWeight.Bold,
            fontSize = 12.sp,
            color = AliveTheme.colors.textPrimary
        ),
        // Legendas e subtítulos
        bodySmall = TextStyle(
            fontFamily = manrope,
            fontWeight = FontWeight.Normal,
            fontSize = 10.sp,
            color = AliveTheme.colors.textSecondary
        ),
        // Logo AliveMusic
        labelSmall = TextStyle(
            fontFamily = manrope,
            fontWeight = FontWeight.Bold,
            fontSize = 10.sp,
            color = AliveTheme.colors.textPrimary
        )
    )
}