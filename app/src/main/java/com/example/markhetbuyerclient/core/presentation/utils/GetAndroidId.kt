package com.example.markhetbuyerclient.core.presentation.utils

import android.content.Context
import android.provider.Settings
import android.util.Log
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
					Log.d("FirebaseToken", "Token: $token")
					continuation.resume(token) // Resume coroutine with the token
				} else {
					Log.e("CHAT HELPER", "Fetching FCM registration token failed", task.exception)
					continuation.resumeWithException(task.exception ?: Exception("Unknown error"))
				}
			}
		}
	}
	
}
