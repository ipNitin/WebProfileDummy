package org.example.project.components

import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import kotlinx.coroutines.delay

/**
 * Shows content. If it's the first time this composable is composed (per-process/config),
 * it will animate in from top → bottom once. Afterwards it will be visible statically.
 *
 * @param firstLaunchKey optional key to control what "first launch" means (different keys => treated as first launch)
 *                        e.g. screen name or route. If null, defaults to single remembered flag.
 */
@OptIn(ExperimentalAnimationApi::class)
@Composable
fun AnimateOnceFromTop(
    modifier: Modifier = Modifier,
    firstLaunchKey: String? = null,
    animationMillis: Int = 360,
    content: @Composable () -> Unit
) {
    // Remember whether we've shown the animation before.
    // Use rememberSaveable so config changes (rotation) don't re-run the animation.
    // If you pass a key, use it to isolate first-launch per key.
    val rememberedKey = firstLaunchKey ?: "default_animate_once_key"
    // store map of keys -> shown flag
    val shownMap = rememberSaveable { mutableStateMapOf<String, Boolean>() }
    val hasShownBefore = shownMap[rememberedKey] == true

    // visible state controls AnimatedVisibility
    val visible = remember { mutableStateOf(hasShownBefore) }

    // If we haven't shown before, trigger the enter animation once on first composition.
    LaunchedEffect(key1 = rememberedKey, key2 = hasShownBefore) {
        if (!hasShownBefore) {
            // ensure start state false, then flip to true to run enter animation
            visible.value = false
            // small yield to ensure composed (not strictly necessary but safe)
            // delay(1) // optional
            visible.value = true
            // wait for animation to finish, then mark as shown
            delay(animationMillis.toLong() + 50L)
            shownMap[rememberedKey] = true
        } else {
            // already shown earlier, keep visible true (no animation)
            visible.value = true
        }
    }

    // Enter: slide in from top; Expand from top for nicer vertical reveal
    val enterTransition =  fadeIn()

    // Exit: optional - shrink upward (bottom→top as earlier convo)
    val exitTransition = shrinkVertically(shrinkTowards = Alignment.Bottom, animationSpec = tween(220))

    AnimatedVisibility(
        visible = visible.value,
        enter = enterTransition,
        exit = exitTransition,
        modifier = modifier
    ) {
        content()
    }
}
