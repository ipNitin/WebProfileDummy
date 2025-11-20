package org.example.project.features.experience

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme.typography
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import org.example.project.components.AccordionBody
import org.example.project.components.QuickInfo
import org.example.project.components.ShellIcon
import org.example.project.models.Project
import org.example.project.components.VideoEmbed
import org.example.project.config.LayoutConfig

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WorkDetailsPhone(
    project: Project,
    onSelect: (index: Int) -> Unit,
    onSelectDetail: (Project?) -> Unit,
    layoutConfig: LayoutConfig
) {
    val metricList = if(project.metrics != null){
        buildList {
            for ((metric, value) in project.metrics) {
                add("$metric: $value")
            }
        }
    }else{
        emptyList()
    }
    val width = layoutConfig.workDSpacer
    val fontScale = layoutConfig.fontScale
    var isExpandedPS by remember { mutableStateOf(false)}
    var isExpandedAbs by remember { mutableStateOf(false) }
    var showSummary by remember { mutableStateOf(true) }
    val detailSheetState = rememberModalBottomSheetState(
        skipPartiallyExpanded = false,
        confirmValueChange = {true}
    )


    Column(
        Modifier.fillMaxSize()
    ) {
        Row (Modifier.padding(vertical = 5.dp)){
            ShellIcon(
                "Experience",
                project.title,
                {onSelect(0)},
                onclick = {onSelectDetail(null)},
                scale = layoutConfig.fontScale,
                maxPathWidth = layoutConfig.maxWidth
            )
        }

        if(layoutConfig.forcedSpace){
            Row (modifier= Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp)
                .weight(.3f),
                horizontalArrangement = Arrangement.Start,
                verticalAlignment = Alignment.Top
            ){
                Box(Modifier
                    .fillMaxHeight()
                    .aspectRatio(16 / 9f)
                    .padding(horizontal = 10.dp)
//                    .clickable{showVideo = true}
                ){
//                    HTMLVideoPlayer(project.demo, Modifier.fillMaxSize())
                    VideoEmbed(
                        project.demo,
                        project.thumbnail,
                        project.title
                    )
                }
                LazyColumn (Modifier.fillMaxWidth()){
                    item {
                        Column (Modifier.fillMaxWidth().padding(vertical = 8.dp)){
                            QuickInfo(
                                body = project.title,
                                fontScale = layoutConfig.fontScale,
                                style = typography.headlineLarge
                            )
                            QuickInfo(
                                body = project.subtitle,
                                fontScale = layoutConfig.fontScale,
                                style = typography.headlineSmall
                            )
                        }
                    }
                    item {
                        QuickInfo(
                            heading = "Timeline",
                            body = project.duration,
                            fontScale = fontScale,
                            modifier = Modifier.width(width).padding(vertical = 3.dp),
                            contentAlignment = Alignment.CenterStart
                        )
                    }
                    item {
                        QuickInfo(
                            "Sponsored By",
                            project.affiliation,
                            fontScale = fontScale,
                            modifier = Modifier.width(width).padding(vertical = 3.dp),
                            contentAlignment = Alignment.CenterStart
                        )
                    }
                    if (project.organization != null) {
                        item {
                            QuickInfo(
                                "Organization",
                                project.organization,
                                fontScale = fontScale,
                                modifier = Modifier.width(width),
                                contentAlignment = Alignment.CenterStart
                            )
                        }
                    }
                    item {
                        QuickInfo(
                            "Tech Used",
                            project.tech,
                            fontScale = fontScale,
                            modifier = Modifier.width(width),
                            contentAlignment = Alignment.CenterStart
                        )
                    }
                    if (metricList != emptyList<String>()) {
                        item {
                            QuickInfo(
                                "Metrics",
                                metricList,
                                fontScale = fontScale,
                                modifier = Modifier.width(width).padding(vertical = 5.dp),
                                contentAlignment = Alignment.CenterStart
                            )
                        }
                    }
                }
            }
        }else{
            Box(Modifier
                .fillMaxWidth()
                .aspectRatio(2 / 1f)
            ){
                VideoEmbed(project.demo, project.thumbnail, project.title)
//                HTMLVideoPlayer(project.demo, Modifier.fillMaxSize())
            }
        }

        LazyColumn(Modifier.fillMaxWidth().weight(.7f)) {


            if(!layoutConfig.forcedSpace){
                //Heading & Quick Summary
                item {
                    Column (
                        Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp)
                            .clickable{showSummary = true}
                    ){
                        QuickInfo(
                            body = project.title,
                            fontScale = layoutConfig.fontScale,
                            style = typography.headlineLarge
                        )
                        QuickInfo(
                            body = project.subtitle,
                            fontScale = layoutConfig.fontScale,
                            style = typography.headlineSmall,
                            preview = " [More]"
                        )
                    }
                }
            }


            //Problem Statement
            item {
                Row(Modifier.fillMaxWidth().padding(vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically){
                    ShellIcon(
                        "Experience",
                        project.title,
                        {onSelect(0)},
                        onclick = {onSelectDetail(null)},
                        scale = layoutConfig.fontScale
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(
                        "Problem Statement",
                        color = Color.Green,
                        style = typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        fontSize = typography.titleLarge.fontSize * layoutConfig.fontScale
                    )
                }
            }
            item {
                AccordionBody(
                    project.annotatedProblemStatement,
                    "[More]" to "[Less]",
                    scale = layoutConfig.fontScale,
                    expanded = isExpandedPS,
                    onExpandedChange = {isExpandedPS = !isExpandedPS}
                )
            }

            //Abstract
            item {
                Row(Modifier.fillMaxWidth().padding(vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically){
                    ShellIcon(
                        "Experience",
                        project.title,
                        {onSelect(0)},
                        onclick = {onSelectDetail(null)},
                        scale = layoutConfig.fontScale
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(
                        "Abstract",
                        color = Color.Green,
                        style = typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        fontSize = typography.titleLarge.fontSize * layoutConfig.fontScale
                    )
                }
            }
            item {
                AccordionBody(
                    project.annotatedAbstract,
                    "[More]" to "[Less]",
                    scale = layoutConfig.fontScale,
                    expanded = isExpandedAbs,
                    onExpandedChange = {isExpandedAbs = !isExpandedAbs}
                )
            }
        }
        if(!layoutConfig.forcedSpace){
            if(showSummary){
                ModalBottomSheet(
                    sheetState = detailSheetState,
                    onDismissRequest = {showSummary = false},
                ){
                    Column (Modifier.fillMaxWidth().padding(horizontal = 10.dp)){
                        Column (Modifier.fillMaxWidth().padding(vertical = 8.dp)){
                            QuickInfo(
                                body = project.title,
                                fontScale = layoutConfig.fontScale,
                                style = typography.headlineLarge
                            )
                            QuickInfo(
                                body = project.subtitle,
                                fontScale = layoutConfig.fontScale,
                                style = typography.headlineSmall
                            )
                        }
                        QuickInfo(
                            heading = "Timeline",
                            body = project.duration,
                            fontScale = fontScale,
                            modifier = Modifier.width(width).padding(vertical = 3.dp),
                            contentAlignment = Alignment.CenterStart
                        )
                        QuickInfo(
                            "Sponsored By",
                            project.affiliation,
                            fontScale = fontScale,
                            modifier = Modifier.width(width).padding(vertical = 3.dp),
                            contentAlignment = Alignment.CenterStart
                        )
                        if (project.organization != null) {
                            QuickInfo(
                                "Organization",
                                project.organization,
                                fontScale = fontScale,
                                modifier = Modifier.width(width),
                                contentAlignment = Alignment.CenterStart
                            )
                        }
                        QuickInfo(
                            "Tech Used",
                            project.tech,
                            fontScale = fontScale,
                            modifier = Modifier.width(width),
                            contentAlignment = Alignment.CenterStart
                        )

                        if (metricList != emptyList<String>()) {
                            QuickInfo(
                                "Metrics",
                                metricList,
                                fontScale = fontScale,
                                modifier = Modifier.width(width).padding(vertical = 5.dp),
                                contentAlignment = Alignment.CenterStart
                            )
                        }
                    }
                }
            }
        }
    }
}
