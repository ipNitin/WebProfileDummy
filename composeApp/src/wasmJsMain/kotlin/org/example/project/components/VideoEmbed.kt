package org.example.project.components


import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.Box
import kotlinx.browser.window
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource


@Composable
actual fun VideoEmbed(videoUrl: String, thumbnail: DrawableResource, title: String) {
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



//import org.w3c.dom.HTMLDivElement
//import kotlin.random.Random

////opens a popup window
//@Composable
//actual fun VideoEmbed(videoUrl: String, thumbnail: DrawableResource, title: String) {
//    // videoUrl is the YouTube video ID (e.g., "dQw4w9WgXcQ")
//    val idSuffix = Random.nextInt(1_000_000, 9_999_999)
//
//    Box(
//        modifier = Modifier
//            .fillMaxSize()
//            .clickable {
//                val embedUrl = "https://www.youtube-nocookie.com/embed/$videoUrl?autoplay=1"
//
//                // Find approximate parent bounding box (optional anchoring)
//                val parentDiv = document.createElement("div") as HTMLDivElement
//                document.body?.appendChild(parentDiv)
//                val rect = parentDiv.getBoundingClientRect()
//
//                // Popup window parameters
//                val popupWidth = 960
//                val popupHeight = 540
//                val popupLeft = rect.left + (rect.width / 2) - (popupWidth / 2)
//                val popupTop = rect.top + window.screenY + 100  // offset below the parent
//
//                val features = buildString {
//                    append("width=$popupWidth,height=$popupHeight,")
//                    append("left=${popupLeft.toInt()},top=${popupTop.toInt()},")
//                    append("resizable=yes,scrollbars=no,status=no")
//                }
//
//                // Open popup
//                val popup = window.open(embedUrl, "yt_popup_$idSuffix", features)
//
//                // optional: fallback if popup blocked
//                if (popup == null) {
//                    // Popup blocked — open in a new tab instead
//                    window.open("https://www.youtube.com/watch?v=$videoUrl", "_blank")
//                } else {
//                    // optional: focus the popup
//                    popup.focus()
//                }
//            }
//    )
//}



//audio working video is not being shown
//@Composable
//actual fun VideoEmbed(videoUrl: String, thumbnail: DrawableResource, title: String) {
//    // keep signature stable; we will still render a Compose Image (thumbnail param unused for actual YT thumbnail)
//    val painter = painterResource(thumbnail)
//    val idSuffix = remember { Random.nextInt(1_000_000, 9_999_999) }
//
//    Box(modifier = Modifier.fillMaxSize()) {
//        // Show the thumbnail image from your resources (signature-compatible)
//        Box(
//            Modifier
//                .fillMaxSize()
//                .clickable{
//                    // when clicked, create an overlay in the DOM (W3C APIs only)
//                    val videoId = "__MMsp1dVGM"
//                    val embedUrl = "https://www.youtube-nocookie.com/embed/$videoId?autoplay=1"
//
//                    // create unique ids to avoid collisions
//                    val overlayId = "yt-overlay-$idSuffix"
//                    val iframeId = "yt-iframe-$idSuffix"
//                    val closeId = "yt-close-$idSuffix"
//
//                    // If overlay already exists, do nothing
//                    if (document.getElementById(overlayId) != null) return@clickable
//
//                    // overlay: full screen container
//                    val overlay = document.createElement("div") as HTMLDivElement
//                    overlay.id = overlayId
//                    overlay.style.position = "fixed"
//                    overlay.style.left = "0"
//                    overlay.style.top = "0"
//                    overlay.style.width = "100vw"
//                    overlay.style.height = "100vh"
//                    overlay.style.display = "flex"
//                    overlay.style.alignItems = "center"
//                    overlay.style.justifyContent = "center"
//                    overlay.style.backgroundColor = "rgba(0,0,0,0.85)"
//                    overlay.style.zIndex = "2147483647" // high z-index to ensure on top
//                    overlay.style.padding = "1rem"
//                    overlay.style.boxSizing = "border-box"
//
//                    // inner container for aspect ratio 16:9
//                    val inner = document.createElement("div") as HTMLDivElement
//                    inner.style.position = "relative"
//                    inner.style.width = "min(1200px, 90vw)"
////                    inner.style.aspectRatio = "16/9"
//                    inner.style.boxShadow = "0 8px 30px rgba(0,0,0,0.6)"
//                    inner.style.borderRadius = "8px"
////                    inner.style.overflow = "hidden"
//                    inner.style.backgroundColor = "#000"
//
//                    // iframe element
//                    val iframe = document.createElement("iframe") as HTMLIFrameElement
//                    iframe.id = iframeId
//                    iframe.src = embedUrl
//                    iframe.title = title
//                    iframe.setAttribute("frameborder", "0")
//                    iframe.setAttribute(
//                        "allow",
//                        "accelerometer; autoplay; clipboard-write; encrypted-media; gyroscope; picture-in-picture; web-share"
//                    )
//                    iframe.setAttribute("allowfullscreen", "true")
//                    iframe.style.width = "100%"
//                    iframe.style.height = "100%"
//                    iframe.style.border = "0"
//                    iframe.style.display = "block"
//
//                    // close button
//                    val closeBtn = document.createElement("button") as HTMLButtonElement
//                    closeBtn.id = closeId
//                    closeBtn.textContent = "✕"
//                    closeBtn.style.position = "fixed"
//                    closeBtn.style.right = "1rem"
//                    closeBtn.style.top = "1rem"
//                    closeBtn.style.width = "40px"
//                    closeBtn.style.height = "40px"
//                    closeBtn.style.background = "rgba(0,0,0,0.6)"
//                    closeBtn.style.color = "#fff"
//                    closeBtn.style.border = "none"
//                    closeBtn.style.borderRadius = "20px"
//                    closeBtn.style.fontSize = "18px"
//                    closeBtn.style.cursor = "pointer"
//                    closeBtn.style.zIndex = "2147483648"
//
//                    // append children
//                    inner.appendChild(iframe)
//                    overlay.appendChild(inner)
//                    document.body?.appendChild(overlay)
//                    document.body?.appendChild(closeBtn)
//
//                    // closure to remove overlay and close button
//                    fun removeOverlay() {
//                        // stop playback by removing iframe src first (helps with some browsers)
//                        val frame = document.getElementById(iframeId) as? HTMLIFrameElement
//                        frame?.src = "about:blank"
//
//                        document.getElementById(overlayId)?.let { it.parentNode?.removeChild(it) }
//                        document.getElementById(closeId)?.let { it.parentNode?.removeChild(it) }
//                    }
//
//                    // click on overlay background -> close (but not clicks inside inner)
//                    overlay.addEventListener("click", { ev ->
//                        val target = ev.target as? Node
//                        if (target == overlay) {
//                            removeOverlay()
//                        }
//                    })
//
//                    // close button click
//                    closeBtn.addEventListener("click", {
//                        removeOverlay()
//                    })
//
//                    // escape key to close
//                    val onKeyDown = { ev: Event ->
//                        val ke = ev as? org.w3c.dom.events.KeyboardEvent
//                        if (ke?.key == "Escape") removeOverlay()
//                    }
//                    document.addEventListener("keydown", onKeyDown)
//                }
//        )
//    }
//}

