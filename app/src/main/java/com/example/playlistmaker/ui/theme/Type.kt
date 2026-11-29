package com.example.playlistmaker.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.playlistmaker.R

val YsDisplay = FontFamily(
    Font(R.font.yandex_sans_display_regular, FontWeight.Normal),
    Font(R.font.yandex_sans_display_bold, FontWeight.Bold),
    Font(R.font.yandex_sans_display_thin, FontWeight.Thin),
    Font(R.font.yandex_sans_display_light, FontWeight.Light),
    Font(R.font.yandex_sans_display_regular_italic, FontWeight.Normal, FontStyle.Italic)
)

val YsText = FontFamily(
    Font(R.font.yandex_sans_text_medium, FontWeight.Medium),
    Font(R.font.yandex_sans_text_bold, FontWeight.Bold),
    Font(R.font.yandex_sans_text_thin, FontWeight.Thin),
    Font(R.font.yandex_sans_text_light, FontWeight.Light),
    Font(R.font.yandex_sans_text_regular_italic, FontWeight.Normal, style = FontStyle.Italic),
    Font(R.font.yandex_sans_text_regular, FontWeight.Normal)
)

val Typography = Typography(
    bodyLarge = TextStyle(
        fontFamily = YsDisplay,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.sp
    ),
    titleLarge = TextStyle(
        fontFamily = YsText,
        fontWeight = FontWeight.Medium,
        fontSize = 22.sp,
        lineHeight = 22.sp,
        letterSpacing = 0.sp
    ),
    labelSmall = TextStyle(
        fontFamily = YsDisplay,
        fontWeight = FontWeight.Normal,
        fontSize = 11.sp,
        lineHeight = 11.sp,
        letterSpacing = 0.sp
    )
)