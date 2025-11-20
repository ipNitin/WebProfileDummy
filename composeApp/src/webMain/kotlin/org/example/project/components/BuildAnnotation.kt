package org.example.project.components

import androidx.compose.foundation.text.appendInlineContent
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextDecoration
import org.example.project.theme.HighlightStyle
import org.example.project.theme.ItalicStyle
import org.example.project.theme.LinkStyle
import org.example.project.theme.TagBackgroundStyle
import org.example.project.theme.TitleStyle
import org.example.project.theme.textBg
import org.example.project.theme.textColor
import kotlin.text.Regex



// ---------------------- Styles (declare at top for modularity) ----------------------
// (keep your existing SpanStyle declarations - omitted here for brevity)
// ... assume TitleStyle, NormalStyle, ItalicStyle, TagBackgroundStyle, LinkStyle, HighlightStyle exist ...

// ---------------------- Utilities ----------------------
private data class RangeStyle(
    val start: Int,
    val end: Int,
    val style: SpanStyle,
    val annotationKey: String? = null,
    val annotationValue: String? = null,
    val priority: Int = 0 // higher -> applied later (so it tends to visually override lower priority)
)

fun zshAnnotateSingle(
    text: String,
    highlights: List<String> = emptyList(),
    // optional inline placeholder id and its alternate text (used for copy/select fallback)
    inlineContentId: String = "toggle",
    inlineAltText: String = "\u200B" // default empty -> truly invisible fallback
): AnnotatedString {
    val rangeStyles = mutableListOf<RangeStyle>()
    val out = StringBuilder()
    var cursor = 0

    // ---------- NEW PREPROCESS: handle /slash-delimited/ phrases ----------
    val slashRegex = Regex("""/((?:\\/|[^/\\])*)/""")
    val preSlashBuilder = StringBuilder()
    var lastSlashPos = 0
    for (m in slashRegex.findAll(text)) {
        val ms = m.range.first
        val me = m.range.last
        if (ms > lastSlashPos) preSlashBuilder.append(text.substring(lastSlashPos, ms))

        val innerRaw = m.groupValues.getOrNull(1) ?: ""
        val inner = innerRaw.replace("\\/", "/").replace("\\\\", "\\")

        val start = preSlashBuilder.length
        preSlashBuilder.append(inner)
        val end = preSlashBuilder.length
        rangeStyles += RangeStyle(start, end, ItalicStyle, null, null, priority = 2)

        lastSlashPos = me + 1
    }
    if (lastSlashPos < text.length) preSlashBuilder.append(text.substring(lastSlashPos))
    val textToScan = preSlashBuilder.toString()

    // ----------------- original regexes (unchanged) -----------------
    val linkRegex = Regex("""@([^\{]+?)\{([^}]+)\}""")
    val tagRegex = Regex("""(?:^|\s)#([A-Za-z0-9_-]+)""")
    val quoteRegex = Regex(""""((?:\\.|[^"\\])*)"""")

    // Step 1: process @link and #tags
    var index = 0
    while (index < textToScan.length) {
        val sub = textToScan.substring(index)

        val linkMatch = linkRegex.find(sub)
        val tagMatch = tagRegex.find(sub)

        val nextMatch = when {
            linkMatch == null && tagMatch == null -> null
            linkMatch == null -> Pair(tagMatch, "tag")
            tagMatch == null -> Pair(linkMatch, "link")
            else -> if (linkMatch.range.first <= tagMatch.range.first) Pair(linkMatch, "link")
            else Pair(tagMatch, "tag")
        }

        if (nextMatch == null) {
            out.append(sub)
            index = textToScan.length
            break
        } else {
            val match = nextMatch.first!!
            val kind = nextMatch.second

            // Append text before match
            val before = sub.take(match.range.first)
            out.append(before)
            cursor += before.length

            if (kind == "link") {
                val word = match.groupValues[1].trim()
                val link = match.groupValues[2]
                val start = cursor
                out.append(word)
                val end = cursor + word.length
                rangeStyles += RangeStyle(start, end, LinkStyle, "URL", link, priority = 4)
                cursor = end
            } else { // tag
                val wholeMatch = match.value
                val tagText = match.groupValues.getOrNull(1) ?: ""
                if (wholeMatch.isNotEmpty() && wholeMatch.first().isWhitespace()) {
                    out.append(wholeMatch.first())
                    cursor += 1
                }
                val start = cursor
                out.append(tagText)
                val end = cursor + tagText.length
                rangeStyles += RangeStyle(start, end, TagBackgroundStyle, null, null, priority = 3)
                cursor = end
            }
            index += match.range.last + 1
        }
    }

    val processed = out.toString()

    // Step 2: Titles
    var scan = 0
    while (scan < processed.length) {
        val candidateStart = if (scan == 0) 0 else {
            val dotIndex = processed.indexOfAny(charArrayOf('.', '!', '?'), scan)
            if (dotIndex == -1) break
            dotIndex + 1
        }
        var titleStart = candidateStart
        while (titleStart < processed.length && processed[titleStart].isWhitespace()) titleStart++
        if (titleStart >= processed.length) break

        val colonIndex = processed.indexOf(':', titleStart)
        if (colonIndex == -1) break
        if (colonIndex > titleStart) {
            val maxTitleLen = 200
            if (colonIndex - titleStart <= maxTitleLen) {
                rangeStyles += RangeStyle(titleStart, colonIndex, TitleStyle, null, null, priority = 5)
            }
            scan = colonIndex + 1
        } else {
            scan = titleStart + 1
        }
    }

    // Step 3: quoted text -> italic (including quotes)
    for (m in quoteRegex.findAll(processed)) {
        val absoluteStart = m.range.first
        val absoluteEnd = m.range.last + 1
        if (absoluteStart < absoluteEnd) {
            rangeStyles += RangeStyle(absoluteStart, absoluteEnd, ItalicStyle, null, null, priority = 2)
        }
    }

    // Step 4: highlights
    if (highlights.isNotEmpty()) {
        for (kw in highlights.filter { it.isNotBlank() }) {
            val regex = if (!kw.contains("\\s".toRegex())) {
                Regex("\\b${Regex.escape(kw)}\\b", RegexOption.IGNORE_CASE)
            } else {
                Regex(Regex.escape(kw), RegexOption.IGNORE_CASE)
            }
            for (m in regex.findAll(processed)) {
                rangeStyles += RangeStyle(m.range.first, m.range.last + 1, HighlightStyle, null, null, priority = 1)
            }
        }
    }

    // Sort ranges
    val sortedRanges = rangeStyles.sortedWith(compareBy({ it.priority }, { it.start }, { it.end }))

    // Build AnnotatedString and append only the placeholder token (no visible text)
    return buildAnnotatedString {
        append(processed)
        for (rs in sortedRanges) {
            val s = rs.start.coerceAtLeast(0)
            val e = rs.end.coerceAtMost(processed.length)
            if (s >= e) continue
            addStyle(rs.style, s, e)
            if (rs.annotationKey != null && rs.annotationValue != null) {
                addStringAnnotation(tag = rs.annotationKey, annotation = rs.annotationValue, start = s, end = e)
            }
        }

        if (!inlineContentId.isNullOrEmpty()) {
            val alt = inlineAltText ?: ""
            // Append placeholder token only (no visible characters). The actual visual content must be supplied
            // to Text(...) via inlineContent map at render time.
            appendInlineContent(id = inlineContentId, alternateText = alt)
        }
    }
}

/**
 * List version — only the LAST paragraph receives the placeholder token (if provided).
 */
fun zshAnnotateList(
    texts: List<String>,
    inlineContentId: String = "toggle",
    inlineAltText: String = "\u200B",
    vararg highlightLists: List<String>
): List<AnnotatedString> {
    val mergedHighlights = highlightLists.flatMap { it }.filter { it.isNotBlank() }
    if (texts.isEmpty()) return emptyList()

    val lastIndex = texts.lastIndex
    return texts.mapIndexed { idx, paragraph ->
        if (idx == lastIndex) {
            // only last paragraph gets placeholder (with invisible fallback by default)
            zshAnnotateSingle(paragraph, mergedHighlights, inlineContentId, inlineAltText)
        } else {
            zshAnnotateSingle(paragraph, mergedHighlights, inlineContentId, inlineAltText)
        }
    }
}