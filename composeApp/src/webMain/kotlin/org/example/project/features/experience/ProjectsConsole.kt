package org.example.project.features.experience



import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import org.example.project.components.SvgIcon
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme.typography
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.input.pointer.stylusHoverIcon
import androidx.compose.ui.unit.sp
import org.example.project.components.AnnotatedInfo
import org.example.project.components.ShellIcon
import org.example.project.config.LayoutConfig
import org.example.project.models.Project
import org.example.project.models.Section
import org.example.project.theme.accentBg
import org.example.project.theme.cardFrame
import org.example.project.theme.cardTextSubtitle
import org.example.project.theme.cardTextTitle
import org.example.project.theme.textBg
import org.example.project.theme.whiteIcon
import org.jetbrains.compose.resources.painterResource


@Composable
fun ProjectsConsole(
    projectsCatalog: List<Pair<String, List<Project>>>,
    onSelectDetail: (Project?) -> Unit,
    layoutConfig: LayoutConfig,
    onSelect: (index: Int) -> Unit,
    currentSection: Section
) {
    LazyColumn (Modifier.fillMaxWidth()){
        for((projectType,projects) in projectsCatalog){
            item {
                Row(Modifier.fillMaxWidth().padding(vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically){
                    ShellIcon(
                        currentSection.label,
                        path = projectType,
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
                        .padding(vertical = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(20.dp),
                    verticalArrangement = Arrangement.spacedBy(15.dp)) {
                    for (project in projects) {
                        ProjectCard(project,layoutConfig){onSelectDetail(project)}
                    }
                }
            }
        }
    }
}
@Composable
private fun ProjectCard(
    project: Project,
    layoutConfig: LayoutConfig,
    onClick: () -> Unit
) {
    val (width,height) = if(layoutConfig.forcedSpace) layoutConfig.sideBarWidth*2.1f to 140.dp else layoutConfig.maxWidth*.95f to 120.dp
    Card(
        modifier = Modifier
            .width(width)
            .height(height)
            .clickable { onClick() },
        shape = RoundedCornerShape(20.dp),
        border = BorderStroke(2.dp, accentBg),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent)
    ) {
        Column(Modifier.fillMaxSize().padding(10.dp)) {
            Row (
                Modifier.fillMaxWidth().weight(7f),
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.Center
            ){
                Column(
                    Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.Start
                ){
                    Text(
                        text = project.title,
                        color = cardTextTitle,
                        style = typography.titleLarge,
                        fontSize = typography.titleLarge.fontSize*layoutConfig.fontScale
                    )
                    Text(
                        text = project.subtitle,
                        color = cardTextSubtitle,
                        style = typography.titleSmall,
                        fontSize = typography.titleSmall.fontSize*layoutConfig.fontScale,
                        lineHeight = 16.sp,
                        maxLines = 2
                    )
                }
            }

            Row (
                Modifier.fillMaxWidth().weight(3f),
                verticalAlignment = Alignment.Bottom,
                horizontalArrangement = Arrangement.Start
            ){
                Box(
                    Modifier.background(Color(textBg),shape = CircleShape).fillMaxHeight().aspectRatio(1f),
                    contentAlignment = Alignment.Center
                ) {

                    Image(
                        painter = painterResource(project.icon),
                        contentDescription = null,
                        colorFilter = whiteIcon,
                        modifier = Modifier.size(17.dp)
                    )
                }
                Row(
                    Modifier.padding(horizontal = 5.dp).fillMaxHeight().weight(1f),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            "Domain",
                            style = typography.titleMedium,
                            fontSize = typography.titleMedium.fontSize*layoutConfig.fontScale
                        )
                        Text(
                            project.domain,
                            style = typography.titleSmall,
                            fontSize = typography.titleSmall.fontSize*layoutConfig.fontScale,
                            modifier = Modifier
                                .background(Color(textBg),RoundedCornerShape(5.dp))
                                .padding(horizontal = 8.dp)
                        )
                    }
                    Column (
                        horizontalAlignment = Alignment.CenterHorizontally
                    ){
                        Text(
                            "Duration",
                            style = typography.titleMedium,
                            fontSize = typography.titleMedium.fontSize*layoutConfig.fontScale
                        )
                        Text(
                            project.duration,
                            style = typography.titleSmall,
                            fontSize = typography.titleSmall.fontSize*layoutConfig.fontScale,
                            modifier = Modifier.background(Color(textBg),RoundedCornerShape(5.dp))
                                .padding(horizontal = 8.dp)
                        )

                    }
                }
            }
        }
    }
}

