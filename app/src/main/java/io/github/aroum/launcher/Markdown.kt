package io.github.aroum.launcher

import android.graphics.Typeface
import android.text.Editable
import android.text.SpannableStringBuilder
import android.text.Spanned
import android.text.TextPaint
import android.text.style.CharacterStyle
import android.text.style.ClickableSpan
import android.text.style.RelativeSizeSpan
import android.text.style.StrikethroughSpan
import android.text.style.StyleSpan
import android.text.style.TypefaceSpan
import android.text.style.UnderlineSpan
import android.view.View

internal const val NOTE_LIMIT = 128 * 1024

internal fun utf8ByteLength(seq: CharSequence, start: Int = 0, end: Int = seq.length): Int {
    var bytes = 0
    var i = start
    while (i < end) {
        val c = seq[i]
        when {
            c.code <= 0x7F -> bytes += 1
            c.code <= 0x7FF -> bytes += 2
            Character.isHighSurrogate(c) && i + 1 < end && Character.isLowSurrogate(seq[i + 1]) -> {
                bytes += 4
                i++
            }
            else -> bytes += 3
        }
        i++
    }
    return bytes
}
internal fun utf8BytesAfterEdit(
    previousBytes: Int,
    text: CharSequence,
    from: Int,
    to: Int,
    replacement: CharSequence,
    start: Int,
    end: Int,
): Int {
    val left = text.getOrNull(from - 1)
    val right = text.getOrNull(to)
    val oldFirst = text.getOrNull(from)
    val oldLast = text.getOrNull(to - 1)
    val newFirst = if (start < end) replacement[start] else right
    val newLast = if (start < end) replacement[end - 1] else left
    fun pair(first: Char?, second: Char?): Int =
        if (first?.isHighSurrogate() == true && second?.isLowSurrogate() == true) 2 else 0

    val oldBoundary = pair(left, oldFirst) + if (from < to) pair(oldLast, right) else 0
    val newBoundary = pair(left, newFirst) + if (start < end) pair(newLast, right) else 0
    return previousBytes - utf8ByteLength(text, from, to) + utf8ByteLength(replacement, start, end) +
        oldBoundary - newBoundary
}

private val taskPattern = Regex("""^([ \t]*)(?:[-*+] +)?\[([ xX])] (.*)$""")
private val fencePattern = Regex("""^[^\S\r\n]*(`{3,}|~{3,})""", RegexOption.MULTILINE)
private val inlinePattern = Regex(
    """`([^`]+)`|\*\*(.+?)\*\*|__(.+?)__|~~(.+?)~~|<u>(.+?)</u>|\*([^*]+)\*|_([^_]+)_|\[([^]]+)]\((https?://(?:\([^)\s]*\)|[^\s)])+)\)|(https?://[^\s<>()]+)"""
)
private val headingPattern = Regex("""^(#{1,6})\s+(.+)$""")
private val headingCyclePattern = Regex("""^(#{1,6})\s*(.*)$""")
private val bulletPattern = Regex("""^([ \t]*)[-*+]\s+""")
private val indentPattern = Regex("""^([ \t]*)(.*)$""")

internal data class NoteEdit(val text: String, val selectionStart: Int, val selectionEnd: Int)

internal fun markdownTask(line: String) = taskPattern.matchEntire(line)

private interface EditorHighlight
private class EditorBold : StyleSpan(Typeface.BOLD), EditorHighlight
private class EditorItalic : StyleSpan(Typeface.ITALIC), EditorHighlight
private class EditorStrike : StrikethroughSpan(), EditorHighlight
private class EditorUnderline : UnderlineSpan(), EditorHighlight

