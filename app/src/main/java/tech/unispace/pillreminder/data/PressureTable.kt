package tech.unispace.pillreminder.data

import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId
import kotlin.math.roundToInt

data class PressureCell(val systolic: Int, val diastolic: Int, val pulse: Int?)

data class PressureDay(val date: LocalDate, val morning: PressureCell?, val evening: PressureCell?)

const val PRESSURE_MORNING_END_HOUR = 12
const val PRESSURE_EVENING_START_HOUR = 18
const val PRESSURE_NIGHT_END_HOUR = 5

private enum class Period { MORNING, EVENING }

fun pressureTable(entries: List<TrackerEntry>, zone: ZoneId = ZoneId.systemDefault()): List<PressureDay> {
    val byDayAndPeriod = entries.filter { it.diastolic != null }.mapNotNull { entry ->
        val at = Instant.ofEpochMilli(entry.atMillis).atZone(zone).toLocalDateTime()
        when {
            at.hour < PRESSURE_NIGHT_END_HOUR -> Triple(at.toLocalDate().minusDays(1), Period.EVENING, entry)
            at.hour < PRESSURE_MORNING_END_HOUR -> Triple(at.toLocalDate(), Period.MORNING, entry)
            at.hour >= PRESSURE_EVENING_START_HOUR -> Triple(at.toLocalDate(), Period.EVENING, entry)
            else -> null
        }
    }.groupBy({ it.first to it.second }, { it.third })

    return byDayAndPeriod.keys.map { it.first }.distinct().sortedDescending().map { date ->
        PressureDay(
            date = date,
            morning = byDayAndPeriod[date to Period.MORNING]?.let(::averageCell),
            evening = byDayAndPeriod[date to Period.EVENING]?.let(::averageCell),
        )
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
    entries.map { PressureCell(it.value.roundToInt(), it.diastolic!!, it.pulse) },
)
