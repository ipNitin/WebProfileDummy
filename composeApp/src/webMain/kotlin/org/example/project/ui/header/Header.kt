package org.example.project.ui.header

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.material3.MaterialTheme.typography
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import org.example.project.models.APP_NAME
import org.example.project.models.TAGLINE
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import org.example.project.components.openLink
import org.example.project.models.resumeLink
import org.example.project.theme.whiteIcon
import org.jetbrains.compose.resources.painterResource
import webprofilenextgen.composeapp.generated.resources.Res
import webprofilenextgen.composeapp.generated.resources.nitin
import webprofilenextgen.composeapp.generated.resources.resume

@Composable
fun Header( name: String = APP_NAME, tagline: String = TAGLINE, scale: Float = 1.0f) {
    Row(
        modifier = Modifier.fillMaxWidth().height((50 * scale).dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .fillMaxHeight()
                    .padding(start = 5.dp, top = 5.dp, bottom = 5.dp)
                    .aspectRatio(.75f),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painterResource(Res.drawable.nitin),
                    "Nitin Pandey",
                    Modifier.fillMaxSize().clip(RoundedCornerShape(7.dp))
                )
            }

            Spacer(Modifier.width(8.dp))
            Column (verticalArrangement = Arrangement.spacedBy(0.dp, Alignment.CenterVertically)){

                Text(text = name, style = typography.displayLarge, color = MaterialTheme.colorScheme.onSurface, fontWeight = FontWeight.SemiBold)
                Text(text = tagline, style = typography.displaySmall, color = Color(0xFF9aa4b2))
            }
            Row(
                Modifier.padding(horizontal = 5.dp).weight(1f),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.End
            ){
                Image(
                    painterResource(Res.drawable.resume),
                    contentDescription = "Download Resume",
                    modifier = Modifier
                        .height(35.dp*scale)
                        .clickable{ openLink(resumeLink) },
                    colorFilter = whiteIcon
                )
            }
        }
    }
}