package org.example.project.features.achievements

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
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
import org.example.project.components.openLink
import org.example.project.config.LayoutConfig
import org.example.project.models.education
import org.example.project.models.Section
import org.example.project.models.certificates

@Composable
fun EducationConsole(
    layoutConfig: LayoutConfig,
    onSelect: (index: Int) -> Unit,
    currentSection: Section
) {
    val width = layoutConfig.educationSpacer
    val spacer = layoutConfig.skillSpacer
    LazyColumn(Modifier.fillMaxWidth()) {
        //Academics
        for(course in education.reversed()){
            item {
                Row(Modifier.fillMaxWidth().padding(vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically){
                    ShellIcon(
                        currentSection.label,
                        path = "Academics/${course.course}",
                        goHome = {onSelect(0)},
                        scale = layoutConfig.fontScale,
                        maxPathWidth = layoutConfig.maxWidth
                    )
                }
            }
            item {
                Row (Modifier.fillMaxWidth()){
                    if (layoutConfig.forcedSpace){
                        Row(Modifier.width(spacer)){}
                    }
                    Column (
                        Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(5.dp),
                        horizontalAlignment = Alignment.Start
                    ){
                        QuickInfo(
                            "Year",
                            listOf(course.year),
                            fontScale = layoutConfig.fontScale,
                            modifier = Modifier.width(width)
                        )
                        QuickInfo(
                            "Institute",
                            course.institute,
                            fontScale = layoutConfig.fontScale,
                            link = course.instituteSite,
                            modifier = Modifier.width(width)
                        )
                        if(course.board != null){
                            QuickInfo(
                                "Board",
                                course.board,
                                fontScale = layoutConfig.fontScale,
                                link = course.boardSite,
                                modifier = Modifier.width(width)
                            )
                        }
                        if(course.university != null){
                            QuickInfo(
                                "University",
                                course.university,
                                fontScale = layoutConfig.fontScale,
                                link = course.universitySite,
                                modifier = Modifier.width(width)
                            )
                        }
                        QuickInfo(
                            "Address",
                            course.address,
                            fontScale = layoutConfig.fontScale,
                            modifier = Modifier.width(width)
                        )
                    }
                }
            }
        }

        //Certifications
        item {
            Row(Modifier.fillMaxWidth().padding(vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically){
                ShellIcon(
                    currentSection.label,
                    path = "Certifications",
                    goHome = {onSelect(0)},
                    scale = layoutConfig.fontScale,
                    maxPathWidth = layoutConfig.maxWidth
                )
            }
        }
        item {
            FlowRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                horizontalArrangement = Arrangement.spacedBy(20.dp),
                verticalArrangement = Arrangement.spacedBy(15.dp)
            ) {
                for (certificate in certificates){
                    CertCard(certificate, layoutConfig){ if(certificate.link != null)openLink(certificate.link) }
                }
            }
        }
    }
}