private fun highlightLine(text: Editable, line: String, offset: Int) {
    val heading = headingPattern.matchEntire(line)
    if (heading != null) {
        val content = requireNotNull(heading.groups[2])
        text.setSpan(EditorBold(), offset + content.range.first, offset + content.range.last + 1,
            Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)
    }
    for (match in inlinePattern.findAll(line)) {
        val (span, group) = when {
            match.groups[2] != null -> EditorBold() to match.groups[2]
            match.groups[3] != null -> EditorBold() to match.groups[3]
            match.groups[4] != null -> EditorStrike() to match.groups[4]
            match.groups[5] != null -> EditorUnderline() to match.groups[5]
            match.groups[6] != null -> EditorItalic() to match.groups[6]
            match.groups[7] != null -> EditorItalic() to match.groups[7]
            else -> null to null
        }
        if (span != null && group != null) {
            text.setSpan(span, offset + group.range.first, offset + group.range.last + 1,
                Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)
        }
    }
}

internal fun highlightEditor(text: Editable) {
    text.getSpans(0, text.length, EditorHighlight::class.java).forEach(text::removeSpan)
    val source = text.toString()
    var fence: String? = null
    var offset = 0
    val length = source.length
    while (offset < length) {
        val nextBreak = source.indexOf('\n', offset)
        val lineEnd = if (nextBreak < 0) length else nextBreak
        val line = source.substring(offset, lineEnd)
        val marker = fencePattern.find(line)?.groupValues?.get(1)
        val opened = fence
        if (marker != null && (opened == null || marker.startsWith(opened))) {
            fence = if (opened == null) marker else null
        } else if (opened == null && !line.startsWith("    ")) {
            highlightLine(text, line, offset)
        }
        if (nextBreak < 0) break
        offset = lineEnd + 1
    }
}

internal fun touchesEditorFence(text: CharSequence, start: Int, end: Int): Boolean {
    val lineStart = if (start == 0) 0 else text.lastIndexOf('\n', start - 1) + 1
    val lineEnd = text.indexOf('\n', end).let { if (it < 0) text.length else it }
    return fencePattern.toPattern().matcher(text).region(lineStart, lineEnd).find()
}

internal fun highlightEditorRange(text: Editable, dirtyStart: Int, dirtyEnd: Int, fenceChanged: Boolean) {
    val length = text.length
    if (fenceChanged || length == 0 || dirtyStart <= 0 && dirtyEnd >= length) {
        highlightEditor(text)
        return
    }
    val clampedStart = dirtyStart.coerceIn(0, length)
    val clampedEnd = dirtyEnd.coerceIn(clampedStart, length)
    val regionStart = if (clampedStart == 0) 0 else text.lastIndexOf('\n', clampedStart - 1) + 1
    val nextBreak = text.indexOf('\n', clampedEnd)
    val regionEnd = if (nextBreak < 0) length else nextBreak
    text.getSpans(regionStart, regionEnd, EditorHighlight::class.java).forEach(text::removeSpan)

    var fence: String? = null
    for (match in fencePattern.findAll(text)) {
        if (match.range.first >= regionStart) break
        val marker = match.groupValues[1]
        val opened = fence
        if (opened == null || marker.startsWith(opened)) fence = if (opened == null) marker else null
    }
    if (fence != null) return
    var offset = regionStart
    while (offset < regionEnd) {
        val br = text.indexOf('\n', offset)
        val lineEnd = if (br < 0 || br > regionEnd) regionEnd else br
        val line = text.subSequence(offset, lineEnd).toString()
        if (!line.startsWith("    ")) highlightLine(text, line, offset)
        if (br < 0 || br >= regionEnd) break
        offset = lineEnd + 1
    }
}

internal fun toggleTask(source: String, offset: Int): String {
    if (offset !in source.indices || source[offset] !in " xX") return source
    return source.replaceRange(offset, offset + 1, if (source[offset] == ' ') "x" else " ")
}

