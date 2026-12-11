package io.github.aroum.launcher

import java.text.Normalizer
import java.util.Locale

private val whitespacePattern = Regex("\\s+")

internal fun normalizeSearchText(text: String): String =
    Normalizer.normalize(text, Normalizer.Form.NFC).lowercase(Locale.ROOT)

internal fun tokenizeSearchText(normalized: String): List<String> =
    if (normalized.isEmpty()) emptyList() else normalized.split(whitespacePattern).filter { it.isNotEmpty() }

internal fun searchRank(label: String, query: String): Int? =
    searchRankNormalized(normalizeSearchText(label), normalizeSearchText(query))

internal fun searchRankNormalized(name: String, needle: String): Int? =
    searchRankTokens(name, null, needle)

internal fun searchRankTokens(name: String, tokens: List<String>?, needle: String): Int? {
    if (needle.isEmpty()) return 0
    if (name == needle) return 0
    if (name.startsWith(needle)) return 1
    if (needle in name) return 2
    if (needle.length < 3) return null

    var matched = 0
    for (character in name) {
        if (character == needle[matched] && ++matched == needle.length) return 3
    }
    val words = tokens ?: name.split(whitespacePattern)
    return if (words.any { oneEditAway(it, needle) }) 3 else null
}

private fun oneEditAway(left: String, right: String): Boolean {
    if (kotlin.math.abs(left.length - right.length) > 1) return false
    val common = minOf(left.length, right.length)
    val mismatch = (0 until common).firstOrNull { left[it] != right[it] } ?: return true
    return when {
        left.length > right.length -> left.regionMatches(mismatch + 1, right, mismatch, right.length - mismatch)
        left.length < right.length -> left.regionMatches(mismatch, right, mismatch + 1, left.length - mismatch)
        else -> left.regionMatches(mismatch + 1, right, mismatch + 1, common - mismatch - 1) ||
            (mismatch + 1 < common && left[mismatch] == right[mismatch + 1] &&
                left[mismatch + 1] == right[mismatch] &&
                left.regionMatches(mismatch + 2, right, mismatch + 2, common - mismatch - 2))
    }
}
