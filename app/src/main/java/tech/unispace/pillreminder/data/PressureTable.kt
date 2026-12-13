package tech.unispace.pillreminder.data

import java.time.Instant
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime
import java.time.ZoneId
import kotlin.math.roundToInt

data class PressureCell(val systolic: Int, val diastolic: Int, val pulse: Int?)

data class PressureDay(
    val date: LocalDate,
    val morningEntries: List<TrackerEntry>,
    val eveningEntries: List<TrackerEntry>,
    val dividers: List<PressureDivider> = emptyList(),
) {
    val entries = morningEntries + eveningEntries
    val morning = averageCell(morningEntries)
    val evening = averageCell(eveningEntries)
}

const val PRESSURE_DAY_START_HOUR = 6
private const val PRESSURE_EVENING_START_HOUR = 18

fun pressureDate(at: LocalDateTime): LocalDate = at.minusHours(PRESSURE_DAY_START_HOUR.toLong()).toLocalDate()

/** Ночной замер за выбранный день фактически сделан на следующую календарную дату. */
fun pressureDateTime(day: LocalDate, time: LocalTime): LocalDateTime =
    (if (time.hour < PRESSURE_DAY_START_HOUR) day.plusDays(1) else day).atTime(time)

/** Таблица и журнал используют одни и те же замеры, включая ночные до 06:00. */
fun pressureTable(
    entries: List<TrackerEntry>,
    zone: ZoneId = ZoneId.systemDefault(),
    dividers: List<PressureDivider> = emptyList(),
): List<PressureDay> {
    val byDay = entries.sortedWith(compareBy({ it.atMillis }, { it.id }))
        .groupBy { pressureDate(Instant.ofEpochMilli(it.atMillis).atZone(zone).toLocalDateTime()) }
    val boundaries = dividers.groupBy { LocalDate.ofEpochDay(it.dayEpochDay) }
    return (byDay.keys + boundaries.keys).sortedDescending().map { date ->
        val eveningStart = date.atTime(PRESSURE_EVENING_START_HOUR, 0).atZone(zone).toInstant().toEpochMilli()
        val (morning, evening) = byDay[date].orEmpty().partition { it.atMillis < eveningStart }
        PressureDay(date, morning, evening, boundaries[date].orEmpty())
    }
}

fun averagePressure(cells: List<PressureCell>): PressureCell? {
    if (cells.isEmpty()) return null
    return PressureCell(
        systolic = cells.map { it.systolic }.average().roundToInt(),
        diastolic = cells.map { it.diastolic }.average().roundToInt(),
        pulse = cells.mapNotNull { it.pulse }.takeIf { it.isNotEmpty() }?.average()?.roundToInt(),
    )
}

private fun averageCell(entries: List<TrackerEntry>): PressureCell? = averagePressure(
    entries.mapNotNull { entry ->
        entry.diastolic?.let { PressureCell(entry.value.roundToInt(), it, entry.pulse) }
    },
)
