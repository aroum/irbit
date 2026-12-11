package io.github.aroum.launcher

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class SearchTest {
    @Test fun ranksCyrillicAndTypos() {
        assertEquals(0, searchRank("Календарь", "календарь"))
        assertEquals(1, searchRank("Календарь", "кален"))
        assertEquals(2, searchRank("Календарь", "ленд"))
        assertEquals(3, searchRank("Календарь", "каледнарь"))
        assertEquals(3, searchRank("Календарь", "клдр"))
        assertNull(searchRank("Календарь", "часы"))
    }
}