internal fun toggleInlineFormat(
    source: String,
    selStart: Int,
    selEnd: Int,
    prefix: String,
    suffix: String = prefix,
): NoteEdit {
    val start = minOf(selStart, selEnd).coerceIn(0, source.length)
    val end = maxOf(selStart, selEnd).coerceIn(0, source.length)
    if (start < end) {
        val wrappedOutside = start >= prefix.length &&
            end + suffix.length <= source.length &&
            source.substring(start - prefix.length, start) == prefix &&
            source.substring(end, end + suffix.length) == suffix
        if (wrappedOutside) {
            val updated = source.removeRange(end, end + suffix.length).removeRange(start - prefix.length, start)
            return NoteEdit(updated, start - prefix.length, end - prefix.length)
        }
        val selected = source.substring(start, end)
        if (selected.length >= prefix.length + suffix.length &&
            selected.startsWith(prefix) && selected.endsWith(suffix)
        ) {
            val inner = selected.substring(prefix.length, selected.length - suffix.length)
            val updated = source.replaceRange(start, end, inner)
            return NoteEdit(updated, start, start + inner.length)
        }
        val updated = source.replaceRange(start, end, "$prefix$selected$suffix")
        return NoteEdit(updated, start + prefix.length, end + prefix.length)
    }
    val insideEmpty = start >= prefix.length &&
        start + suffix.length <= source.length &&
        source.substring(start - prefix.length, start) == prefix &&
        source.substring(start, start + suffix.length) == suffix
    if (insideEmpty) {
        val updated = source.removeRange(start, start + suffix.length).removeRange(start - prefix.length, start)
        val cursor = start - prefix.length
        return NoteEdit(updated, cursor, cursor)
    }
    val updated = source.replaceRange(start, start, "$prefix$suffix")
    val cursor = start + prefix.length
    return NoteEdit(updated, cursor, cursor)
}

internal fun cycleHeading(source: String, selStart: Int, selEnd: Int): NoteEdit {
    val start = minOf(selStart, selEnd).coerceIn(0, source.length)
    val end = maxOf(selStart, selEnd).coerceIn(0, source.length)
    val lineStart = if (start == 0) 0 else source.lastIndexOf('\n', start - 1) + 1
    val lineEnd = source.indexOf('\n', start).let { if (it < 0) source.length else it }
    val line = source.substring(lineStart, lineEnd)
    val match = headingCyclePattern.matchEntire(line)
    val newPrefix: String
    val content: String
    if (match == null) {
        newPrefix = "# "
        content = line
    } else {
        newPrefix = when (match.groupValues[1].length) {
            1 -> "## "
            2 -> "### "
            else -> ""
        }
        content = match.groupValues[2]
    }
    val newLine = newPrefix + content
    val oldPrefixLen = line.length - content.length
    val delta = newPrefix.length - oldPrefixLen
    val updated = source.replaceRange(lineStart, lineEnd, newLine)
    val newStart = (start + delta).coerceIn(lineStart, lineStart + newLine.length)
    val newEnd = (end + delta).coerceIn(newStart, updated.length)
    return NoteEdit(updated, newStart, newEnd)
}

private fun transformLines(
    source: String,
    selStart: Int,
    selEnd: Int,
    transform: (List<String>) -> List<String>,
): NoteEdit {
    val start = minOf(selStart, selEnd).coerceIn(0, source.length)
    val end = maxOf(selStart, selEnd).coerceIn(0, source.length)
    val blockStart = if (start == 0) 0 else source.lastIndexOf('\n', start - 1) + 1
    val effectiveEnd = if (end > start && source[end - 1] == '\n') end - 1 else end
    val blockEnd = source.indexOf('\n', effectiveEnd).let { if (it < 0) source.length else it }
    val block = source.substring(blockStart, blockEnd)
    val lines = block.split('\n')
    val newBlock = transform(lines).joinToString("\n")
    val updated = source.replaceRange(blockStart, blockEnd, newBlock)
    if (lines.size == 1) {
        val delta = newBlock.length - block.length
        val newStart = (start + delta).coerceIn(blockStart, blockStart + newBlock.length)
        val newEnd = (end + delta).coerceIn(newStart, blockStart + newBlock.length)
        return NoteEdit(updated, newStart, newEnd)
    }
    return NoteEdit(updated, blockStart, blockStart + newBlock.length)
}

