package org.example.project.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandHorizontally
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkHorizontally
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.example.project.components.AnimateOnceFromTop
import org.example.project.config.RIGHT_PANEL_SECTIONS
import org.example.project.config.setModeConfig
import org.example.project.models.Project
import org.example.project.models.Section
import org.example.project.ui.centralConsole.BlueprintPanel
import org.example.project.ui.centralConsole.RightPanel
import org.example.project.ui.header.Header
import org.example.project.ui.controls.SideControls

// Layout constants
val OUTER_PADDING = 16.dp
val SPACER_SMALL = 12.dp
const val MAIN_CONTENT_WEIGHT = 0.72f

@Composable
fun LandscapeLayout(
    sections: List<Section>,
    currentIndex: Int,
    onIndexChange: (Int) -> Unit,
    currentSection: Section,
    selectedDetail: Project?,
    onSelectDetail: (Project?) -> Unit
) {
    val layoutConfig = setModeConfig()
    BoxWithConstraints(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Box(
            modifier = Modifier
                .fillMaxSize()
            ,
            contentAlignment = Alignment.Center
        ) {
            Column(modifier = Modifier.fillMaxSize().padding(OUTER_PADDING)) {
                Header(scale = layoutConfig.headerFooterScale)

                Spacer(Modifier.height(SPACER_SMALL))

                Row(modifier = Modifier.weight(1f)) {
                    SideControls(
                        sections = sections,
                        currentIndex = currentIndex,
                        onSelect = { idx -> onIndexChange(idx) },
                        modifier = Modifier.width(layoutConfig.sideBarWidth)
                    )

                    Spacer(Modifier.width(SPACER_SMALL))

                    Row(modifier = Modifier.weight(1f)) {
                        val showRightPanel = currentSection in RIGHT_PANEL_SECTIONS
                        BlueprintPanel(
                            currentSection,
                            onSelect = { idx -> onIndexChange(idx) },
                            selectedDetail = selectedDetail,
                            onSelectDetail = { project -> onSelectDetail(project) },
                            layoutConfig = layoutConfig,
                            modifier = Modifier.weight(MAIN_CONTENT_WEIGHT)
                        )

                        Spacer(Modifier.width(SPACER_SMALL))

                        AnimatedVisibility(
                            visible = showRightPanel,
                            enter = expandHorizontally(
                                expandFrom = Alignment.End
                            ) + fadeIn(),
                            exit = shrinkHorizontally(
                                shrinkTowards = Alignment.End
                            ) + fadeOut()
                        ){
                            RightPanel(
                                currentSection = currentSection,
                                onSelectDetail = { d -> onSelectDetail(d) },
                                modifier = Modifier.width(layoutConfig.sideBarWidth*1.5f)
                            )
                        }
                    }
                }
            }
        }
    }
}