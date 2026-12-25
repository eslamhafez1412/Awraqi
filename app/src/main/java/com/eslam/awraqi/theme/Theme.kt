package com.eslam.awraqi.theme

import com.eslam.awraqi.R

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.material3.LocalTextStyle
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

/**
 * بالِت أوراقي. الألوان بتتغيّر مع وضع النظام (فاتح/ليلي) وبتفضل نفس الهوية:
 * تيل #01565D · تيل غامق #00494F · دهبي #D2AB34 · كريمي #F6F4EF.
 */
private var nightNow = false

/** 0 = حسب النظام · 1 = فاتح · 2 = ليلي. بيتقرا من الإعدادات وبيسري فورًا. */
var ThemeMode by androidx.compose.runtime.mutableStateOf(0)

val IsNight: Boolean get() = nightNow

// ---- فاتح (الأساسي) ----
private val LightTeal = Color(0xFF01565D)
private val LightTealDark = Color(0xFF00494F)
private val LightGold = Color(0xFFD2AB34)
private val LightCream = Color(0xFFF6F4EF)
private val LightInk = Color(0xFF10211F)
private val LightMuted = Color(0xFF64736F)
private val LightWarn = Color(0xFFA9491F)
private val LightLine = Color(0xFFE4DFD3)
private val LightCard = Color(0xFFFFFFFF)
private val LightCardBorder = Color(0xFFE8E2D6)
private val LightPortal = Color(0xFFF8F0D4)

// ---- ليلي (مشتق من نفس الهوية، مرفوع الإضاءة عشان التباين) ----
private val NightTeal = Color(0xFF1B7F88)
private val NightTealDark = Color(0xFF7FD3D8)
private val NightGold = Color(0xFFE4C05A)
private val NightCream = Color(0xFF0E1513)
private val NightInk = Color(0xFFE8F1EF)
private val NightMuted = Color(0xFF9BA9A5)
private val NightWarn = Color(0xFFFF9E7A)
private val NightLine = Color(0xFF24312D)
private val NightCard = Color(0xFF16211E)
private val NightCardBorder = Color(0xFF26332F)
private val NightPortal = Color(0xFF2A2416)

val Teal: Color get() = if (nightNow) NightTeal else LightTeal
val TealDark: Color get() = if (nightNow) NightTealDark else LightTealDark
val Gold: Color get() = if (nightNow) NightGold else LightGold
val Cream: Color get() = if (nightNow) NightCream else LightCream
val Ink: Color get() = if (nightNow) NightInk else LightInk
val Muted: Color get() = if (nightNow) NightMuted else LightMuted
val Warn: Color get() = if (nightNow) NightWarn else LightWarn
val Line: Color get() = if (nightNow) NightLine else LightLine
val CardBg: Color get() = if (nightNow) NightCard else LightCard
val CardBorder: Color get() = if (nightNow) NightCardBorder else LightCardBorder
val PortalBg: Color get() = if (nightNow) NightPortal else LightPortal

/** النص فوق الأزرار التيل: أبيض في الفاتح، وأبيض في الليلي كمان (تباين كافٍ على #1B7F88). */
val OnTeal: Color get() = Color.White

val CairoFamily = FontFamily(
    Font(R.font.cairo_regular, FontWeight.Normal),
    Font(R.font.cairo_bold, FontWeight.Bold)
)

/** أحجام وتباعد أسطر مريح للعربي: 12 / 14 / 16 / 20 / 24 */
val AwraqiTypography = Typography(
    displaySmall = TextStyle(fontFamily = CairoFamily, fontSize = 24.sp, lineHeight = 34.sp, fontWeight = FontWeight.ExtraBold),
    headlineMedium = TextStyle(fontFamily = CairoFamily, fontSize = 20.sp, lineHeight = 30.sp, fontWeight = FontWeight.ExtraBold),
    titleLarge = TextStyle(fontFamily = CairoFamily, fontSize = 16.sp, lineHeight = 26.sp, fontWeight = FontWeight.Bold),
    titleMedium = TextStyle(fontFamily = CairoFamily, fontSize = 14.sp, lineHeight = 24.sp, fontWeight = FontWeight.Bold),
    bodyLarge = TextStyle(fontFamily = CairoFamily, fontSize = 14.sp, lineHeight = 24.sp),
    bodyMedium = TextStyle(fontFamily = CairoFamily, fontSize = 12.sp, lineHeight = 21.sp),
    bodySmall = TextStyle(fontFamily = CairoFamily, fontSize = 12.sp, lineHeight = 20.sp),
    labelLarge = TextStyle(fontFamily = CairoFamily, fontSize = 13.sp, lineHeight = 20.sp, fontWeight = FontWeight.Bold),
    labelMedium = TextStyle(fontFamily = CairoFamily, fontSize = 12.sp, lineHeight = 18.sp),
    labelSmall = TextStyle(fontFamily = CairoFamily, fontSize = 11.sp, lineHeight = 17.sp)
)

@Composable
fun AwraqiTheme(content: @Composable () -> Unit) {
    val night = when (ThemeMode) {
        1 -> false
        2 -> true
        else -> isSystemInDarkTheme()
    }
    nightNow = night
    MaterialTheme(
        colorScheme = if (night) darkColorScheme(
            primary = Teal, onPrimary = OnTeal,
            secondary = Gold, onSecondary = Ink,
            background = Cream, onBackground = Ink,
            surface = CardBg, onSurface = Ink,
            surfaceVariant = CardBg, onSurfaceVariant = Ink,
            outline = CardBorder
        ) else lightColorScheme(
            primary = Teal, onPrimary = OnTeal,
            secondary = Gold, onSecondary = Ink,
            background = Cream, onBackground = Ink,
            surface = CardBg, onSurface = Ink,
            surfaceVariant = CardBg, onSurfaceVariant = Ink,
            outline = CardBorder
        ),
        typography = AwraqiTypography,
        content = {
            CompositionLocalProvider(
                LocalTextStyle provides TextStyle(fontFamily = CairoFamily, fontSize = 14.sp, lineHeight = 24.sp),
                content = content
            )
        }
    )
}
