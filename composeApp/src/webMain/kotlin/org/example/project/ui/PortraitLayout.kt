package org.example.project.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import org.example.project.components.backHandler
import org.example.project.config.setModeConfig
import org.example.project.theme.textBg
import org.example.project.models.Project
import org.example.project.models.Section
import org.example.project.ui.centralConsole.BlueprintPanel
import org.example.project.ui.header.Header
import org.example.project.ui.controls.FooterControl


@Composable
fun PortraitLayout(
    sections: List<Section>,
    currentIndex: Int,
    onIndexChange: (Int) -> Unit,
    currentSection: Section,
    selectedDetail: Project?,
    onSelectDetail: (Project?) -> Unit
) {
    val layoutConfig = setModeConfig()

    val onSelectDetailState = rememberUpdatedState(onSelectDetail)

    // Use the expect/actual API to register platform-specific back handling
    DisposableEffect(selectedDetail) {
        val cleanup = backHandler(enabled = (selectedDetail != null)) {
            // executed on back -> clear selection
            onSelectDetailState.value(null)
        }

        onDispose {
            cleanup?.invoke()
        }
    }


    Column(modifier = Modifier.fillMaxSize()) {
        Row(
            Modifier
                .fillMaxWidth()
                .background(Color(textBg))
        ) {
            Header(scale = layoutConfig.headerFooterScale)
        }

        Row(modifier = Modifier.fillMaxWidth().weight(1f)) {
            BlueprintPanel(
                currentSection,
                onSelect = { idx -> onIndexChange(idx) },
                selectedDetail = selectedDetail,
                layoutConfig = layoutConfig,
                onSelectDetail = { project -> onSelectDetail(project) }
            )
        }
        FooterControl(
            sections = sections,
            currentIndex = currentIndex,
            onSelect = onIndexChange,
            layoutConfig=layoutConfig
        )
    }
}