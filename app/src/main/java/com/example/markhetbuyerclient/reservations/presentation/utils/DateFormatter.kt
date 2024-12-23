package com.example.markhetbuyerclient.reservations.presentation.utils

import java.text.SimpleDateFormat
import java.util.*

fun getFriendlyDate(dateString: String): String {
	val inputFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
	val outputFormat = SimpleDateFormat("EEEE, d'th' MMM", Locale.getDefault()) // Default format for fallback
	val ordinalSuffixes = arrayOf("th", "st", "nd", "rd", "th", "th", "th", "th", "th", "th")
	try {
		val date = inputFormat.parse(dateString)
		val calendar = Calendar.getInstance()
		val today = Calendar.getInstance()
		
		// Compare with today and tomorrow
		if (date != null) {
			calendar.time = date
			val dayDifference = (calendar.timeInMillis - today.timeInMillis) / (1000 * 60 * 60 * 24)
			
			return when (dayDifference) {
				0L -> "Today"
				1L -> "Tomorrow"
				else -> {
					// Fallback to formatted date with ordinal suffix
					val dayOfMonth = calendar.get(Calendar.DAY_OF_MONTH)
					val suffixIndex = if (dayOfMonth in 11..13) 0 else dayOfMonth % 10
					val suffix = ordinalSuffixes[suffixIndex]
					val dayOfWeek = SimpleDateFormat("EEEE", Locale.getDefault()).format(date)
					val monthAndDay = SimpleDateFormat("d MMM", Locale.getDefault()).format(date)
					"$dayOfWeek, $dayOfMonth$suffix $monthAndDay"
				}
			}
		}
	} catch (e: Exception) {
		e.printStackTrace()
	}
	return dateString // Return the original if parsing fails
}
