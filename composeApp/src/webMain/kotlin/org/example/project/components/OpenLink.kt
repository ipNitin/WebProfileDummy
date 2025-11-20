package org.example.project.components

import kotlinx.browser.window

fun openLink(link: String) {
    window.open(link,"_blank")
}