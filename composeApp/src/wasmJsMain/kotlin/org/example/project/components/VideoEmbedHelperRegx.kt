package org.example.project.components

// ---------- Helpers ----------

/** Try to extract YouTube ID from common url forms (returns null if not found) */
fun extractYouTubeId(url: String): String? {
    // match v=XXXXXXXXXXX (11 chars), youtu.be/XXXXXXXXXXX, or /embed/XXXXXXXXXXX
    Regex("(?:v=|vi=)([A-Za-z0-9_-]{11})").find(url)?.let { return it.groupValues[1] }
    Regex("youtu\\.be/([A-Za-z0-9_-]{11})").find(url)?.let { return it.groupValues[1] }
    Regex("/embed/([A-Za-z0-9_-]{11})").find(url)?.let { return it.groupValues[1] }
    // sometimes video id may be longer/shorter but typically 11 chars — fallback to any reasonable id
    Regex("v=([A-Za-z0-9_-]+)").find(url)?.let { return it.groupValues[1] }
    Regex("youtu\\.be/([A-Za-z0-9_-]+)").find(url)?.let { return it.groupValues[1] }
    return null
}