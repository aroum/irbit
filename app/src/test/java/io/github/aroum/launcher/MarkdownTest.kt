package io.github.aroum.launcher

import org.junit.Assert.assertEquals
import org.junit.Test

class MarkdownTest {
    @Test fun countsUtf8EditsAcrossSurrogateBoundaries() {
        val original = "a😀ё🎈z"
        val source = "β🙂q"
        for (from in 0..original.length) {
            for (to in from..original.length) {
                for (start in 0..source.length) {
                    for (end in start..source.length) {
                        val updated = original.replaceRange(from, to, source.substring(start, end))
                        assertEquals(utf8ByteLength(updated),
                            utf8BytesAfterEdit(utf8ByteLength(original), original, from, to, source, start, end))
                    }
                }
            }
        }
    }

    @Test fun locatesBareAndNestedTaskMarkers() {
        for (line in listOf("[ ] task", "  - [X] task", "* [x] task")) {
            val match = requireNotNull(markdownTask(line))
            assertEquals(line.indexOf('[') + 1, requireNotNull(match.groups[2]).range.first)
            assertEquals("task", match.groupValues[3])
        }
    }

    @Test fun togglesOnlyTheSelectedMarker() {
        val source = "- [ ] Task\r\n  - [X] Task"
        assertEquals("- [ ] Task\r\n  - [ ] Task", toggleTask(source, source.lastIndexOf('X')))
        assertEquals("- [x] Task\r\n  - [X] Task", toggleTask(source, 3))
    }

    @Test fun togglesInlineFormatting() {
        val bold = toggleInlineFormat("hello world", 6, 11, "**")
        assertEquals("hello **world**", bold.text)
        assertEquals(8, bold.selectionStart)
        assertEquals(13, bold.selectionEnd)

        val unbold = toggleInlineFormat(bold.text, bold.selectionStart, bold.selectionEnd, "**")
        assertEquals("hello world", unbold.text)
        assertEquals(6, unbold.selectionStart)
        assertEquals(11, unbold.selectionEnd)

        val underline = toggleInlineFormat("text", 0, 4, "<u>", "</u>")
        assertEquals("<u>text</u>", underline.text)
        assertEquals("text", toggleInlineFormat(underline.text, 0, underline.text.length, "<u>", "</u>").text)

        val empty = toggleInlineFormat("ab", 1, 1, "~~")
        assertEquals("a~~~~b", empty.text)
        assertEquals(3, empty.selectionStart)
        assertEquals("ab", toggleInlineFormat(empty.text, empty.selectionStart, empty.selectionEnd, "~~").text)
    }

    @Test fun cyclesThreeHeadingLevelsAndClears() {
        val first = cycleHeading("first\nsecond", 8, 8)
        assertEquals("first\n# second", first.text)
        assertEquals(10, first.selectionStart)

        val second = cycleHeading(first.text, first.selectionStart, first.selectionEnd)
        assertEquals("first\n## second", second.text)
        assertEquals(11, second.selectionStart)

        val third = cycleHeading(second.text, second.selectionStart, second.selectionEnd)
        assertEquals("first\n### second", third.text)
        assertEquals(12, third.selectionStart)

        val cleared = cycleHeading(third.text, third.selectionStart, third.selectionEnd)
        assertEquals("first\nsecond", cleared.text)
        assertEquals(8, cleared.selectionStart)

        val backToOne = cycleHeading(cleared.text, cleared.selectionStart, cleared.selectionEnd)
        assertEquals("first\n# second", backToOne.text)
    }

    @Test fun togglesCheckboxOnSingleAndMultipleLines() {
        val created = toggleCheckbox("milk", 4, 4)
        assertEquals("- [ ] milk", created.text)
        assertEquals(10, created.selectionStart)

        val removed = toggleCheckbox(created.text, created.selectionStart, created.selectionEnd)
        assertEquals("milk", removed.text)
        assertEquals(4, removed.selectionStart)

        val fromBullet = toggleCheckbox("- bread", 2, 2)
        assertEquals("- [ ] bread", fromBullet.text)

        val multi = toggleCheckbox("one\ntwo", 0, 7)
        assertEquals("- [ ] one\n- [ ] two", multi.text)
        assertEquals("one\ntwo", toggleCheckbox(multi.text, multi.selectionStart, multi.selectionEnd).text)
    }

    @Test fun togglesBulletOnSingleAndMultipleLines() {
        val created = toggleBullet("milk", 4, 4)
        assertEquals("- milk", created.text)
        assertEquals(6, created.selectionStart)

        val removed = toggleBullet(created.text, created.selectionStart, created.selectionEnd)
        assertEquals("milk", removed.text)
        assertEquals(4, removed.selectionStart)

        val fromTask = toggleBullet("- [ ] bread", 6, 6)
        assertEquals("- bread", fromTask.text)

        val multi = toggleBullet("one\ntwo", 0, 7)
        assertEquals("- one\n- two", multi.text)
        assertEquals("one\ntwo", toggleBullet(multi.text, multi.selectionStart, multi.selectionEnd).text)
    }

    @Test fun insertsNormalizedMarkdownLinks() {
        val wrapped = insertLink("open site here", 5, 9, "site", "example.com")
        assertEquals("open [site](https://example.com) here", wrapped.text)
        assertEquals(32, wrapped.selectionStart)

        val bare = insertLink("see ", 4, 4, "", "http://example.org")
        assertEquals("see [http://example.org](http://example.org)", bare.text)
    }
}
