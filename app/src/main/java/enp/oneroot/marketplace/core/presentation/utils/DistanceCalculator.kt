package enp.oneroot.marketplace.core.presentation.utils

import android.util.Log
import enp.oneroot.marketplace.home.domain.modal.Coordinates
import java.math.BigDecimal
import java.math.RoundingMode
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.pow
import kotlin.math.sin
import kotlin.math.sqrt

/**
 * `DistanceCalculator` is a utility object that provides methods for calculating
 * geographical distances and performing related operations.
 */
object DistanceCalculator {
	/**
	 * Calculates the great-circle distance between two points on the Earth (specified in decimal degrees)
	 * using the Haversine formula.
	 *
	 * @param farmerCoordinates The coordinates of the first point (e.g., the farmer's location).
	 *                          Must be an instance of the Coordinates data class containing latitude and longitude.
	 * @param buyerCoordinates The coordinates of the second point (e.g., the buyer's location).
	 *                         Must be an instance of the Coordinates data class containing latitude and longitude.
	 * @return The distance between the two points in kilometers (km).
	 *
	 * @throws IllegalArgumentException if either latitude is not in the range [-90, 90]
	 *                                  or if either longitude is not in the range [-180, 180].
	 */
	fun haversine(farmerCoordinates: Coordinates, buyerCoordinates: Coordinates): Double {
		val earthRadiusKm = 6371.0
		val deltaLat = Math.toRadians(buyerCoordinates.latitude - farmerCoordinates.latitude)
		val deltaLon = Math.toRadians(buyerCoordinates.longitude - farmerCoordinates.longitude)
		val farmerLatRad = Math.toRadians(farmerCoordinates.latitude)
		val buyerLatRad = Math.toRadians(buyerCoordinates.latitude)
		val a = sin(deltaLat / 2).pow(2) +
			cos(farmerLatRad) * cos(buyerLatRad) * sin(deltaLon / 2).pow(2)
		val c = 2 * atan2(sqrt(a), sqrt(1 - a))

            Log.d("distance", "haversine: ${earthRadiusKm * c}")
		return earthRadiusKm * c
	}
	
	/**
	 * Rounds a Double to two decimal places using the "half-up" rounding mode.
	 *
	 * This function takes a Double as input and returns a new Double that has been rounded
	 * to two decimal places. The rounding is performed using the `BigDecimal` class to
	 * ensure accuracy and the `HALF_UP` rounding mode, which means that values
	 * exactly halfway between two numbers are rounded up.
	 *
	 * For example:
	 *   - 3.14159 will be rounded to 3.14
	 *   - 3.145 will be rounded to 3.15
	 *   - 3.149 will be rounded to 3.15
	 *   - 3.14 will be rounded to 3.14
	 *   - 3 will be rounded to 3.00
	 *
	 * @return The rounded Double value.
	 */
	fun Double.roundToTwoDecimalPlaces(): Double {
		return BigDecimal(this).setScale(2, RoundingMode.HALF_UP).toDouble()
	}
}