package io.github.aroum.launcher

import android.content.ContentResolver
import android.content.ContentUris
import android.provider.CalendarContract.Events
import android.provider.CalendarContract.Instances
import android.provider.CalendarContract
import java.time.Instant
import java.time.ZoneId
import java.time.ZoneOffset

internal data class CalendarChoice(val id: String, val key: String, val label: String)

internal data class CalendarEntry(val title: String, val start: Long, val end: Long, val allDay: Boolean)

internal fun calendarEntries(
    resolver: ContentResolver,
    selected: Set<String>?,
    now: Instant,
    resolvedIds: Set<String>? = null,
): List<CalendarEntry> {
    val ids = selected?.let { keys ->
        resolvedIds ?: availableCalendars(resolver).filter { it.key in keys }.map { it.id }.toSet()
    }
    if (ids?.isEmpty() == true) return emptyList()
    val nowMillis = now.toEpochMilli()
    val zone = ZoneId.systemDefault()
    val day = now.atZone(zone).toLocalDate()
    val start = day.atStartOfDay(zone).toInstant().toEpochMilli()
    val end = day.plusDays(1).atStartOfDay(zone).toInstant().toEpochMilli()
    val utcStart = day.atStartOfDay(ZoneOffset.UTC).toInstant().toEpochMilli()
    val utcEnd = day.plusDays(1).atStartOfDay(ZoneOffset.UTC).toInstant().toEpochMilli()
    val uri = CalendarContract.Instances.CONTENT_URI.buildUpon().apply {
        ContentUris.appendId(this, minOf(start, utcStart))
        ContentUris.appendId(this, maxOf(end, utcEnd))
    }.build()
    val entries = mutableListOf<CalendarEntry>()
    val expanded = mutableSetOf<Long>()
    val idPlaceholders = ids?.joinToString(",") { "?" }
    val idArgs: Array<String> = ids?.toTypedArray() ?: emptyArray()
    fun collect(uri: android.net.Uri, columns: Array<String>, idColumn: String, where: String? = null, args: Array<String>? = null) {
        val fullWhere = when {
            idPlaceholders != null && where != null -> "$idColumn IN ($idPlaceholders) AND ($where)"
            idPlaceholders != null -> "$idColumn IN ($idPlaceholders)"
            else -> where
        }
        val fullArgs = when {
            idPlaceholders != null && args != null -> idArgs + args
            idPlaceholders != null -> idArgs
            else -> args
        }
        checkNotNull(resolver.query(uri, columns, fullWhere, fullArgs, null)).use { cursor ->
            while (cursor.moveToNext()) {
                val from = cursor.getLong(1)
                val to = cursor.getLong(2)
                val allDay = cursor.getInt(3) != 0
                if (!visibleToday(from, to, allDay, start, end, utcStart, utcEnd, nowMillis)) continue
                val id = cursor.getLong(5)
                if (where != null && id in expanded) continue
                entries.add(CalendarEntry(cursor.getString(0).orEmpty(), from, to, allDay))
                expanded.add(id)
            }
        }
    }
    collect(uri, arrayOf(Instances.TITLE, Instances.BEGIN, Instances.END, Instances.ALL_DAY,
        Instances.CALENDAR_ID, Instances.EVENT_ID), Instances.CALENDAR_ID)
    // Some providers expose a newly inserted one-off event before expanding its instance.
    collect(Events.CONTENT_URI, arrayOf(Events.TITLE, Events.DTSTART, Events.DTEND, Events.ALL_DAY,
        Events.CALENDAR_ID, Events._ID), Events.CALENDAR_ID,
        "${Events.DTSTART} < ? AND ${Events.DTEND} >= ? AND ${Events.DELETED} = 0 " +
            "AND (${Events.STATUS} IS NULL OR ${Events.STATUS} != ${Events.STATUS_CANCELED}) " +
            "AND (${Events.RRULE} IS NULL OR ${Events.RRULE} = '') AND (${Events.RDATE} IS NULL OR ${Events.RDATE} = '') " +
            "AND ${Events.ORIGINAL_ID} IS NULL",
        arrayOf(maxOf(end, utcEnd).toString(), minOf(start, utcStart).toString()))
    return entries.sortedWith(compareByDescending<CalendarEntry> { it.allDay }.thenBy { it.start })
}

internal fun visibleToday(from: Long, to: Long, allDay: Boolean, start: Long, end: Long,
    utcStart: Long, utcEnd: Long, now: Long): Boolean =
    if (allDay) from < utcEnd && to > utcStart else from < end && to > maxOf(start, now)

internal fun availableCalendars(resolver: ContentResolver): List<CalendarChoice> {
    val columns = arrayOf("_id", "calendar_displayName", "account_name", "account_type", "name")
    return resolver.query(CalendarContract.Calendars.CONTENT_URI, columns, null, null, null)?.use { cursor ->
        buildList {
            while (cursor.moveToNext()) {
                val label = listOfNotNull(cursor.getString(1), cursor.getString(2)).distinct().joinToString(" · ")
                val key = org.json.JSONArray(listOf(cursor.getString(2), cursor.getString(3), cursor.getString(4))).toString()
                add(CalendarChoice(cursor.getString(0), key, label))
            }
        }
    }.orEmpty()
}
