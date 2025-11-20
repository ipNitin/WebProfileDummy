package org.example.project.components



import androidx.compose.animation.*
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier




@OptIn(ExperimentalAnimationApi::class)
@Composable
fun Accordion(
    collapsedContent: @Composable () -> Unit,
    expandedContent: @Composable () -> Unit,
    expanded: Boolean = false,
    modifier: Modifier = Modifier,
    onExpandedChange: ((Boolean) -> Unit)? = null
) {
    var expanded by rememberSaveable { mutableStateOf(expanded) }
    Row(
        modifier
            .fillMaxWidth()
            .clickable {
                expanded = !expanded
                onExpandedChange?.invoke(expanded)
            }
    ){
        AnimatedContent(
            targetState = expanded,
            label = "AccordionContent"
        ) { isExpanded ->
            Column(modifier = Modifier.fillMaxWidth()) {
                if (isExpanded) {
                    Row(modifier = Modifier.fillMaxWidth()) {
                        expandedContent()
                    }
                }else{
                    Row (modifier = Modifier.fillMaxWidth()){
                        collapsedContent()
                    }
                }
            }
        }
    }
}