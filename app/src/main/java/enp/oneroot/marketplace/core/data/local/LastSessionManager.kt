package enp.oneroot.marketplace.core.data.local

import android.content.Context
import android.util.Log
import androidx.core.content.edit

/**
 * Manages the storage and retrieval of the last session string using SharedPreferences.
 *
 * This class provides methods to:
 * - Retrieve the last saved session.
 * - Save a new session string.
 * - Clear the stored session data.
 *
 * The session data is stored in SharedPreferences with the key `lat_session_manager`.
 * The specific session string is stored under the key `crop_type`.
 *
 * @property context The application context used to access SharedPreferences.
 */
class LastSessionManager(
	private val context: Context
) {
	
	private val TAG = "LAST SESSION"
	private val sharedPreferences = context.getSharedPreferences(
		LAST_SESSION_MANAGER, Context.MODE_PRIVATE
	)
	
	// Getters and Setters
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
	
	fun clearLastSession() {
		sharedPreferences.edit {
			remove(LAST_SESSION)
		}
	}
	
	companion object {
		const val LAST_SESSION_MANAGER = "lat_session_manager"
		const val LAST_SESSION = "crop_type"
	}
}