package org.example.project.features.terms

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme.typography
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import org.example.project.config.LayoutConfig
import org.example.project.theme.textColor
import org.example.project.theme.textColorTeal
import org.example.project.models.termTitle
import org.example.project.models.terms

@Composable
fun TermsConsole(layoutConfig: LayoutConfig) {

    Column (Modifier.fillMaxSize().padding(horizontal = 10.dp)){
        Box(Modifier.fillMaxWidth()
            .height(30.dp),
            Alignment.Center){
            Text("--- ${termTitle} ---",
                style = typography.titleLarge,
                fontSize = typography.titleLarge.fontSize * layoutConfig.fontScale,
                color = Color(textColor)
            )
        }

        Spacer(Modifier.height(15.dp))

        val scrollState = rememberScrollState()

        Column (Modifier.fillMaxSize().verticalScroll(scrollState)){
            for(term in terms){
                Row {
//                    Spacer(Modifier.weight(.3f))
                    otherInfoTerms("${term.title}:",term.terms, fontScale = layoutConfig.fontScale)
                }
            }
        }

    }
}

@Composable
private fun otherInfoTerms(heading: String?, body: List<String>,fontScale: Float = 1.0f) {
    Column {
        // Heading
        Text(
            "$heading",
            style = typography.titleMedium,
            fontSize = typography.titleMedium.fontSize * fontScale,
            fontWeight = FontWeight.SemiBold,
            color = Color(textColorTeal)
        )

        // Loop body lines
        body.forEach { line ->
            if (line.isNotBlank()) {
                Row(modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        ">",
                        color = Color(textColor),
                        style = typography.bodyLarge,
                        fontSize = typography.bodyLarge.fontSize * fontScale,
                        fontWeight = FontWeight.Normal,
                        modifier = Modifier.padding(end = 15.dp, start = 28.dp)
                    )
                    Text(
                        line,
                        color = Color(textColor),
                        style = typography.bodyMedium,
                        fontSize = typography.bodyMedium.fontSize * fontScale,
                        fontWeight = FontWeight.Thin,
                        modifier = Modifier.weight(1f)
                            .padding(end=20.dp),
                        textAlign = TextAlign.Justify
                    )
                }
                Spacer(Modifier.height(5.dp))
            }
        }
    }
}