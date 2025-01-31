package enp.oneroot.marketplace.core.presentation.utils

import enp.oneroot.marketplace.home.domain.modal.Coordinates
import java.math.BigDecimal
import java.math.RoundingMode
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.pow
import kotlin.math.sin
import kotlin.math.sqrt

object DistanceCalculator {
	fun haversine(farmerCoordinates: Coordinates, buyerCoordinates: Coordinates): Double {
		val earthRadiusKm = 6371.0
		val deltaLat = Math.toRadians(buyerCoordinates.latitude - farmerCoordinates.latitude)
		val deltaLon = Math.toRadians(buyerCoordinates.longitude - farmerCoordinates.longitude)
		val farmerLatRad = Math.toRadians(farmerCoordinates.latitude)
		val buyerLatRad = Math.toRadians(buyerCoordinates.latitude)
		val a = sin(deltaLat / 2).pow(2) +
			cos(farmerLatRad) * cos(buyerLatRad) * sin(deltaLon / 2).pow(2)
		val c = 2 * atan2(sqrt(a), sqrt(1 - a))
		return earthRadiusKm * c
	}
	
	fun Double.roundToTwoDecimalPlaces(): Double {
		return BigDecimal(this).setScale(2, RoundingMode.HALF_UP).toDouble()
	}
}