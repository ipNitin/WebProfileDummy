package org.example.project.ui.controls

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.example.project.components.LabeledIconButton
import org.example.project.models.Section

@Composable
fun SideControls(
    sections: List<Section>,
    currentIndex: Int,
    onSelect: (index: Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.width(180.dp).fillMaxHeight(), verticalArrangement = Arrangement.Bottom) {

        sections.forEachIndexed { index, section ->
            val active = (index == currentIndex)
            LabeledIconButton(label = section.label, active = active, onClick = { onSelect(index) })
            Spacer(Modifier.height(8.dp))
        }
    }
}
