package enp.oneroot.marketplace.core.presentation.utils

import java.time.LocalDate
import java.time.ZoneOffset
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoUnit

object DateCalculator {
	
	fun daysBefore(dateString: String): Long {
		val formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'")
		val givenDate = LocalDate.parse(dateString, formatter)
		val today = LocalDate.now()
		return ChronoUnit.DAYS.between(givenDate, today)
	}
	
	fun daysLeft(targetDate: String): Long {
		val formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd")
		val target = LocalDate.parse(targetDate, formatter)
		val today = LocalDate.now()
		return ChronoUnit.DAYS.between(today, target)
	}

    fun addDaysToToday(daysToAdd: Long): String {
        val today = LocalDate.now() // today's date
        val newDate = today.plusDays(daysToAdd) // add days

        // Build ZonedDateTime at 10:00 UTC
        val zonedDateTime = newDate
            .atTime(10, 0) // 10:00:00
            .atZone(ZoneOffset.UTC) // force UTC zone

        // Format as ISO-8601 with Z
        return DateTimeFormatter.ISO_INSTANT.format(zonedDateTime)
    }
}