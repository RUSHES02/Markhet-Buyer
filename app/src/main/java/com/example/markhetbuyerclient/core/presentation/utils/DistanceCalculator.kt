package com.example.markhetbuyerclient.core.presentation.utils

import com.example.markhetbuyerclient.home.domain.modal.Coordinates
import java.math.BigDecimal
import java.math.RoundingMode
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.sin
import kotlin.math.sqrt

object DistanceCalculator {
	fun haversine(farmerCoordinates: Coordinates, buyerCoordinates: Coordinates): Double {
		val R = 6371.0 // Radius of the Earth in kilometers
		val dLat = Math.toRadians(buyerCoordinates.latitude - farmerCoordinates.latitude)
		val dLon = Math.toRadians(buyerCoordinates.longitude - farmerCoordinates.longitude)
		val a = sin(dLat / 2) * sin(dLat / 2) +
			cos(Math.toRadians(farmerCoordinates.latitude)) * cos(Math.toRadians(buyerCoordinates.latitude)) *
			sin(dLon / 2) * sin(dLon / 2)
		val c = 2 * atan2(sqrt(a), sqrt(1 - a))
		return R * c // Distance in kilometers
	}
	
	fun Double.roundToTwoDecimalPlaces(): Double {
		return BigDecimal(this).setScale(2, RoundingMode.HALF_UP).toDouble()
	}
}