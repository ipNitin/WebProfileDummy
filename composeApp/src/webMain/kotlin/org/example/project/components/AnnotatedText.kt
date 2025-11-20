package org.example.project.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.InlineTextContent
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp




@Composable
fun AnnotatedInfo(
    annotatedText: AnnotatedString,
    scale: Float,
    modifier: Modifier = Modifier,
    inlineContent: Map<String, InlineTextContent> = emptyMap() // <--- new optional param
) {
    val baseStyle = LocalTextStyle.current
    val scaledStyle = baseStyle.copy(
        fontSize = if (baseStyle.fontSize != TextUnit.Unspecified)
            baseStyle.fontSize * scale
        else
            baseStyle.fontSize
    )

    // You can still construct InlineTextContent elsewhere and pass it in.
    Text(
        text = annotatedText,
        style = scaledStyle,
        textAlign = TextAlign.Justify,
        inlineContent = inlineContent, // <--- forward it here
        modifier = modifier
    )
}

@Composable
fun AnnotatedInfo(
    annotatedList: List<AnnotatedString>,
    scale: Float,
    modifier: Modifier = Modifier,
    verticalArrangement: Arrangement.Vertical = Arrangement.spacedBy(5.dp),
    horizontalAlignment: Alignment.Horizontal = Alignment.Start,
    inlineContent: Map<String, InlineTextContent> = emptyMap()
) {
    val baseStyle = LocalTextStyle.current
    val scaledStyle = baseStyle.copy(
        fontSize = if (baseStyle.fontSize != TextUnit.Unspecified)
            baseStyle.fontSize * scale
        else
            baseStyle.fontSize
    )

    Column(
        modifier = modifier,
        verticalArrangement = verticalArrangement,
        horizontalAlignment = horizontalAlignment
    ) {
        if (annotatedList.isEmpty()) return@Column

        val lastIndex = annotatedList.lastIndex
        for ((idx, annotatedText) in annotatedList.withIndex()) {
            val contentForThis = if (idx == lastIndex) inlineContent else emptyMap()
            Text(
                text = annotatedText,
                style = scaledStyle,
                textAlign = TextAlign.Justify,
                inlineContent = contentForThis,
                modifier = Modifier.padding(vertical = 5.dp)
            )
        }
    }
}