internal fun toggleCheckbox(source: String, selStart: Int, selEnd: Int): NoteEdit =
    transformLines(source, selStart, selEnd) { lines ->
        val nonBlank = lines.filter { it.isNotBlank() }
        val allTasks = if (lines.size == 1) {
            markdownTask(lines[0]) != null
        } else {
            nonBlank.isNotEmpty() && nonBlank.all { markdownTask(it) != null }
        }
        lines.map { line ->
            val task = markdownTask(line)
            if (allTasks) {
                if (task != null) task.groupValues[1] + task.groupValues[3] else line
            } else if (task != null) {
                line
            } else {
                val bullet = bulletPattern.find(line)
                when {
                    bullet != null -> "${bullet.groupValues[1]}- [ ] ${line.substring(bullet.range.last + 1)}"
                    lines.size > 1 && line.isBlank() -> line
                    else -> {
                        val parts = requireNotNull(indentPattern.matchEntire(line))
                        "${parts.groupValues[1]}- [ ] ${parts.groupValues[2]}"
                    }
                }
            }
        }
    }

internal fun toggleBullet(source: String, selStart: Int, selEnd: Int): NoteEdit =
    transformLines(source, selStart, selEnd) { lines ->
        val nonBlank = lines.filter { it.isNotBlank() }
        fun isBullet(line: String) = markdownTask(line) == null && bulletPattern.find(line) != null
        val allBullets = if (lines.size == 1) {
            isBullet(lines[0])
        } else {
            nonBlank.isNotEmpty() && nonBlank.all(::isBullet)
        }
        lines.map { line ->
            val task = markdownTask(line)
            val bullet = if (task == null) bulletPattern.find(line) else null
            if (allBullets) {
                if (bullet != null) bullet.groupValues[1] + line.substring(bullet.range.last + 1) else line
            } else when {
                bullet != null -> line
                task != null -> "${task.groupValues[1]}- ${task.groupValues[3]}"
                lines.size > 1 && line.isBlank() -> line
                else -> {
                    val parts = requireNotNull(indentPattern.matchEntire(line))
                    "${parts.groupValues[1]}- ${parts.groupValues[2]}"
                }
            }
        }
    }

internal fun insertLink(
    source: String,
    selStart: Int,
    selEnd: Int,
    label: String,
    url: String,
): NoteEdit {
    val start = minOf(selStart, selEnd).coerceIn(0, source.length)
    val end = maxOf(selStart, selEnd).coerceIn(0, source.length)
    val trimmedUrl = url.trim()
    val cleanUrl = if ("://" in trimmedUrl) trimmedUrl else "https://$trimmedUrl"
    val cleanLabel = label.trim().ifEmpty { cleanUrl }
    val replacement = "[$cleanLabel]($cleanUrl)"
    val updated = source.replaceRange(start, end, replacement)
    val cursor = start + replacement.length
    return NoteEdit(updated, cursor, cursor)
}

