package enp.oneroot.marketplace.core.data.fcm

import android.app.ActivityManager
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Intent
import android.net.Uri
import android.util.Log
import androidx.core.app.NotificationCompat
import androidx.core.app.TaskStackBuilder
import androidx.core.net.toUri
import enp.oneroot.marketplace.MainActivity
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage
import enp.oneroot.marketplace.R

class MyFirebaseMessagingService : FirebaseMessagingService() {

    override fun onMessageReceived(remoteMessage: RemoteMessage) {
        super.onMessageReceived(remoteMessage)
        Log.d("FCM", "From: ${remoteMessage}")
        if (isAppInForeground()) {
            Log.d("FCM", "Foreground Notification: title => ${remoteMessage.notification?.title}")
            Log.d("FCM", "Foreground Notification: body => ${remoteMessage.notification?.body}")
            if (remoteMessage.getData().isNotEmpty()) {
                val deepLink: String? = remoteMessage.getData().get("link").toString()
                if (deepLink != null) {
                    handleDeepLink(deepLink)
                }
            }
        } else {
            // If the app is in the background, show a system notification
            remoteMessage.notification?.let {
                Log.d("FCM", "Message Notification Body: ${it.body}")
                if (remoteMessage.getData().isNotEmpty()) {
                    val deepLink: String? = remoteMessage.getData().get("link").toString()
                    showNotification(
                        title = it.title ?: "Notification",
                        message = it.body ?: "",
                        deepLink = deepLink
                    )

                }else {
                    showNotification(it.title ?: "Notification", it.body ?: "")
                }
            }
        }
    }
    
    private fun handleDeepLink(deepLink: String) {
        val intent: Intent = Intent(Intent.ACTION_VIEW, Uri.parse(deepLink));
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(intent);
    }
    
    override fun onNewToken(token: String) {
        super.onNewToken(token)
        Log.d("FCM", "Refreshed token: $token")
        // Send token to your server
        val intent = Intent("NEW_TOKEN_ACTION")
        intent.putExtra("token", token)
        sendBroadcast(intent)
    }

    fun showNotification(
        title: String,
        message: String,
        deepLink: String? = null
    ) {
        val intent = Intent(this, MainActivity::class.java).apply {
            data = deepLink?.toUri()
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