package tech.unispace.pillreminder.data

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test
import java.time.LocalDate
import java.time.LocalDateTime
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
        assertEquals(listOf(PressureDay(LocalDate.of(2026, 10, 30), PressureCell(120, 80, 70), PressureCell(130, 85, 75))), days)
    }

    @Test
    fun averagesTwoInOnePeriod() {
        val day = pressureTable(listOf(entry("2026-10-30T07:00", 120, 80, 70), entry("2026-10-30T07:10", 131, 85, 75)), zone).single()
        assertEquals(PressureCell(126, 83, 73), day.morning)
    }

    @Test
    fun nightCountsAsPreviousEvening() {
        val day = pressureTable(listOf(entry("2026-10-31T01:30", 140, 90, 80)), zone).single()
        assertEquals(LocalDate.of(2026, 10, 30), day.date)
        assertEquals(PressureCell(140, 90, 80), day.evening)
        assertNull(day.morning)
    }

    @Test
    fun afternoonIsLeftOut() = assertEquals(emptyList<PressureDay>(), pressureTable(listOf(entry("2026-10-30T15:00", 120, 80, 70)), zone))

    @Test
    fun newestDayFirst() {
        val days = pressureTable(listOf(entry("2026-10-29T08:00", 120, 80, 70), entry("2026-10-30T08:00", 120, 80, 70)), zone)
        assertEquals(listOf(LocalDate.of(2026, 10, 30), LocalDate.of(2026, 10, 29)), days.map { it.date })
    }

    @Test
    fun averageIgnoresMissingPulse() =
        assertEquals(PressureCell(125, 83, 70), averagePressure(listOf(PressureCell(120, 80, 70), PressureCell(130, 85, null))))
}
