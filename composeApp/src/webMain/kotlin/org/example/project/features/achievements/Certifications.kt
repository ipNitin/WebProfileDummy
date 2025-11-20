package org.example.project.features.achievements

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme.typography
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.example.project.components.QuickInfo
import org.example.project.components.ShellIcon
import org.example.project.config.LayoutConfig
import org.example.project.models.Certificate
import org.example.project.models.Project
import org.example.project.models.certificates
import org.example.project.theme.textColor
import org.example.project.theme.textColorTeal
import org.example.project.models.Section
import org.example.project.theme.accentBg
import org.example.project.theme.cardFrame
import org.example.project.theme.cardTextSubtitle
import org.example.project.theme.cardTextTitle
import org.example.project.theme.textBg
import org.example.project.theme.whiteIcon
import org.jetbrains.compose.resources.painterResource

@Composable
fun CertsConsole(
    layoutConfig: LayoutConfig,
    onSelect: (index: Int) -> Unit,
    currentSection: Section
) {
    LazyColumn(Modifier.fillMaxWidth()) {
        item {
            Row(Modifier.fillMaxWidth().padding(vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically){
                ShellIcon(
                    currentSection.label,
                    goHome = {onSelect(0)},
                    scale = layoutConfig.fontScale,
                    maxPathWidth = layoutConfig.maxWidth
                )
            }
        }
        item {
            FlowRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                horizontalArrangement = Arrangement.spacedBy(20.dp),
                verticalArrangement = Arrangement.spacedBy(15.dp)
            ) {
                for (certificate in certificates){
                    CertCard(certificate, layoutConfig){}
                }
            }
        }
    }
}


//@Composable
//fun CertCar(certificate: Certificate){
//    Card (Modifier
//        .heightIn(min= 220.dp, max=250.dp)
//        .aspectRatio(1.4f),
//        border = BorderStroke(2.dp, cardFrame),
//        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
//        colors = CardDefaults.cardColors(containerColor = Color.Transparent)
//    ){
//        Column (Modifier.padding(start = 3.dp, end = 5.dp).fillMaxSize().padding(8.dp),
//            verticalArrangement = Arrangement.Top,
//            horizontalAlignment = Alignment.CenterHorizontally){
//
//
//            CardInfo(certificate.title)
//            CardInfo("Event",certificate.event)
//            CardInfo("Duration",certificate.duration)
//            CardInfo("Organization",certificate.organization)
//            CardInfo("Issue Date",certificate.issueDate)
//            if(certificate.link != null) CardInfo("Expiary Date",certificate.link)
//            CardInfo("Scope",certificate.scope)
//      }
//    }
//}

@Composable
private fun CardInfo( heading: String, content: String? =null){
    if(content == null){
        Row (Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center){
            Text(heading, color = cardTextTitle,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 8.dp))
        }
    }else{
        Row (Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Start){
            Text("$heading: ", color = Color(textColorTeal),
                modifier = Modifier.padding(bottom = 3.dp).weight(.3f))
            if(heading == "Scope"){
                Text(content, color = Color(textColor),
                    modifier = Modifier.padding(bottom = 3.dp).weight(.8f),
                    textAlign = TextAlign.Right,
                    style = typography.bodyMedium
                )
            }else{
                Text(content, color = Color(textColor),
                    modifier = Modifier.padding(bottom = 3.dp).weight(.6f),
                    textAlign = TextAlign.Right,
                    style = typography.titleMedium,
                    fontWeight = FontWeight.Bold
                    )
            }


        }

    }
}

@Composable
fun CertCard(
    certificate: Certificate,
    layoutConfig: LayoutConfig,
    onClick: () -> Unit
) {
    val (width,height) = if(layoutConfig.forcedSpace) layoutConfig.sideBarWidth*2.5f to 150.dp else layoutConfig.maxWidth*.95f to 130.dp
    Card(
        modifier = Modifier
            .width(width)
            .height(height)
            .clickable { onClick() },
        shape = RoundedCornerShape(20.dp),
        border = BorderStroke(2.dp, accentBg),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent)
    ) {
        Column(Modifier.fillMaxSize().padding(10.dp)) {
            Row (
                Modifier.fillMaxWidth().weight(7f),
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.Center
            ){
                Column(
                    Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.Start
                ){
                    Text(
                        text = certificate.title,
                        color = cardTextTitle,
                        style = typography.titleLarge,
                        fontSize = typography.titleLarge.fontSize*layoutConfig.fontScale
                    )
                    QuickInfo(
                        body= "-by ${ certificate.organization }",
                        fontScale = layoutConfig.fontScale,
                        weight = FontWeight.SemiBold,
                        style = typography.titleMedium
                    )
                    QuickInfo(
                        body = certificate.scope,
                        fontScale = layoutConfig.fontScale,
                        style = typography.bodySmall
                    )
//                    Text(
//                        text = certificate.organization,
//                        color = cardTextSubtitle,
//                        style = typography.titleMedium,
//                        fontWeight = FontWeight.Normal,
//                        fontSize = typography.titleMedium.fontSize*layoutConfig.fontScale,
//                        lineHeight = 16.sp,
//                        maxLines = 1
//                    )
//                    Text(
//                        text = certificate.scope,
//                        color = cardTextSubtitle,
//                        style = typography.titleSmall,
//                        fontSize = typography.titleSmall.fontSize*layoutConfig.fontScale,
//                        lineHeight = 16.sp
//                    )
                }
            }

            Row (
                Modifier.fillMaxWidth().weight(3f),
                verticalAlignment = Alignment.Bottom,
                horizontalArrangement = Arrangement.Start
            ){
                Row(
                    Modifier.padding(horizontal = 5.dp).fillMaxHeight().weight(1f),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            certificate.eventOrCourse,
                            style = typography.titleMedium,
                            fontSize = typography.titleMedium.fontSize*layoutConfig.fontScale
                        )
                        Text(
                            certificate.type,
                            style = typography.titleSmall,
                            fontSize = typography.titleSmall.fontSize*layoutConfig.fontScale,
                            modifier = Modifier
                                .background(Color(textBg),RoundedCornerShape(5.dp))
                                .padding(horizontal = 8.dp)
                        )
                    }
                    Column (
                        horizontalAlignment = Alignment.CenterHorizontally
                    ){
                        Text(
                            "Issue Date",
                            style = typography.titleMedium,
                            fontSize = typography.titleMedium.fontSize*layoutConfig.fontScale
                        )
                        Text(
                            certificate.issueDate,
                            style = typography.titleSmall,
                            fontSize = typography.titleSmall.fontSize*layoutConfig.fontScale,
                            modifier = Modifier.background(Color(textBg),RoundedCornerShape(5.dp))
                                .padding(horizontal = 8.dp)
                        )

                    }
                    Column (
                        horizontalAlignment = Alignment.CenterHorizontally
                    ){
                        Text(
                            "Duration",
                            style = typography.titleMedium,
                            fontSize = typography.titleMedium.fontSize*layoutConfig.fontScale
                        )
                        Text(
                            certificate.duration,
                            style = typography.titleSmall,
                            fontSize = typography.titleSmall.fontSize*layoutConfig.fontScale,
                            modifier = Modifier.background(Color(textBg),RoundedCornerShape(5.dp))
                                .padding(horizontal = 8.dp)
                        )

                    }
                }
            }
        }
    }
}
