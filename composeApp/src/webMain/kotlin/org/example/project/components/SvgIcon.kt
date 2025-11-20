package org.example.project.components

import androidx.compose.foundation.Image
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import org.jetbrains.compose.resources.DrawableResource
import webprofilenextgen.composeapp.generated.resources.internship
import webprofilenextgen.composeapp.generated.resources.Res
import webprofilenextgen.composeapp.generated.resources.certificate
import webprofilenextgen.composeapp.generated.resources.contact
import webprofilenextgen.composeapp.generated.resources.hobbie
import webprofilenextgen.composeapp.generated.resources.home
import webprofilenextgen.composeapp.generated.resources.person
import webprofilenextgen.composeapp.generated.resources.private_
import webprofilenextgen.composeapp.generated.resources.skills
import webprofilenextgen.composeapp.generated.resources.terms
import androidx.compose.ui.graphics.ColorFilter
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.Resource
import org.jetbrains.compose.resources.painterResource
import webprofilenextgen.composeapp.generated.resources.download
import webprofilenextgen.composeapp.generated.resources.menu
import webprofilenextgen.composeapp.generated.resources.next
import webprofilenextgen.composeapp.generated.resources.nitin
import webprofilenextgen.composeapp.generated.resources.tildi
import webprofilenextgen.composeapp.generated.resources.phoneDesktop
import webprofilenextgen.composeapp.generated.resources.previous


@OptIn(ExperimentalResourceApi::class)
@Composable
fun SvgIcon(name: String, modifier: Modifier = Modifier,cF: ColorFilter? = null  ) {
    // normalize key once
    val key = name.trim()

    // map keys -> generated Res.drawable entries (use the exact generated names)
    val svgMap: Map<String, Resource> = mapOf(
        "About" to Res.drawable.person,         // or Res.drawable.person if you prefer
        "Contact" to Res.drawable.contact,
        "Skills" to Res.drawable.skills,
        "Private" to Res.drawable.private_,   // note: generated name had underscore
        "Experience" to Res.drawable.internship,
        "Terms of Use" to Res.drawable.terms,
        "Internships" to Res.drawable.internship,
        "Achievements" to Res.drawable.certificate,
        "Pursuits" to Res.drawable.hobbie,
        "download" to Res.drawable.download,
        "tildi" to Res.drawable.tildi,
        "nitin" to Res.drawable.nitin,
        "Next" to Res.drawable.next,
        "Previous" to Res.drawable.previous,
        "Menu" to Res.drawable.menu,
        "ToggleView" to Res.drawable.phoneDesktop
    )

    val res = svgMap[key] ?: Res.drawable.home

    Image(
        painter = painterResource(res as DrawableResource),
        contentDescription = name,
        modifier = modifier,
        colorFilter = cF
    )
}