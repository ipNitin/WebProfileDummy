@file:OptIn(kotlin.js.ExperimentalWasmJsInterop::class)
package org.example.project.components

import kotlin.js.JsAny
import kotlin.js.Promise
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException
import kotlin.coroutines.suspendCoroutine

// JS helper added to the page; default param must be definedExternally for external functions
external fun __getRecaptchaToken(siteKey: String, action: String = definedExternally): Promise<JsAny?>

actual suspend fun getRecaptchaToken(siteKey: String, action: String): String {
    val promise: Promise<JsAny?> = try {
        __getRecaptchaToken(siteKey, action)
    } catch (e: Throwable) {
        throw IllegalStateException("grecaptcha helper not available", e)
    }

    // Explicit type parameter for suspendCoroutine
    return suspendCoroutine<String> { cont ->
        // specify generic S = JsAny? so lambdas must return JsAny?
        promise.then<JsAny?>(
            { res ->
                // resume the coroutine with a Kotlin String
                val token = when (res) {
                    is String -> res
                    null -> ""
                    else -> res.toString()
                }
                cont.resume(token)
                // return a JS-compatible value to satisfy then<S> signature
                res
            },
            { err ->
                val msg = err?.toString() ?: "reCAPTCHA error"
                cont.resumeWithException(RuntimeException(msg))
                // return something JS-compatible (the error) to satisfy signature
                err
            }
        )
    }
}
