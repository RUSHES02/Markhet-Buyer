package com.example.markhetbuyerclient.core.data.local

import android.content.Context
import androidx.core.content.edit
import com.example.markhetbuyerclient.home.domain.modal.Coordinates

class BuyerCoordinateManager(
	private val context: Context
) {
	
	private val TAG = "BuyerCoordinate"
	private val sharedPreferences = context.getSharedPreferences(
		BUYER_COORD_MANAGER, Context.MODE_PRIVATE
	)
	
	fun getCoordinates(): Coordinates {
		val latitude = sharedPreferences.getString(LATITUDE, null)
		val longitude = sharedPreferences.getString(LONGITUDE, null)
		return Coordinates(
			latitude = latitude!!.toDouble(),
			longitude = longitude!!.toDouble()
		)
	}
	
	suspend fun saveCoordinates(
		latitude: Double,
		longitude: Double,
	) {
		sharedPreferences.edit {
			putString(LATITUDE, latitude.toString())
			putString(LONGITUDE, longitude.toString())
		}
	}
	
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