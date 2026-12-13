package tech.unispace.pillreminder.alarm

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.LocalDate
import java.time.ZoneOffset

/** Кому из трекеров пора сейчас: совпадение времени и отсутствие записи после предыдущего слота. */
class TrackerDueTest {

    private val dayStart = 1_000_000_000L
    private val times = listOf(8 * 60, 20 * 60)

    @Test
    fun firstSlotCountsFromMidnight() {
        assertTrue(trackerNeedsEntry(times, 0, null, dayStart))
        assertTrue(trackerNeedsEntry(times, 0, dayStart - 1, dayStart))
        assertFalse(trackerNeedsEntry(times, 0, dayStart + 60_000L, dayStart))
    }

    @Test
    fun laterSlotCountsFromPreviousSlot() {
        val morningEntry = dayStart + 9 * 60 * 60_000L
        assertFalse(trackerNeedsEntry(times, 1, morningEntry, dayStart))
        assertTrue(trackerNeedsEntry(times, 1, dayStart + 7 * 60 * 60_000L, dayStart))
    }

    @Test
    fun pressureRemindersRunFromSixThroughTheFollowingNight() {
        val date = LocalDate.of(2026, 12, 13)
        val zone = ZoneOffset.ofHours(3)
        val slots = listOf(60, 8 * 60, 20 * 60)
        fun at(hour: Int) = date.atTime(hour, 0).toInstant(zone).toEpochMilli()
        assertTrue(pressureNeedsEntry(slots, 1, at(1), date, zone))
        assertFalse(pressureNeedsEntry(slots, 1, at(6), date, zone))
        assertFalse(pressureNeedsEntry(slots, 0, at(22), date.plusDays(1), zone))
        assertTrue(pressureNeedsEntry(slots, 0, at(19), date.plusDays(1), zone))
    }

    @Test
    fun slotMatchesWithinOneMinute() {
        assertEquals(1, trackerSlotAt(times, 20 * 60 + 1))
        assertEquals(0, trackerSlotAt(times, 8 * 60))
        assertNull(trackerSlotAt(times, 12 * 60))
    }
}
