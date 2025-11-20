package org.example.project.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme.typography
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import org.example.project.theme.ShellUiColors
import org.example.project.theme.whiteIcon
import org.example.project.theme.textColorTeal

@Composable
fun ShellIcon(
    name: String,
    path: String? = null,
    goHome: () -> Unit,
    onclick: () -> Unit = {},
    scale: Float = 1f,
    maxPathWidth: Dp = 140.dp
) {
    val measuredWidth = if (path != null)
        measureTextDp("~/$path", typography.titleMedium, fontWeight = FontWeight.Bold)
    else 0.dp

    var displayText = path
    var displayWidth: Dp = measuredWidth

    // ✅ Only apply trimming logic when scale != 1f
    if (path != null && measuredWidth > maxPathWidth && scale != 1f) {
        val parts = path.trim().split("\\s+".toRegex())
        val candidates = listOfNotNull(
            if (parts.size >= 2) parts.take(2).joinToString(" ") + " . . ." else null,
            if (parts.isNotEmpty()) parts.take(1).joinToString(" ") + " . . ." else null,
            if (parts.isNotEmpty()) parts.first().take(1) + " . . ." else null
        )

        for (candidate in candidates) {
            val width = measureTextDp("~/$candidate", typography.titleMedium, fontWeight = FontWeight.Bold)
            if (width <= maxPathWidth) {
                displayText = candidate
                displayWidth = width
                break
            }
        }

        if (displayText == path) {
            displayText = candidates.last()
            displayWidth = maxPathWidth
        }
    }

    val scaledAddWidth = displayWidth * scale

    Row(
        modifier = Modifier
            .width((120.dp * scale) + scaledAddWidth)
            .height(25.dp * scale)
            .background(
                color = Color(textColorTeal),
                shape = RoundedCornerShape(
                    topEnd = 12.dp * scale,
                    bottomEnd = 12.dp * scale
                )
            ),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // left stripe 1
        Box(
            modifier = Modifier
                .width(20.dp * scale)
                .fillMaxHeight()
                .background(ShellUiColors.leftStripe1)
        )

        // left stripe 2
        Box(
            modifier = Modifier
                .width(20.dp * scale)
                .fillMaxHeight()
                .background(ShellUiColors.leftStripe2)
        )

        // home square
        Box(
            modifier = Modifier
                .width(25.dp * scale)
                .fillMaxHeight()
                .background(ShellUiColors.leftCenterBg)
                .clickable { goHome() },
            contentAlignment = Alignment.Center
        ) {
            SvgIcon("home", modifier = Modifier.size(22.dp * scale), whiteIcon)
        }

        // right combined area
        Box(
            modifier = Modifier
                .fillMaxHeight()
                .background(
                    color = ShellUiColors.rightBg,
                    shape = RoundedCornerShape(
                        topEnd = 12.dp * scale,
                        bottomEnd = 12.dp * scale
                    )
                )
                .clickable { onclick() },
            contentAlignment = Alignment.Center
        ) {
            Row(
                modifier = Modifier.fillMaxHeight(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                // left icon inside purple
                Box(
                    modifier = Modifier
                        .width(35.dp * scale)
                        .fillMaxHeight(),
                    contentAlignment = Alignment.Center
                ) {
                    SvgIcon(name, modifier = Modifier.size(18.dp * scale), whiteIcon)
                }

                // "~" if no path
                if (path == null) {
                    Box(
                        modifier = Modifier
                            .width(20.dp * scale)
                            .fillMaxHeight(),
                        contentAlignment = Alignment.CenterStart
                    ) {
                        Text(
                            "~",
                            style = typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            fontSize = typography.titleMedium.fontSize * scale
                        )
                    }
                }
            }
        }

        // path display box
        if (displayText != null) {
            Box(
                modifier = Modifier
                    .fillMaxHeight()
                    .width(scaledAddWidth + (20.dp * scale))
                    .background(
                        color = Color(textColorTeal),
                        shape = RoundedCornerShape(
                            topEnd = 12.dp * scale,
                            bottomEnd = 12.dp * scale
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    "~/$displayText",
                    style = typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    fontSize = typography.titleMedium.fontSize * scale
                )
            }
        }
    }
}