internal fun markdown(
    source: String,
    toggle: (Int) -> Unit,
    link: (String) -> Unit,
    checkboxColor: Int? = null,
): CharSequence {
    val result = SpannableStringBuilder()
    var fence: String? = null
    var offset = 0
    fun span(style: Any, start: Int) {
        if (result.length > start) result.setSpan(style, start, result.length, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)
    }
    fun linkClick(address: String) = object : ClickableSpan() {
        override fun onClick(widget: View) = link(address)
    }
    fun checkboxClick(position: Int) = object : ClickableSpan() {
        override fun onClick(widget: View) = toggle(position)
        override fun updateDrawState(paint: TextPaint) {
            checkboxColor?.let { paint.color = it }
            paint.isUnderlineText = false
        }
    }
    fun inline(text: String) {
        var end = 0
        for (match in inlinePattern.findAll(text)) {
            result.append(text.substring(end, match.range.first))
            val start = result.length
            when {
                match.groups[1] != null -> {
                    result.append(match.groupValues[1])
                    span(TypefaceSpan("monospace"), start)
                }
                match.groups[2] != null || match.groups[3] != null -> {
                    inline(match.groupValues[if (match.groups[2] != null) 2 else 3])
                    span(StyleSpan(Typeface.BOLD), start)
                    span(object : CharacterStyle() {
                        override fun updateDrawState(paint: TextPaint) { paint.isFakeBoldText = true }
                    }, start)
                }
                match.groups[4] != null -> {
                    inline(match.groupValues[4])
                    span(StrikethroughSpan(), start)
                }
                match.groups[5] != null -> {
                    inline(match.groupValues[5])
                    span(UnderlineSpan(), start)
                }
                match.groups[6] != null || match.groups[7] != null -> {
                    inline(match.groupValues[if (match.groups[6] != null) 6 else 7])
                    span(StyleSpan(Typeface.ITALIC), start)
                }
                match.groups[8] != null -> {
                    inline(match.groupValues[8])
                    span(linkClick(match.groupValues[9]), start)
                }
                match.groups[10] != null -> {
                    val rawUrl = match.groupValues[10]
                    val cleanUrl = rawUrl.trimEnd('.', ',', ';', ':', '!', '?')
                    val tail = rawUrl.substring(cleanUrl.length)
                    if (cleanUrl.isNotEmpty()) {
                        result.append(cleanUrl)
                        span(linkClick(cleanUrl), start)
                    }
                    result.append(tail)
                }
            }
            end = match.range.last + 1
        }
        result.append(text.substring(end))
    }
    for (raw in source.split('\n')) {
        val line = raw.removeSuffix("\r")
        val marker = fencePattern.find(line)?.groupValues?.get(1)
        val start = result.length
        val openFence = fence
        if (marker != null && (openFence == null || (marker[0] == openFence[0] && marker.length >= openFence.length))) {
            fence = if (openFence == null) marker else null
        } else {
            val task = if (openFence == null) markdownTask(line) else null
            val heading = if (openFence == null) headingPattern.matchEntire(line) else null
            when {
                openFence != null || line.startsWith("    ") && task == null && bulletPattern.find(line) == null -> {
                    result.append(line)
                    span(TypefaceSpan("monospace"), start)
                }
                task != null -> {
                    result.append(task.groupValues[1])
                    val checkbox = result.length
                    val checked = task.groupValues[2] != " "
                    result.append(if (checked) "☑" else "☐")
                    val position = offset + requireNotNull(task.groups[2]).range.first
                    span(RelativeSizeSpan(1.35f), checkbox)
                    span(checkboxClick(position), checkbox)
                    result.append(' ')
                    val itemStart = result.length
                    inline(task.groupValues[3])
                    if (checked) span(StrikethroughSpan(), itemStart)
                }
                heading != null -> {
                    val scale = when (heading.groupValues[1].length) {
                        1 -> 1.4f
                        2 -> 1.25f
                        else -> 1.1f
                    }
                    inline(heading.groupValues[2])
                    span(StyleSpan(Typeface.BOLD), start)
                    span(RelativeSizeSpan(scale), start)
                }
                line.trim().let { it.length >= 3 && (it.all { c -> c == '-' } || it.all { c -> c == '*' } || it.all { c -> c == '_' }) } ->
                    result.append("────────")
                line.trimStart().startsWith(">") -> {
                    result.append("│ ")
                    inline(line.trimStart().removePrefix(">").trimStart())
                }
                else -> {
                    val bullet = bulletPattern.find(line)
                    if (bullet != null) {
                        result.append(bullet.groupValues[1]).append("• ")
                        inline(line.substring(bullet.range.last + 1))
                    } else inline(line)
                }
            }
            if (offset + raw.length < source.length) result.append('\n')
        }
        offset += raw.length + 1
    }
    return result
}
