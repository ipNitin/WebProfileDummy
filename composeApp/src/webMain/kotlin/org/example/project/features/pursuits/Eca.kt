package org.example.project.features.pursuits

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.MaterialTheme.typography
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import org.example.project.components.AnnotatedInfo
import org.example.project.components.QuickInfo
import org.example.project.components.ShellIcon
import org.example.project.config.LayoutConfig
import org.example.project.models.eca
import org.example.project.models.Section
import org.example.project.theme.textColorTeal

@Composable
fun HobbiesConsole(
    layoutConfig: LayoutConfig,
    onSelect: (index: Int) -> Unit,
    currentSection: Section
) {

    val width = layoutConfig.ecaSpacer
    LazyColumn(Modifier.fillMaxWidth()) {
        for((activityType,roles) in eca){
            item {
                Row(Modifier.fillMaxWidth().padding(vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically){
                    ShellIcon(
                        currentSection.label,
                        path = activityType,
                        goHome = {onSelect(0)},
                        scale = layoutConfig.fontScale,
                        maxPathWidth = layoutConfig.maxWidth
                    )
                }
            }
            for(role in roles){
                item {
                    Row(Modifier.fillMaxWidth()) {
                        if (layoutConfig.forcedSpace){
                            Row(Modifier.width(width)){}
                        }
                        Column (
                            Modifier.weight(1f).padding(bottom = 8.dp),
                            verticalArrangement = Arrangement.spacedBy(0.dp),
                            horizontalAlignment = Alignment.Start
                        ){
                            QuickInfo(
                                body = role.hobby,
                                fontScale = layoutConfig.fontScale,
                                style = typography.headlineLarge,
                                bodyColor = Color(textColorTeal)
                            )
                            Row {
                                AnnotatedInfo(
                                    annotatedText = role.annotatedDesc,
                                    scale = layoutConfig.fontScale
                                )
                            }

                        }
                        if (layoutConfig.forcedSpace){
                            Row(Modifier.width(width)){}
                        }
                    }
                }
            }
//            val title = if (activityType == "Position of Responsibility") "Position" else "Hobby"
//            for(role in roles){
//                item {
//                    Row(Modifier.fillMaxWidth()) {
//                        if (layoutConfig.forcedSpace){
//                            Row(Modifier.width(width)){}
//                        }
//                        Column (
//                            Modifier.weight(1f).padding(bottom = 8.dp),
//                            verticalArrangement = Arrangement.spacedBy(5.dp),
//                            horizontalAlignment = Alignment.Start
//                        ){
//                            QuickInfo(
//                                title,
//                                role.hobby,
//                                fontScale = layoutConfig.fontScale,
//                                modifier = Modifier.width(width)
//                            )
//                            Row {
//                                Row(Modifier.width(width + 14.dp)){}
//                                AnnotatedInfo(
//                                    annotatedText = role.annotatedDesc,
//                                    scale = layoutConfig.fontScale
//                                )
//                            }
//
//                        }
//                        if (layoutConfig.forcedSpace){
//                            Row(Modifier.width(width)){}
//                        }
//                    }
//                }
//            }
        }
    }

}

