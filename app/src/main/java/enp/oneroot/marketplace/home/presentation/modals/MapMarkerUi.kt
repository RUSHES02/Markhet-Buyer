package enp.oneroot.marketplace.home.presentation.modals

/**
 * Represents a map marker's UI data.
 *
 * This data class holds information necessary to display a marker on a map, including its
 * location, association with a crop, and relevant details like distance and quantity.
 *
 * @property cropId The unique identifier of the crop associated with this marker.
 * @property latitude The latitude coordinate of the marker's location.
 * @property longitude The longitude coordinate of the marker's location.
 * @property distance A string representation of the distance to the marker.
 *                    The format of this string is not enforced here and should be
 *                    handled by UI layer mapper which would be crop specific.
 * @property qty A string representation of the quantity associated with the marker.
 *                Defaults to "----" if no quantity is provided. The format of the qty string
 *                is not enforced here and should be handled by UI layer mapper which would be crop specific.
 */
data class MapMarkerUi(
	val cropId: String,
	val latitude: Double,
	val longitude: Double,
	val distance: String,
	val farmerId: String,
	val qty: String = "----"
)
