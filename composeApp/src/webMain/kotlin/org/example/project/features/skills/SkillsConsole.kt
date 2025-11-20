package org.example.project.features.skills

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.example.project.components.QuickInfo
import org.example.project.components.ShellIcon
import org.example.project.config.LayoutConfig
import org.example.project.models.Section
import org.example.project.models.skills


@Composable
fun SkillsConsole(
    layoutConfig: LayoutConfig,
    onSelect: (index: Int) -> Unit,
    currentSection: Section
) {
    val width = layoutConfig.skillSpacer
    LazyColumn (
        Modifier.fillMaxWidth()
    ){
        for((skillType,skillSet) in skills ){
            item {
                Row(Modifier.fillMaxWidth().padding(vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically){
                    ShellIcon(
                        currentSection.label,
                        path = skillType,
                        goHome = {onSelect(0)},
                        scale = layoutConfig.fontScale
                    )
                }
            }
            item {
                Row (Modifier.fillMaxWidth()){
                    if (layoutConfig.forcedSpace){
                        Row(Modifier.width(width)){}
                    }
                    Column (
                        Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(5.dp),
                        horizontalAlignment = Alignment.Start
                    ){
                        for (skill in skillSet){
                            QuickInfo(
                                skill.key,
                                skill.values,
                                fontScale = layoutConfig.fontScale,
                                modifier = Modifier.width(width)
                            )
                        }
                    }
                }
            }
        }
    }
}


