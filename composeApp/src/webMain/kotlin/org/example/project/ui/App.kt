package org.example.project.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.material3.MaterialTheme.typography
import androidx.compose.runtime.*
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.key.*
import org.example.project.models.Project
import org.example.project.models.Section
import org.example.project.theme.TerminalTheme
import org.example.project.theme.TerminalTypography
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.preloadFont
import org.jetbrains.compose.ui.tooling.preview.Preview
import webprofilenextgen.composeapp.generated.resources.JetBrainsMono_Regular
import webprofilenextgen.composeapp.generated.resources.Res

@Preview
@OptIn(ExperimentalComposeUiApi::class, ExperimentalResourceApi::class)
@Composable
fun AppUI(isLandscape: Boolean) {

    // Shared UI state
    var currentIndex by remember { mutableStateOf(0) }
    val sections = Section.all
    val currentSection = sections.getOrNull(currentIndex) ?: Section.About
    var selectedDetail by remember { mutableStateOf<Project?>(null) }

    // keyboard handling
    val keyModifier = Modifier.onPreviewKeyEvent { keyEvent ->
        if (keyEvent.type == KeyEventType.KeyDown) {
            when (keyEvent.key) {
                Key.DirectionLeft -> {
                    if (currentIndex > 0) currentIndex--
                    true
                }
                Key.DirectionRight -> {
                    if (currentIndex < sections.lastIndex) currentIndex++
                    true
                }
                Key.Escape -> {
                    selectedDetail = null
                    true
                }
                else -> false
            }
        } else false
    }

    TerminalTheme(typography = typography){
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .then(keyModifier),
            color = MaterialTheme.colorScheme.background
        ) {
            if (isLandscape) {
               LandscapeLayout(
                    sections = sections,
                    currentIndex = currentIndex,
                    onIndexChange = { idx ->
                        selectedDetail = null
                        currentIndex = idx
                    },
                    currentSection = currentSection,
                    selectedDetail = selectedDetail,
                    onSelectDetail = { p -> selectedDetail = p }
                )
            } else {
                PortraitLayout(
                    sections = sections,
                    currentIndex = currentIndex,
                    onIndexChange = { idx ->
                        if (idx in sections.indices) {
                            currentIndex = idx
                            selectedDetail = null
                        }
                    },
                    currentSection = currentSection,
                    selectedDetail = selectedDetail,
                    onSelectDetail = { p -> selectedDetail = p }
                )
            }
        }
    }
}



