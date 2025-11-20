package org.example.project.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme.typography
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import org.example.project.theme.textBg
import org.example.project.theme.textColor
import org.example.project.theme.textColorTeal

@Composable
fun QuickInfo(
    heading: String? = null,
    body: String,
    fontScale: Float = 1.0f,
    weight: FontWeight = FontWeight.Normal,
    style: TextStyle = typography.bodyLarge,
    link: String? = null,
    preview: String? = null,
    contentAlignment: Alignment = Alignment.CenterEnd,
    modifier: Modifier = Modifier,
    headingColor: Color = Color(textColorTeal),
    bodyColor: Color = Color(textColor)
){
    val annotated = if(preview != null ){
        buildAnnotatedString {
            withStyle(SpanStyle(bodyColor)){append(body)}
            withStyle(SpanStyle(headingColor)){append(preview)}
        }
    }else{
        buildAnnotatedString {
            withStyle(SpanStyle(bodyColor)){append(body)}
        }
    }
    Row (modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Start,
        verticalAlignment = Alignment.Top
    ){
        if(heading != null){
            Box(
                modifier,
                contentAlignment = contentAlignment
            ){
                Text(
                    text = heading,
                    color = headingColor,
                    fontWeight = FontWeight.Light,
                    style = style,
                    fontSize = style.fontSize * fontScale
                )
            }
            Text(
                ":",
                color=bodyColor,
                fontWeight = FontWeight.Light,
                style = style,
                fontSize = style.fontSize * fontScale,
                modifier = Modifier.padding(horizontal = 5.dp)
            )
        }else{
            Box(modifier)
        }

        Row(Modifier.fillMaxWidth()){
            if(link != null){
                Text(
                    annotated,
                    fontWeight = weight,
                    style = style,
                    fontSize = style.fontSize * fontScale,
                    modifier= Modifier
                        .clickable{ openLink(link) }
                )
            }else{
                Text(
                    annotated,
                    fontWeight = weight,
                    style = style,
                    fontSize = style.fontSize * fontScale
                )
            }
        }
    }
}

@Composable
fun QuickInfo(
    heading: String,
    body: List<String>,
    fontScale: Float = 1.0f,
    style: TextStyle = typography.bodyLarge,
    link: String? = null,
    contentAlignment: Alignment = Alignment.CenterEnd,
    modifier: Modifier = Modifier,
    headingColor: Color = Color(textColorTeal),
    bodyColor: Color = Color(textColor)
){
    Row (
        Modifier.fillMaxWidth().padding(vertical = 3.dp),
        horizontalArrangement = Arrangement.Start,
        verticalAlignment = Alignment.Top
    ){
        Box(
            modifier,
            contentAlignment
        ){
            Text(
                text = heading,
                color = headingColor,
                fontWeight = FontWeight.Light,
                style = style,
                fontSize = style.fontSize * fontScale
            )
        }
        Text(
            ":",
            color=bodyColor,
            fontWeight = FontWeight.Light,
            style = style,
            fontSize = style.fontSize * fontScale,
            modifier = Modifier.padding(horizontal = 5.dp)
        )
        FlowRow(
            Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(5.dp),
            verticalArrangement = Arrangement.spacedBy(5.dp)
        ){
            for(part in body){
                Box(modifier= Modifier
                    .padding(end = 5.dp)
                    .background(Color(textBg),
                        shape = RoundedCornerShape(4.dp))
                ){
                    if(link != null){
                        Text(
                            part,
                            color=bodyColor,
                            style = style,
                            fontSize = style.fontSize * fontScale,
                            modifier= Modifier
                                .padding(5.dp)
                                .align(Alignment.CenterStart)
                                .clickable{openLink(link)}
                        )
                    }else{
                        Text(
                            part,
                            color=bodyColor,
                            style = style,
                            fontSize = style.fontSize * fontScale,
                            modifier= Modifier
                                .padding(5.dp)
                                .align(Alignment.CenterStart)
                        )
                    }

                }

            }
        }
    }
}
