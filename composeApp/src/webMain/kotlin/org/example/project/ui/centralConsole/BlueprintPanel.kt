package org.example.project.ui.centralConsole

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import org.example.project.config.LayoutConfig
import org.example.project.models.Project
import org.example.project.models.Section
import org.example.project.features.about.AboutConsole
import org.example.project.features.achievements.CertsConsole
import org.example.project.features.achievements.EducationConsole
import org.example.project.features.pursuits.HobbiesConsole
import org.example.project.features.experience.ProjectsConsole
import org.example.project.features.skills.SkillsConsole
import org.example.project.models.projects
import org.example.project.features.experience.WorkDetailsPhone
import org.jetbrains.compose.ui.tooling.preview.Preview


@Preview
@Composable
fun BlueprintPanel(
    currentSection: Section,
    onSelect: (index: Int) -> Unit,
    selectedDetail: Project?,
    onSelectDetail: (Project?) -> Unit,
    layoutConfig: LayoutConfig,
    modifier: Modifier = Modifier
) {
    val glass = Brush.verticalGradient(listOf(Color(0xAA0B0A12), Color(0x88070B10)))
    Surface(
        modifier = modifier,
        color = Color.Transparent,
        shape = RoundedCornerShape(10.dp),
        shadowElevation = 6.dp
    ){
        Column(
            modifier = Modifier
            .fillMaxSize()
            .background(glass, shape = RoundedCornerShape(10.dp))
            .padding(horizontal = 10.dp)
        ) {
            Box(modifier = Modifier.fillMaxSize()) {

                if (selectedDetail != null) {
                    WorkDetailsPhone(
                        project = selectedDetail,
                        onSelect= onSelect,
                        onSelectDetail = onSelectDetail,
                        layoutConfig = layoutConfig
                    )
                } else {
                    // Console-style content (beautified markdown-like)
                    when (currentSection) {
                        is Section.About -> AboutConsole(layoutConfig, onSelect,currentSection)
                        is Section.Skills -> SkillsConsole(layoutConfig,onSelect,currentSection)
                        is Section.Achievements -> EducationConsole(layoutConfig,onSelect,currentSection)
                        is Section.Work -> ProjectsConsole(projectsCatalog = projects, onSelectDetail = onSelectDetail,layoutConfig,onSelect,currentSection)
                        is Section.Hobbies -> HobbiesConsole(layoutConfig,onSelect,currentSection)
                        is Section.Certifications -> CertsConsole(layoutConfig,onSelect,currentSection)
                    }
                }
            }
        }
    }
}



