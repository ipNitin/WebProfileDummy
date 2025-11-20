package org.example.project.ui.controls

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme.typography
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import org.example.project.components.LabeledIconButton
import org.example.project.components.measureTextDp
import org.example.project.config.LayoutConfig
import org.example.project.models.Section
import org.example.project.theme.textBg

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FooterControl(
    sections: List<Section>,
    currentIndex: Int,
    onSelect: (index: Int) -> Unit,
    modifier: Modifier = Modifier,
    layoutConfig: LayoutConfig
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(50.dp)
            .background(Color(textBg)),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row (
            Modifier.fillMaxSize().padding(horizontal = 10.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ){
            sections.forEachIndexed { index, section ->
                val active = (index == currentIndex)
                val buttonWidth = measureTextDp(section.label, typography.labelMedium)+10.dp
                LabeledIconButton(
                    label = section.label,
                    active = active,
                    onClick = { onSelect(index) },
                    stackedIcon = true,
                    modifier = Modifier.fillMaxHeight().width(buttonWidth),
                    scale = layoutConfig.fontScale
                )
            }
        }
    }
}

