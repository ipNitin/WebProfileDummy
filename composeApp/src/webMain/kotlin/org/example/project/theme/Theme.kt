package org.example.project.theme

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.preloadFont
import webprofilenextgen.composeapp.generated.resources.JetBrainsMono_Regular
import webprofilenextgen.composeapp.generated.resources.Res


// ---------------- Terminal Theme Wrapper ----------------
@OptIn(ExperimentalResourceApi::class)
@Composable
fun TerminalTheme(
    colorScheme: ColorScheme = TerminalColors,
    typography: Typography? = null,
    content: @Composable () -> Unit
) {

    MaterialTheme(
        colorScheme = colorScheme,
        typography = TerminalTypography(),
        content = content
    )
}

