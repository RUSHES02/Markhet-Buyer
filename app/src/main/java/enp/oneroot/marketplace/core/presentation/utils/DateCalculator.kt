package enp.oneroot.marketplace.core.presentation.utils

import java.time.LocalDate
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
		val formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd")
		val today = LocalDate.now() // Get today's date
		val newDate = today.plusDays(daysToAdd) // Add specified days
		return newDate.format(formatter) // Format the result
	}
}