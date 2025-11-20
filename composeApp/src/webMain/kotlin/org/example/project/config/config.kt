package org.example.project.config

import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.material3.MaterialTheme.typography
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import org.example.project.AppMode
import org.example.project.LocalEffectiveAppMode
import org.example.project.components.measureTextDp
import org.example.project.models.Section

data class LayoutConfig(
    val headerFooterScale: Float = 1.2f,
    val maxWidth: Dp,
    val maxHeight: Dp,
    val fontScale: Float,
    val forcedSpace: Boolean,
    val sideBarWidth: Dp = 200.dp,
    val stackedButtonWidth: Dp = 70.dp,
    val educationSpacer: Dp,
    val skillSpacer: Dp,
    val workDSpacer: Dp,
    val aboutSpacer: Dp,
    val ecaSpacer: Dp

)

/**
 * Previously only returned width — now returns both width & height (max constraints).
 * Keeps the same name so existing calls remain valid.
 */
@Composable
fun BoxWithWidth(onWidthAvailable: (Dp, Dp) -> Unit) {
    BoxWithConstraints {
        onWidthAvailable(maxWidth, maxHeight)
    }
}

@Composable
fun setModeConfig(): LayoutConfig {
    val appMode by LocalEffectiveAppMode.current

    var boxWidth by remember { mutableStateOf(0.dp) }
    var boxHeight by remember { mutableStateOf(0.dp) }

    // capture both width and height available to the parent container
    BoxWithWidth { width, height ->
        boxWidth = width
        boxHeight = height
    }

    val sideBarWidth = measureTextDp(
        "Certifications",
        style = typography.headlineSmall
    ) + 50.dp
    val stackedButtonWidth = measureTextDp(
        "DigiLife India",
        style = typography.labelSmall
    ) + 10.dp
    val educationSpacer = measureTextDp(
        "University",
        typography.bodyLarge,
        FontWeight.Bold
    )
    val skillSpacer = measureTextDp(
        "Programming Languages",
        typography.bodyLarge,
//        FontWeight.Bold
    )
    val aboutSpacer = measureTextDp(
        "Key Skills",
        style = typography.bodyLarge,
        fontWeight = FontWeight.Bold
    )
    val workDSpacer = measureTextDp(
        "Sponsored By",
        style = typography.bodyLarge,
        fontWeight = FontWeight.Bold
    )
    val ecaSpacer = measureTextDp(
        "Position",
        typography.bodyLarge,
        FontWeight.Bold
    )

    val modeConfig = when (appMode) {
        AppMode.PHONE -> LayoutConfig(
            headerFooterScale = 1.0f,
            maxWidth = boxWidth,
            maxHeight = boxHeight,
            fontScale = 0.85f,
            forcedSpace = false,
            stackedButtonWidth = stackedButtonWidth,
            aboutSpacer = aboutSpacer*.85f,
            workDSpacer = workDSpacer*.85f,
            skillSpacer = skillSpacer*.85f,
            ecaSpacer = ecaSpacer*.85f,
            educationSpacer = educationSpacer*.85f
        )

        else -> LayoutConfig(
            maxWidth = boxWidth,
            maxHeight = boxHeight,
            fontScale = 1.0f,
            forcedSpace = true,
            sideBarWidth = sideBarWidth,
            aboutSpacer = aboutSpacer,
            workDSpacer = workDSpacer,
            skillSpacer = skillSpacer,
            ecaSpacer = ecaSpacer,
            educationSpacer = educationSpacer
        )
    }

    return modeConfig
}


// Sections that should show the extra menu / right panel
val RIGHT_PANEL_SECTIONS = listOf(
    Section.Work
)
