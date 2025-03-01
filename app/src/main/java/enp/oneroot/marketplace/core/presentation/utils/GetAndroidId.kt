package enp.oneroot.marketplace.core.presentation.utils

import android.content.Context
import android.provider.Settings
import com.google.firebase.messaging.FirebaseMessaging
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException
import kotlin.coroutines.suspendCoroutine

object ChatHelper {
	/**
	 * Retrieves the Android ID of the device.
	 *
	 * The Android ID is a 64-bit number (expressed as a hexadecimal string) that is randomly
	 * generated when the user first sets up the device and should remain constant for the lifetime
	 * of the user's device. The value may change if a factory reset is performed on the device.
	 *
	 * @param context The application context.
	 * @return The Android ID as a hexadecimal string, or null if not available.
	 * @throws SecurityException if the caller does not have the permission to access the setting.
	 */
	fun getAndroidId(context: Context): String {
		return Settings.Secure.getString(context.contentResolver, Settings.Secure.ANDROID_ID)
	}
	
	/**
	 * Retrieves the FCM (Firebase Cloud Messaging) token for the current device.
	 *
	 * This function suspends the coroutine until the FCM token is successfully retrieved
	 * or an error occurs.
	 *
	 * @return The FCM token as a String.
	 * @throws Exception If there is an error retrieving the token. The exception might be the
	 * exception returned by Firebase, or a generic "Unknown error" if no specific exception
	 * is provided by Firebase.
	 */
	suspend fun getFcmToken(): String {
		return suspendCoroutine { continuation ->
			FirebaseMessaging.getInstance().token.addOnCompleteListener { task ->
				if (task.isSuccessful) {
					val token = task.result
					continuation.resume(token) // Resume coroutine with the token
				} else {
					continuation.resumeWithException(task.exception ?: Exception("Unknown error"))
				}
			}
		}
	}
	
}
