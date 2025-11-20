package org.example.project.components

import kotlin.js.ExperimentalWasmJsInterop


import kotlinx.browser.window
import org.w3c.dom.events.Event

@OptIn(ExperimentalWasmJsInterop::class)
@Suppress("UNUSED_PARAMETER")
fun backHandler(enabled: Boolean, onBack: () -> Unit): (() -> Unit)? {
    // If not enabled, nothing to register
    if (!enabled) return null

    // Handler called when popstate fires
    val handler: (Event) -> Unit = {
        // clear selection
        onBack()
    }

    try {
        // push a lightweight history entry so back will produce a popstate
        // use null as state to avoid JsAny / js("{}")
        window.history.pushState(null, "", "#detail")

        // register popstate listener
        window.addEventListener("popstate", handler)
    } catch (e: Throwable) {
        // If environment doesn't support history or addEventListener, silently ignore
        return null
    }

    // Return cleanup lambda
    return {
        try {
            window.removeEventListener("popstate", handler)
            // NOTE: we do not automatically call history.back() here — host decides navigation.
            // Optionally you could remove the pushed state by calling history.back(), but that may
            // navigate away unexpectedly.
        } catch (_: Throwable) { /* ignore */ }
    }
}
