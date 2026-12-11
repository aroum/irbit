package io.github.aroum.launcher

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.LocalDate
import java.time.ZoneId
import java.time.ZoneOffset

class CalendarDayTest {
    @Test fun handlesDstAndUtcAllDayEvents() {
        val day = LocalDate.of(2026, 3, 29)
        val local = ZoneId.of("Europe/Berlin")
        fun millis(date: LocalDate, zone: ZoneId) = date.atStartOfDay(zone).toInstant().toEpochMilli()
        val start = millis(day, local)
        val end = millis(day.plusDays(1), local)
        val utc = millis(day, ZoneOffset.UTC)
        val utcEnd = millis(day.plusDays(1), ZoneOffset.UTC)
        val now = start + 1000
        val inTenMinutes = now + 600_000
        assertTrue(visibleToday(inTenMinutes, inTenMinutes + 60_000, false, start, end, utc, utcEnd, now))
        assertTrue(visibleToday(utc, utcEnd, true, start, end, utc, utcEnd, now))
        assertTrue(visibleToday(start, now + 1, false, start, end, utc, utcEnd, now))
        assertFalse(visibleToday(start, now - 1, false, start, end, utc, utcEnd, now))
        assertFalse(visibleToday(start - 2000, start, false, start, end, utc, utcEnd, now))
        assertFalse(visibleToday(end, end + 2000, false, start, end, utc, utcEnd, now))
        assertFalse(visibleToday(utcEnd, utcEnd + 86400000, true, start, end, utc, utcEnd, now))
    }
}
