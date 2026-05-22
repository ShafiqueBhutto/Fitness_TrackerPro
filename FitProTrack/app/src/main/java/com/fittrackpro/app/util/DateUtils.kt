package com.fittrackpro.app.util

import java.time.LocalDate
import java.time.format.DateTimeFormatter

object DateUtils {
    private val formatter: DateTimeFormatter = DateTimeFormatter.ISO_LOCAL_DATE

    fun today(): String = LocalDate.now().format(formatter)

    fun daysAgo(days: Long): String = LocalDate.now().minusDays(days).format(formatter)

    fun startOfWeek(): String {
        val today = LocalDate.now()
        return today.minusDays((today.dayOfWeek.value - 1).toLong()).format(formatter)
    }
}
