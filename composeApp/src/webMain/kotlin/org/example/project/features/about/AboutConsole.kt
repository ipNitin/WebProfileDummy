package org.example.project.features.about

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme.typography
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.ui.tooling.preview.Preview
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import org.example.project.components.AccordionBody
import org.example.project.components.AnnotatedInfo
import org.example.project.components.QuickInfo
import org.example.project.components.ShellIcon
import org.example.project.components.openLink
import org.example.project.models.aboutData
import org.example.project.config.LayoutConfig
import org.example.project.features.ContactScreen
import org.example.project.features.terms.TermsConsole
import org.example.project.models.Section
import org.example.project.models.contacts
import org.example.project.theme.textColorTeal
import org.jetbrains.compose.resources.painterResource
import webprofilenextgen.composeapp.generated.resources.Res
import webprofilenextgen.composeapp.generated.resources.nitin
import webprofilenextgen.composeapp.generated.resources.quickContact
import webprofilenextgen.composeapp.generated.resources.terms




@OptIn(ExperimentalMaterial3Api::class)
@Preview
@Composable
fun AboutConsole(
    layoutConfig: LayoutConfig,
    onSelect: (index: Int) -> Unit,
    currentSection: Section
    ) {
    val formSheetState = rememberModalBottomSheetState(
        skipPartiallyExpanded = layoutConfig.forcedSpace, // allow partial state if you want
        confirmValueChange = { true }
    )
    val termSheetState = rememberModalBottomSheetState(
        skipPartiallyExpanded = false, // allow partial state if you want
        confirmValueChange = { true }
    )
    var showTerms by remember { mutableStateOf(false)}
    var showForm by remember {mutableStateOf(false)}
    var expanded by remember { mutableStateOf(layoutConfig.forcedSpace)}
    Column(modifier = Modifier
        .fillMaxSize()
    ){
        val width = layoutConfig.aboutSpacer
        LazyColumn(Modifier.fillMaxWidth()) {

            item {
                Row(Modifier.fillMaxWidth().padding(vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically){
                    ShellIcon(
                        currentSection.label,
                        path = "Hello!",
                        goHome = {onSelect(0)},
                        scale = layoutConfig.fontScale
                    )
                }
            } // zshPathViewHello

            //Quick Summary
            item {
                val density = LocalDensity.current
                var columnHeight by remember { mutableStateOf(200.dp) }
                val qInfoAlignment = Alignment.CenterStart
                Row(modifier= Modifier
                    .fillMaxWidth(),
                    horizontalArrangement = Arrangement.Start,
                    verticalAlignment = Alignment.Bottom
                ){
                    if(layoutConfig.forcedSpace){
                        Box(modifier= Modifier
                            .height(columnHeight)
                            .padding(end = 20.dp)
                            .aspectRatio(.8f),
                            contentAlignment = Alignment.Center
                        ){
                            Image(painterResource(Res.drawable.nitin),null, modifier = Modifier.fillMaxSize())
                        }
                    }
                    Column (
                        modifier = Modifier.onGloballyPositioned { coordinates ->
                            val heightPx = coordinates.size.height
                            columnHeight = with(density){heightPx.toDp()}
                        },
                        verticalArrangement = Arrangement.spacedBy(5.dp)
                    ){

                        AnnotatedInfo(
                            aboutData.annotatedQuote,
                            layoutConfig.fontScale
                        )

                        QuickInfo(
                            "Key Skills",
                            aboutData.skills,
                            layoutConfig.fontScale,
                            modifier = Modifier
                                .width(width),
                            contentAlignment = qInfoAlignment
                        )
                        QuickInfo(
                            "Languages",
                            aboutData.languages,
                            layoutConfig.fontScale,
                            modifier = Modifier.width(width),
                            contentAlignment = qInfoAlignment
                        )
                        for(contact in contacts){
                            if(contact.link == null) {
                                QuickInfo(
                                    contact.key,
                                    contact.value,
                                    layoutConfig.fontScale,
                                    modifier = Modifier.width(width),
                                    contentAlignment = qInfoAlignment
                                )
                            }
                        }
                        QuickInfo(
                            "Location",
                            aboutData.location,
                            layoutConfig.fontScale,
                            modifier = Modifier.width(width),
                            contentAlignment = qInfoAlignment
                        )
                        LazyRow(
                            modifier = Modifier.padding(top = 5.dp),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ){
//                            Row(Modifier.width(width)){}
                            for (contact in contacts){
                                if(contact.link != null){
                                    item {
                                        Box(
                                            Modifier
                                                .height(60.dp*layoutConfig.fontScale)
                                                .clickable{openLink(contact.link)},
                                            contentAlignment = Alignment.Center
                                        ){
                                            Column(
                                                Modifier.fillMaxSize(),
                                                horizontalAlignment = Alignment.CenterHorizontally,
                                                verticalArrangement = Arrangement.Center
                                            ) {
                                                Icon(
                                                    painterResource(contact.icon),
                                                    contentDescription = contact.value,
                                                    Modifier.size(35.dp* layoutConfig.fontScale).padding(bottom = 3.dp),
                                                    tint = Color(textColorTeal)
                                                )
                                                Text(
                                                    contact.value,
                                                    style = typography.labelSmall,
                                                    fontWeight = FontWeight.ExtraLight,
                                                    fontSize = typography.labelSmall.fontSize*layoutConfig.fontScale
                                                )
                                            }
                                        }
                                    }
                                }

                            }
                            item {
                                Box(
                                    Modifier
                                        .height(60.dp*layoutConfig.fontScale)
//                                        .width(80.dp*layoutConfig.fontScale)
                                        .clickable{showForm = true},
                                    contentAlignment = Alignment.Center
                                ){
                                    Column(
                                        Modifier.fillMaxSize(),
                                        horizontalAlignment = Alignment.CenterHorizontally,
                                        verticalArrangement = Arrangement.Center
                                    ) {
                                        Icon(
                                            painterResource(Res.drawable.quickContact),
                                            contentDescription = "Drop Quick Message Below",
                                            Modifier.size(35.dp* layoutConfig.fontScale).padding(bottom = 3.dp),
                                            tint = Color(textColorTeal)
                                        )
                                        Text(
                                            "Leave Message",
                                            style = typography.labelSmall,
                                            fontWeight = FontWeight.ExtraLight,
                                            fontSize = typography.labelSmall.fontSize*layoutConfig.fontScale
                                        )
                                    }
                                }

                            }
                            item {
                                Box(
                                    Modifier
                                        .height(60.dp*layoutConfig.fontScale)
//                                        .width(80.dp*layoutConfig.fontScale)
                                        .clickable{showTerms = true},
                                    contentAlignment = Alignment.Center
                                ){
                                    Column(
                                        Modifier.fillMaxSize(),
                                        horizontalAlignment = Alignment.CenterHorizontally,
                                        verticalArrangement = Arrangement.Center
                                    ) {
                                        Icon(
                                            painterResource(Res.drawable.terms),
                                            contentDescription = "Terms & Conditions",
                                            Modifier.size(35.dp* layoutConfig.fontScale).padding(bottom = 3.dp),
                                            tint = Color(textColorTeal)
                                        )
                                        Text(
                                            "Terms",
                                            style = typography.labelSmall,
                                            fontWeight = FontWeight.ExtraLight,
                                            fontSize = typography.labelSmall.fontSize*layoutConfig.fontScale
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            //Bio
            item {
                Row(Modifier.fillMaxWidth().padding(vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically){
                    ShellIcon(
                        currentSection.label,
                        path = "Bio",
                        goHome = {onSelect(0)},
                        scale = layoutConfig.fontScale
                    )
                }
            } // zshPathViewBio
            item {
                AccordionBody(
                    aboutData.annotatedBio,
                    scale = layoutConfig.fontScale,
                    expanded = expanded ,
                    onExpandedChange = { expanded = !expanded}
                )
            }
        }

        val (sheetWidth,sheetHeight) = if(layoutConfig.forcedSpace){
            layoutConfig.maxWidth*.7f to layoutConfig.maxHeight*.6f
        }else {
            layoutConfig.maxWidth to layoutConfig.maxHeight
        }

        if(showForm){

            ModalBottomSheet(
                sheetState = formSheetState,
                onDismissRequest = {showForm = false},
                sheetMaxWidth = sheetWidth
            ){
//                val scrollState = rememberScrollState()
                Column(modifier = Modifier.height(sheetHeight)) {
                    ContactScreen(scale = layoutConfig.fontScale)
                }

            }
        }
        if(showTerms){
            ModalBottomSheet(
                sheetState = termSheetState,
                onDismissRequest = {showTerms = false},
                sheetMaxWidth = sheetWidth
            ){
                TermsConsole(layoutConfig)
            }
        }
    }
}
