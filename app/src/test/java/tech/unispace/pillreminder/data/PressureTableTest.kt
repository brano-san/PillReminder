package tech.unispace.pillreminder.data

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime
import java.time.ZoneOffset

class PressureTableTest {

    private val zone = ZoneOffset.UTC

    private fun entry(at: String, sys: Int, dia: Int, pulse: Int?) = TrackerEntry(
        trackerId = 1,
        atMillis = LocalDateTime.parse(at).toInstant(zone).toEpochMilli(),
        value = sys.toDouble(),
        diastolic = dia,
        pulse = pulse,
    )

    @Test
    fun splitsMorningAndEvening() {
        val days = pressureTable(listOf(entry("2026-10-30T08:00", 120, 80, 70), entry("2026-10-30T21:00", 130, 85, 75)), zone)
        val day = days.single()
        assertEquals(LocalDate.of(2026, 10, 30), day.date)
        assertEquals(PressureCell(120, 80, 70), day.morning)
        assertEquals(PressureCell(130, 85, 75), day.evening)
    }

    @Test
    fun keepsBothAfternoonReadingsAfterEighteenDaysOfHistory() {
        val date = LocalDate.of(2026, 12, 13)
        val history = (1L..18L).map { entry("${date.minusDays(it)}T09:00", 120, 80, 70) }
        val first = entry("2026-12-13T12:30", 120, 81, 75)
        val second = entry("2026-12-13T16:15", 125, 85, 78)
        val days = pressureTable(listOf(second, first) + history, zone)
        assertEquals(19, days.size)
        val latest = days.first()
        assertEquals(date, latest.date)
        assertEquals(PressureCell(123, 83, 77), latest.morning)
        assertNull(latest.evening)
        assertEquals(listOf(first, second), latest.morningEntries)
        assertEquals(listOf(first, second), latest.entries)
    }

    @Test
    fun averagesBothPeriodsAndKeepsAllOriginalReadingsInOrder() {
        val first = entry("2026-12-13T06:00", 110, 70, null)
        val second = entry("2026-12-13T17:59", 130, 84, 74)
        val third = entry("2026-12-13T18:00", 135, 85, 75)
        val fourth = entry("2026-12-14T05:59", 125, 81, 71)
        val day = pressureTable(listOf(fourth, third, first, second), zone).single()
        assertEquals(PressureCell(120, 77, 74), day.morning)
        assertEquals(PressureCell(130, 83, 73), day.evening)
        assertEquals(listOf(first, second), day.morningEntries)
        assertEquals(listOf(third, fourth), day.eveningEntries)
        assertEquals(listOf(first, second, third, fourth), day.entries)
    }

    @Test
    fun averagesExtraEveningReadingsIncludingNextNight() {
        val day = pressureTable(
            listOf(
                entry("2026-10-31T01:10", 131, 85, 75),
                entry("2026-10-30T21:00", 120, 80, 70),
                entry("2026-10-30T07:00", 110, 75, 65),
            ), zone,
        ).single()
        assertEquals(PressureCell(110, 75, 65), day.morning)
        assertEquals(PressureCell(126, 83, 73), day.evening)
    }

    @Test
    fun nightCountsAsPreviousEvening() {
        val day = pressureTable(listOf(entry("2026-10-31T01:30", 140, 90, 80)), zone).single()
        assertEquals(LocalDate.of(2026, 10, 30), day.date)
        assertEquals(PressureCell(140, 90, 80), day.evening)
        assertNull(day.morning)
    }

    @Test
    fun newDayStartsAtSixInLocalTime() {
        val days = pressureTable(
            listOf(entry("2026-12-13T02:59", 130, 85, 75), entry("2026-12-13T03:00", 120, 80, 70)),
            ZoneOffset.ofHours(3),
        )
        assertEquals(listOf(LocalDate.of(2026, 12, 13), LocalDate.of(2026, 12, 12)), days.map { it.date })
        assertEquals(PressureCell(120, 80, 70), days.first().morning)
        assertNull(days.first().evening)
        assertNull(days.last().morning)
        assertEquals(PressureCell(130, 85, 75), days.last().evening)
    }

    @Test
    fun logKeepsTheActualTimestampWhenAddingToAPastDay() {
        val day = LocalDate.of(2026, 12, 31)
        val night = pressureDateTime(day, LocalTime.of(1, 0))
        val morning = pressureDateTime(day, LocalTime.of(6, 0))
        assertEquals(LocalDateTime.parse("2027-01-01T01:00"), night)
        assertEquals(LocalDateTime.parse("2026-12-31T06:00"), morning)
        val late = entry(night.toString(), 130, 80, 72)
        val early = entry(morning.toString(), 125, 75, 70)
        val logDay = pressureTable(listOf(late, early), zone).single()
        assertEquals(day, logDay.date)
        assertEquals(listOf(early, late), logDay.entries)
    }

    @Test
    fun dividerBetweenReadingsDoesNotAffectAverages() {
        val day = LocalDate.of(2026, 12, 13)
        val start = PressureDivider(1, 1, day.minusDays(1).toEpochDay(), "Начало курса")
        val change = PressureDivider(2, 1, day.toEpochDay(), "Смена лечения")
        val days = pressureTable(
            listOf(entry("2026-12-11T09:00", 110, 75, 65), entry("2026-12-13T10:00", 120, 81, 75)),
            zone, listOf(start, change),
        )
        assertEquals(listOf(day, day.minusDays(1), day.minusDays(2)), days.map { it.date })
        assertEquals(listOf(change), days[0].dividers)
        assertEquals(listOf(start), days[1].dividers)
        assertEquals(emptyList<TrackerEntry>(), days[1].entries)
        assertEquals(PressureCell(115, 78, 70), averagePressure(days.mapNotNull { it.morning }))
    }

    @Test
    fun eveningOnlyStaysInEveningAndTiesUseEntryId() {
        val first = entry("2026-12-13T18:00", 120, 80, 70).copy(id = 1)
        val second = entry("2026-12-13T18:00", 130, 86, 76).copy(id = 2)
        val entries = listOf(second, first)
        val day = pressureTable(entries, zone).single()
        assertEquals(listOf(first, second), day.eveningEntries)
        assertNull(day.morning)
        assertEquals(PressureCell(125, 83, 73), day.evening)
    }

    @Test
    fun newestDayFirst() {
        val days = pressureTable(listOf(entry("2026-10-29T08:00", 120, 80, 70), entry("2026-10-30T08:00", 120, 80, 70)), zone)
        assertEquals(listOf(LocalDate.of(2026, 10, 30), LocalDate.of(2026, 10, 29)), days.map { it.date })
    }

    @Test
    fun averageIgnoresMissingPulse() =
        assertEquals(PressureCell(125, 83, 70), averagePressure(listOf(PressureCell(120, 80, 70), PressureCell(130, 85, null))))
}
