package com.example.markhetbuyerclient.core.data.fcm

import android.app.ActivityManager
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Intent
import android.util.Log
import androidx.core.app.NotificationCompat
import androidx.core.app.TaskStackBuilder
import androidx.core.net.toUri
import com.example.markhetbuyerclient.MainActivity
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage
import com.example.markhetbuyerclient.R

class MyFirebaseMessagingService : FirebaseMessagingService() {

    override fun onMessageReceived(remoteMessage: RemoteMessage) {
        super.onMessageReceived(remoteMessage)
        Log.d("FCM", "From: ${remoteMessage.from}")

        // Check if the app is in the foreground
        if (isAppInForeground()) {
            Log.d("FCM", "Foreground Notification: title => ${remoteMessage.notification?.title}")
            Log.d("FCM", "Foreground Notification: body => ${remoteMessage.notification?.body}")
        } else {
            // If the app is in the background, show a system notification
            remoteMessage.notification?.let {
                Log.d("FCM", "Message Notification Body: ${it.body}")
                showNotification(it.title ?: "Notification", it.body ?: "")
            }
        }
    }

    override fun onNewToken(token: String) {
        super.onNewToken(token)
        Log.d("FCM", "Refreshed token: $token")
        // Send token to your server
        val intent = Intent("NEW_TOKEN_ACTION")
        intent.putExtra("token", token)
        sendBroadcast(intent) // Broadcast the token
    }

    fun showNotification(title: String, message: String) {
        val intent = Intent(this, MainActivity::class.java).apply {
            data = "https://oneroot.farm/".toUri()
        }
        val pendingIntent = TaskStackBuilder.create(this).run {
            addNextIntentWithParentStack(intent)
            getPendingIntent(0, PendingIntent.FLAG_IMMUTABLE)
        }

        val notificationBuilder = NotificationCompat.Builder(this, "default_channel_id")
            .setContentTitle(title)
            .setContentText(message)
            .setAutoCancel(true)
            .setSmallIcon(R.drawable.ic_ten_coconut)
            .setPriority(NotificationCompat.PRIORITY_MAX)
            .setContentIntent(pendingIntent)

        val notificationManager = getSystemService(NOTIFICATION_SERVICE) as NotificationManager
        notificationManager.notify(0, notificationBuilder.build())
    }

    // Utility function to check if the app is in the foreground
    private fun isAppInForeground(): Boolean {
        val activityManager = getSystemService(ACTIVITY_SERVICE) as ActivityManager
        val appProcesses = activityManager.runningAppProcesses ?: return false
        for (appProcess in appProcesses) {
            if (appProcess.processName == packageName &&
                appProcess.importance == ActivityManager.RunningAppProcessInfo.IMPORTANCE_FOREGROUND) {
                return true
            }
        }
        return false
    }
}