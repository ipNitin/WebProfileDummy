@file:Suppress("UnsafeCastFromDynamic")
package org.example.project.components


import kotlinx.coroutines.await
import kotlin.js.Promise
import kotlin.js.Json
import kotlin.js.json

// A minimal typed external for the global grecaptcha object
external object grecaptcha {
    fun execute(siteKey: String, options: GrecaptchaOptions = definedExternally): Promise<String>
}

// simple options interface
external interface GrecaptchaOptions {
    var action: String?
}

// helper to create options without dynamic
private fun makeOptions(action: String): GrecaptchaOptions {
    // using kotlin.js.json returns a Json which is an actual JS object and fits the external interface
    val o: Json = json()
    o["action"] = action
    return o.unsafeCast<GrecaptchaOptions>()
}

actual suspend fun getRecaptchaToken(siteKey: String, action: String): String {
    // grecaptcha is an external object from GrecaptchaExterns.kt
    val gre = try { grecaptcha } catch (e: Throwable) { null }
        ?: throw IllegalStateException("grecaptcha not found. Ensure reCAPTCHA script loaded")

    val opts = makeOptions(action)
    val promise: Promise<String> = gre.execute(siteKey, opts)
    // await extension requires kotlinx-coroutines-core JS; import above
    return promise.await()
}
