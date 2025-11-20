package org.example.project

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Density
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import kotlinx.browser.window
import org.example.project.ui.AppUI


fun getDevicePixelRatio(): Float {
    return try {
        // window.devicePixelRatio is the browser's DPR (e.g., 1.0, 1.25, 2.0)
        window.devicePixelRatio.toFloat()
    } catch (t: Throwable) {
        1f
    }
}
// platform-specific DPR provider
//expect fun getDevicePixelRatio(): Float

@Composable
fun DensityAdjustedRoot(
    baselineDpr: Float = 1f,
    minScale: Float = 0.95f,
    maxScale: Float = 1.15f,
    content: @Composable () -> Unit
) {
    val currentDpr = getDevicePixelRatio().coerceAtLeast(0.1f)
    // scale = baseline / currentDpr -> when currentDpr > baseline we shrink; when < we enlarge.
    val scale = (baselineDpr / currentDpr).coerceIn(minScale, maxScale)

    val baseDensity = LocalDensity.current
    val adjusted = Density(
        density = baseDensity.density * scale,
        fontScale = baseDensity.fontScale * scale
    )

    CompositionLocalProvider(LocalDensity provides adjusted) {
        // now dp/sp conversions inside content will follow adjusted density
        content()
    }
}


// MODE enum: AUTO means "decide by aspect ratio", DESKTOP and PHONE force the mode
enum class AppMode { AUTO, DESKTOP, PHONE }

// CompositionLocal to expose the mode state to children so toggle button can access it
val LocalAppMode = compositionLocalOf<MutableState<AppMode>> {
    error("LocalAppMode not provided")
}

// read-only effective mode (children can read the resolved mode)
val LocalEffectiveAppMode = compositionLocalOf<State<AppMode>> {
    // fallback state (shouldn't be used in practice if provided by AppRoot)
    mutableStateOf(AppMode.DESKTOP)
}


@Composable
fun AppRoot(
    baselineDpr: Float = 1f,
    minScale: Float = 0.95f,
    maxScale: Float = 1.15f,
) {
    val modeState = rememberSaveable { mutableStateOf(AppMode.AUTO) }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val w = maxWidth
        val h = maxHeight
        val isLandscape = remember(w, h) { w > h }

        // derivedStateOf -> updates when modeState.value or isLandscape changes
        val effectiveModeState: State<AppMode> = remember(modeState, isLandscape) {
            derivedStateOf {
                when (modeState.value) {
                    AppMode.AUTO -> if (isLandscape) AppMode.DESKTOP else AppMode.PHONE
                    else -> modeState.value
                }
            }
        }

        // provide both override (mutable) and resolved (read-only State)
        CompositionLocalProvider(
            LocalAppMode provides modeState,
            LocalEffectiveAppMode provides effectiveModeState,
        ) {
            // inside CompositionLocalProvider { ... }
            DensityAdjustedRoot(baselineDpr = baselineDpr, minScale = minScale, maxScale = maxScale) {
                val isDesktop = effectiveModeState.value == AppMode.DESKTOP
                AppUI(isLandscape = isDesktop)
            }

        }
    }
}
