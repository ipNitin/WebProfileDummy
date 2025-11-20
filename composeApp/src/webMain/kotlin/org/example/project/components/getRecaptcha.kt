@file:Suppress("UnsafeCastFromDynamic")
package org.example.project.components

expect suspend fun getRecaptchaToken(siteKey: String, action: String = "contact_form"): String

