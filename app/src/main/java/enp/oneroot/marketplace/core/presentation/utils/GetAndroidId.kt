package enp.oneroot.marketplace.core.presentation.utils

import android.content.Context
import android.provider.Settings
import com.google.firebase.messaging.FirebaseMessaging
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException
import kotlin.coroutines.suspendCoroutine

object ChatHelper {
	fun getAndroidId(context: Context): String {
		return Settings.Secure.getString(context.contentResolver, Settings.Secure.ANDROID_ID)
	}
	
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
