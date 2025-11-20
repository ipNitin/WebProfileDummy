package org.example.project.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter

// ---------------- Terminal Color Palette ----------------
val TerminalColors = darkColorScheme(
    background = Color(0xFF1B0128),    // solid dark bg
    surface = Color(0xAA0B0A0D),       // semi-transparent panels
    primary = Color(0xFF7BE281),       // green-ish accent
    onPrimary = Color.Black,
    onSurface = Color(0xFFcfeee0),     // off-white text
    secondary = Color(0xFF9fe5cc),
    onSecondary = Color.Black
)

object ShellUiColors {
    val leftStripe1 = Color(0xFF222225)
    val leftStripe2 = Color(0xFF36363B)
    val leftCenterBg = Color(0xFF606068)
    val rightBg = Color(0xFF7A18B1)
}
const val textColor = 0xDDDFDDE4
const val textColorTeal = 0xF80E918F
const val textBg = 0xBE40097F

val whiteIcon = ColorFilter.tint(Color.White)
val greyIcon = ColorFilter.tint(Color.Gray)
val blueIcon = ColorFilter.tint(Color.Blue)
val redIcon = ColorFilter.tint(Color.Red)

val cardFrame = Color(0xFF6E0A88)
val cardTextTitle = Color(0xFFFFFFFF)
val cardTextSubtitle = Color(0xFF868181)
val accentBg = Color(0xFF2D5559)
