package enp.oneroot.marketplace.core.data.local

import android.content.Context
import androidx.core.content.edit
import enp.oneroot.marketplace.home.domain.modal.Coordinates

/**
 * Manages the storage and retrieval of the buyer's geographical coordinates (latitude and longitude).
 *
 * This class utilizes SharedPreferences to persist the buyer's coordinates locally on the device.
 * It provides methods to save, retrieve, and clear these coordinates.
 *
 * @property context The application context, used to access SharedPreferences.
 */
class BuyerCoordinateManager(
	private val context: Context
) {
	private val sharedPreferences = context.getSharedPreferences(
		BUYER_COORD_MANAGER, Context.MODE_PRIVATE
	)
	
	// Retrieve the last saved coordinates
	fun getCoordinates(): Coordinates {
		val latitude = sharedPreferences.getString(LATITUDE, null)
		val longitude = sharedPreferences.getString(LONGITUDE, null)
		return Coordinates(
			latitude = latitude?.toDouble() ?: 0.0,
			longitude = longitude?.toDouble() ?: 0.0
		)
	}
	
	// Sav the coordinates
	suspend fun saveCoordinates(
		latitude: Double,
		longitude: Double,
	) {
		sharedPreferences.edit {
			putString(LATITUDE, latitude.toString())
			putString(LONGITUDE, longitude.toString())
		}
	}
	
	// Delete the coordinates
	fun clearCoordinates() {
		sharedPreferences.edit {
			remove(LATITUDE)
			remove(LONGITUDE    )
		}
	}
	
	companion object {
		const val BUYER_COORD_MANAGER = "buyer_coordinate_manager"
		const val LATITUDE = "latitude"
		const val LONGITUDE = "longitude"
	}
}