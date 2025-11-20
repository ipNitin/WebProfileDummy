package org.example.project.ui.centralConsole


import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import org.example.project.models.Project
import org.example.project.models.RPList
import org.example.project.models.Section
import org.example.project.models.rightPanelAbout
import org.example.project.models.rightPanelCertificate
import org.example.project.models.rightPanelEducation
import org.example.project.models.rightPanelHobbies
import org.example.project.models.rightPanelProject
import org.example.project.models.rightPanelSkills
import org.example.project.theme.cardFrame
import org.example.project.theme.cardTextSubtitle


@Composable
fun RightPanel(
    currentSection: Section,
    onSelectDetail: (Project) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxHeight()) {
        val section = currentSection.label
        Card (
            modifier = Modifier.fillMaxWidth().height(40.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF071018))){
            Box(Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center){
                Text(
                    "All Projects",//section,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }
        }

        Spacer(Modifier.height(8.dp))

        val scrollState = rememberScrollState()
        Column (Modifier.verticalScroll(scrollState)){
            if(section == "Experience"){
                for(content in infoList(currentSection)){

                    Card(colors = CardDefaults.cardColors(containerColor = Color(0xFF071018))) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            if(content.heading != null){
                                Text(
                                    content.heading,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = cardFrame
                                )

                            }

                            Spacer(Modifier.height(8.dp))

                            for (project in content.projectList!!) {
                                Row(modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { onSelectDetail(project) }
                                    .padding(vertical = 8.dp)
                                ) {
                                    Column{
                                        Text(project.title, color = Color.White)
                                        Text(project.subtitle, color = cardTextSubtitle,
                                            style = MaterialTheme.typography.bodySmall)
                                    }
                                }
                            }
                        }
                    }
                    Spacer(Modifier.height(12.dp))
                }

            }
        }

    }
}

private fun infoList(currentSection: Section): List<RPList>{
    return when(currentSection){
        is Section.About -> rightPanelAbout
        is Section.Skills -> rightPanelSkills
        is Section.Achievements -> rightPanelEducation
        is Section.Work -> rightPanelProject
        is Section.Hobbies -> rightPanelHobbies
        is Section.Certifications -> rightPanelCertificate
    }
}


