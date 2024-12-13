package com.example.markhetbuyerclient.core.data.local

import android.content.Context
import android.util.Log
import androidx.core.content.edit

class LastSessionManager(
	private val context: Context
) {
	
	private val TAG = "LAST SESSION"
	private val sharedPreferences = context.getSharedPreferences(
		LAST_SESSION_MANAGER, Context.MODE_PRIVATE
	)
	
	fun getLastSession(): String? = sharedPreferences.getString(LAST_SESSION, null).apply {
		Log.d(TAG, "getLastSession: $this")
	}
	
	suspend fun saveLastSession(
		lastSession: String,
	) {
		sharedPreferences.edit {
			putString(LAST_SESSION, lastSession.toString())
		}
	}
	
	fun clearCropType() {
		sharedPreferences.edit {
			remove(LAST_SESSION)
		}
	}
	
	companion object {
		const val LAST_SESSION_MANAGER = "lat_session_manager"
		const val LAST_SESSION = "crop_type"
	}
}