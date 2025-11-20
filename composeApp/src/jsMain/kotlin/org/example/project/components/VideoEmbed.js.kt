package org.example.project.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import kotlinx.browser.window
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource

@Composable
actual fun VideoEmbed(
    videoUrl: String,
    thumbnail: DrawableResource,
    title: String
) {
    Box(Modifier.fillMaxSize()){
        Image(
            painterResource(thumbnail),
            title,
            modifier = Modifier
                .fillMaxSize()
                .clickable{ window.open(videoUrl,"_blank") }
        )
    }
}



//import androidx.compose.runtime.remember
//import org.w3c.dom.HTMLIFrameElement
//import org.jetbrains.compose.web.attributes.AttrsScope
//import org.jetbrains.compose.web.dom.Div
//import org.jetbrains.compose.web.dom.Iframe
//import org.jetbrains.compose.web.dom.Text
//@Composable
//actual fun VideoEmbed(
//    videoUrl: String,
//    thumbnail: DrawableResource,
//    title: String
//) {
//    val videoId = remember(videoUrl) { extractYouTubeId(videoUrl) ?: "" }
//
//    if (videoId.isEmpty()) {
//        Div { Text("Invalid YouTube URL: $videoUrl") }
//        return
//    }
//
//    Div({
//        style {
//            property("position", "relative")
//            property("width", "100%")
//            property("padding-bottom", "56.25%")
//            property("height", "0")
//            property("overflow", "hidden")
//        }
//    }) {
//        Iframe({
//            setIframeAttributes(this, videoId, title)
//        })
//    }
//}
//
//private fun setIframeAttributes(attrs: AttrsScope<HTMLIFrameElement>, videoId: String, title: String) {
//    val embedUrl = "https://www.youtube.com/embed/$videoId?rel=0&modestbranding=1"
//    attrs.attr("src", embedUrl)
//    attrs.attr("title", title.ifBlank { "YouTube video player" })
//    attrs.attr(
//        "allow",
//        "accelerometer; autoplay; clipboard-write; encrypted-media; gyroscope; picture-in-picture; web-share"
//    )
//    attrs.attr("allowfullscreen", "true")
//    attrs.style {
//        property("position", "absolute")
//        property("top", "0")
//        property("left", "0")
//        property("width", "100%")
//        property("height", "100%")
//        property("border", "0")
//    }
//}

/* same helper as earlier */
//private fun extractYouTubeId(url: String): String? {
//    if (url.isBlank()) return null
//    val trimmed = url.trim()
//    Regex("""(?:https?://)?(?:www\.)?youtu\.be/([A-Za-z0-9_-]{6,})""").find(trimmed)?.let { return it.groupValues[1] }
//    Regex("""[?&]v=([A-Za-z0-9_-]{6,})""").find(trimmed)?.let { return it.groupValues[1] }
//    Regex("""(?:https?://)?(?:www\.)?youtube\.com/embed/([A-Za-z0-9_-]{6,})""").find(trimmed)?.let { return it.groupValues[1] }
//    return Regex("""([A-Za-z0-9_-]{11})""").find(trimmed)?.groupValues?.get(1)
//}



