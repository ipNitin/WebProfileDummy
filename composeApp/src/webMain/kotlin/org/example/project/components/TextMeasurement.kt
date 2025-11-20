package org.example.project.components

import androidx.compose.material3.MaterialTheme.typography
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.unit.Dp
import org.example.project.theme.TerminalTypography

@Composable
fun measureTextDp(
    text: String,
    style: TextStyle = typography.titleMedium,
    fontWeight: FontWeight? = null,
    fontScale: Float = 1.0f
): Dp{
    val density = LocalDensity.current
    val measurer = rememberTextMeasurer()

    // merge style overrides (if specified)
    val finalStyle = style.copy(
        fontSize = style.fontSize*fontScale,
        fontWeight = fontWeight ?: style.fontWeight
    )

    val layoutResult = measurer.measure(
        text = AnnotatedString(text),
        style = finalStyle
    )

    val widthDp = with(density) { layoutResult.size.width.toDp() }
//    val heightDp = with(density) { layoutResult.size.height.toDp() }

    return widthDp
}
