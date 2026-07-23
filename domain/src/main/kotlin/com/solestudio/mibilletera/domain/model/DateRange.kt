package com.solestudio.mibilletera.domain.model

import java.time.LocalDate

/**
 * Inclusive date range used for history filters and dashboard metrics
 * (today, week, month, year, custom).
 */
data class DateRange(val start: LocalDate, val end: LocalDate) {

    init {
        require(!start.isAfter(end)) { "start ($start) must not be after end ($end)" }
    }

    operator fun contains(date: LocalDate): Boolean = !date.isBefore(start) && !date.isAfter(end)

    companion object {
        fun today(referenceDate: LocalDate = LocalDate.now()) = DateRange(referenceDate, referenceDate)

        fun currentWeek(referenceDate: LocalDate = LocalDate.now()): DateRange {
            val start = referenceDate.minusDays((referenceDate.dayOfWeek.value - 1).toLong())
            return DateRange(start, start.plusDays(6))
        }

        fun currentMonth(referenceDate: LocalDate = LocalDate.now()): DateRange {
            val start = referenceDate.withDayOfMonth(1)
            return DateRange(start, start.plusMonths(1).minusDays(1))
        }

        fun currentYear(referenceDate: LocalDate = LocalDate.now()): DateRange {
            val start = referenceDate.withDayOfYear(1)
            return DateRange(start, start.plusYears(1).minusDays(1))
        }
    }
}
