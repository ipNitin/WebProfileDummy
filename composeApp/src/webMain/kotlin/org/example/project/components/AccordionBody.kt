package org.example.project.components

import androidx.compose.animation.*
import androidx.compose.animation.core.EaseIn
import androidx.compose.animation.core.EaseOut
import androidx.compose.animation.core.tween
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.InlineTextContent
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.Alignment
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.Placeholder
import androidx.compose.ui.text.PlaceholderVerticalAlign
import androidx.compose.ui.text.TextStyle
import org.example.project.theme.textColorTeal
import kotlin.math.roundToInt

// ---------------- Styles & constants ----------------
private val InlineToggleStyle = SpanStyle(
    fontWeight = FontWeight.Medium,
    fontSize = 14.sp,
    color = Color(textColorTeal),
    textDecoration = TextDecoration.Underline
)


private const val TOGGLE_ANNOTATION_TAG = "TOGGLE"

@OptIn(ExperimentalAnimationApi::class)
@Composable
fun AccordionBody(
    body: List<AnnotatedString>,
    tag: Pair<String, String> = "[More]" to "[Less]",
    expanded: Boolean = false,
    modifier: Modifier = Modifier,
    onExpandedChange: ((Boolean) -> Unit)? = null,
    scale: Float = 1f
) {
    fun requestToggle() = onExpandedChange?.invoke(!expanded)

    val firstParagraph = body.getOrNull(0)
    val restParagraphs = if (body.size <= 1) emptyList() else body.drop(1)

    val baseStyle = LocalTextStyle.current
    val effectiveFontSize = baseStyle.fontSize * scale

    Column(modifier = modifier.fillMaxWidth()) {

        // ---------- Always show first paragraph ----------
        if (firstParagraph != null) {
            // Only add inline content when collapsed
            val inlineContentForFirst =
                if (!expanded) {
                    mapOf(
                        "toggle" to InlineTextContent(
                            placeholder = Placeholder(
                                width = effectiveFontSize*tag.first.length,
                                height = effectiveFontSize,
                                placeholderVerticalAlign = PlaceholderVerticalAlign.TextCenter
                            )
                        ) {
                            Text(
                                text = tag.first,
                                style = TextStyle(
                                    fontSize = if (InlineToggleStyle.fontSize != TextUnit.Unspecified)
                                        InlineToggleStyle.fontSize * scale
                                    else effectiveFontSize,
                                    fontWeight = InlineToggleStyle.fontWeight,
                                    textDecoration = InlineToggleStyle.textDecoration,
                                    color = InlineToggleStyle.color
                                ),
                                modifier = Modifier
                                    .clickable { requestToggle() }
                                    .semantics { role = Role.Button }
                            )
                        }
                    )
                } else emptyMap()

            AnnotatedInfo(
                annotatedText = firstParagraph,
                scale = scale,
                inlineContent = inlineContentForFirst,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp)
            )
        }

        // ---------- Expanded content ----------
        AnimatedVisibility(
            visible = expanded,
            enter = expandVertically(expandFrom = Alignment.Top) +
                    fadeIn(animationSpec = tween((220 * (2 - scale).roundToInt()), easing = EaseIn)),
            exit = shrinkVertically(
                shrinkTowards = Alignment.Top,
                animationSpec = tween(durationMillis = (270 * (2 - scale).roundToInt()), easing = EaseOut)
            ) + fadeOut(animationSpec = tween((270 * (2 - scale).roundToInt()), easing = EaseOut))
        ) {
            if (restParagraphs.isNotEmpty()) {
                // Inline content for [Less]
                val inlineContentForExpanded = mapOf(
                    "toggle" to InlineTextContent(
                        placeholder = Placeholder(
                            width = effectiveFontSize*tag.first.length,
                            height = effectiveFontSize,
                            placeholderVerticalAlign = PlaceholderVerticalAlign.TextCenter
                        )
                    ) {
                        Text(
                            text = tag.second,
                            style = TextStyle(
                                fontSize = if (InlineToggleStyle.fontSize != TextUnit.Unspecified)
                                    InlineToggleStyle.fontSize * scale
                                else effectiveFontSize,
                                fontWeight = InlineToggleStyle.fontWeight,
                                textDecoration = InlineToggleStyle.textDecoration,
                                color = InlineToggleStyle.color
                            ),
                            modifier = Modifier
                                .clickable { requestToggle() }
                                .semantics { role = Role.Button }
                        )
                    }
                )

                AnnotatedInfo(
                    annotatedList = restParagraphs,
                    scale = scale,
                    inlineContent = inlineContentForExpanded,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 6.dp)
                )
            }
        }
    }
}




