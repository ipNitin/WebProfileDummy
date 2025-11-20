package org.example.project.theme

import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.sp
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.Font
import org.jetbrains.compose.resources.preloadFont
import webprofilenextgen.composeapp.generated.resources.JetBrainsMono_Bold
import webprofilenextgen.composeapp.generated.resources.JetBrainsMono_BoldItalic
import webprofilenextgen.composeapp.generated.resources.JetBrainsMono_ExtraBold
import webprofilenextgen.composeapp.generated.resources.JetBrainsMono_ExtraLight
import webprofilenextgen.composeapp.generated.resources.JetBrainsMono_Italic
import webprofilenextgen.composeapp.generated.resources.JetBrainsMono_Light
import webprofilenextgen.composeapp.generated.resources.JetBrainsMono_Medium
import webprofilenextgen.composeapp.generated.resources.JetBrainsMono_MediumItalic
import webprofilenextgen.composeapp.generated.resources.JetBrainsMono_Regular
import webprofilenextgen.composeapp.generated.resources.JetBrainsMono_SemiBold
import webprofilenextgen.composeapp.generated.resources.JetBrainsMono_SemiBoldItalic
import webprofilenextgen.composeapp.generated.resources.JetBrainsMono_Thin
import webprofilenextgen.composeapp.generated.resources.JetBrainsMono_ThinItalic
import webprofilenextgen.composeapp.generated.resources.Res


// ---------------- Terminal Typography ----------------

@OptIn(ExperimentalResourceApi::class)
@Composable
fun TerminalTypography(): Typography{
    val jetBrainsMonoFonts = listOf(
        Res.font.JetBrainsMono_Thin,
        Res.font.JetBrainsMono_Italic,
        Res.font.JetBrainsMono_Light,
        Res.font.JetBrainsMono_Regular,
        Res.font.JetBrainsMono_Medium,
        Res.font.JetBrainsMono_SemiBold,
        Res.font.JetBrainsMono_ExtraLight
    )
    jetBrainsMonoFonts.forEach { preloadFont(it)}

    val mono = FontFamily(
        Font(Res.font.JetBrainsMono_Thin, weight = FontWeight.Thin),
        Font(Res.font.JetBrainsMono_ThinItalic, weight = FontWeight.Thin, style = FontStyle.Italic),

        Font(Res.font.JetBrainsMono_ExtraLight, weight = FontWeight.ExtraLight),
        Font(Res.font.JetBrainsMono_ExtraLight, weight = FontWeight.ExtraLight, style = FontStyle.Italic),

        Font(Res.font.JetBrainsMono_Light, weight = FontWeight.Light),
        Font(Res.font.JetBrainsMono_Light, weight = FontWeight.Light, style = FontStyle.Italic),

        Font(Res.font.JetBrainsMono_Regular, weight = FontWeight.Normal),
        Font(Res.font.JetBrainsMono_Italic, weight = FontWeight.Normal, style = FontStyle.Italic),

        Font(Res.font.JetBrainsMono_Medium, weight = FontWeight.Medium),
        Font(Res.font.JetBrainsMono_MediumItalic, weight = FontWeight.Medium, style = FontStyle.Italic),

        Font(Res.font.JetBrainsMono_SemiBold, weight = FontWeight.SemiBold),
        Font(Res.font.JetBrainsMono_SemiBoldItalic, weight = FontWeight.SemiBold, style = FontStyle.Italic),

        Font(Res.font.JetBrainsMono_Bold, weight = FontWeight.Bold),
        Font(Res.font.JetBrainsMono_BoldItalic, weight = FontWeight.Bold, style = FontStyle.Italic),

        Font(Res.font.JetBrainsMono_ExtraBold, weight = FontWeight.ExtraBold),
        Font(Res.font.JetBrainsMono_ExtraBold, weight = FontWeight.ExtraBold, style = FontStyle.Italic),
    )

    return Typography(
        displayLarge  = TextStyle(fontFamily = mono, fontSize = 22.sp, fontWeight = FontWeight.Normal, letterSpacing = 5.sp), //header name
        displayMedium = TextStyle(fontFamily = mono, fontSize = 20.sp, fontWeight = FontWeight.SemiBold, letterSpacing = 0.sp),
        displaySmall  = TextStyle(fontFamily = mono, fontSize = 14.sp, fontWeight = FontWeight.Light, letterSpacing = 0.sp), //header title

        headlineLarge = TextStyle(fontFamily = mono, fontSize = 18.sp, fontWeight = FontWeight.Bold),
        headlineMedium= TextStyle(fontFamily = mono, fontSize = 16.sp, fontWeight = FontWeight.Normal),
        headlineSmall = TextStyle(fontFamily = mono, fontSize = 15.sp, fontWeight = FontWeight.Bold), // side nave buttons,

        titleLarge    = TextStyle(fontFamily = mono, fontSize = 16.sp, fontWeight = FontWeight.Medium),
        titleMedium   = TextStyle(fontFamily = mono, fontSize = 14.sp, fontWeight = FontWeight.Normal), //ZshPAth
        titleSmall    = TextStyle(fontFamily = mono, fontSize = 14.sp, fontWeight = FontWeight.Light),

        bodyLarge     = TextStyle(fontFamily = mono, fontSize = 16.sp, fontWeight = FontWeight.ExtraLight, letterSpacing = 0.sp), // body normal text
        bodyMedium    = TextStyle(fontFamily = mono, fontSize = 14.sp, fontWeight = FontWeight.Light),
        bodySmall     = TextStyle(fontFamily = mono, fontSize = 12.sp, fontWeight = FontWeight.Light),

        labelLarge    = TextStyle(fontFamily = mono, fontSize = 13.sp, fontWeight = FontWeight.Medium),
        labelMedium   = TextStyle(fontFamily = mono, fontSize = 12.sp, fontWeight = FontWeight.Normal),
        labelSmall    = TextStyle(fontFamily = mono, fontSize = 12.sp, fontWeight = FontWeight.Light) //Stacked Button
    )
}

// ---------------------- Styles Annotation ----------------------
val TitleStyle = SpanStyle(
    fontWeight = FontWeight.Medium,
    fontSize = 16.sp,
    color = Color(0xFF6D17A6)
)

val ItalicStyle = SpanStyle(
    fontStyle = FontStyle.Italic,
    fontWeight = FontWeight.Light,
    fontSize = 15.sp,
    color = Color(0xFFEEEACF)
)

val TagBackgroundStyle = SpanStyle(
    fontWeight = FontWeight.Medium,
    fontStyle = FontStyle.Italic,
    fontSize = 13.sp,
    color = Color(0xFFECECEC),
    background = Color(textBg)
)

val LinkStyle = SpanStyle(
    fontWeight = FontWeight.Medium,
    fontSize = 14.sp,
    color = Color(0xFF0F8C80),
    textDecoration = TextDecoration.Underline
)

val HighlightStyle = SpanStyle(
    fontWeight = FontWeight.Medium,
    fontSize = 14.sp,
    color = Color(0xFFEEEACF)
)

