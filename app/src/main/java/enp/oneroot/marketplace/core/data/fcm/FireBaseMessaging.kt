package enp.oneroot.marketplace.core.data.fcm

import android.Manifest
import android.app.ActivityManager
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.app.TaskStackBuilder
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import androidx.core.app.ActivityCompat
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.net.toUri
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage
import enp.oneroot.marketplace.MainActivity
import enp.oneroot.marketplace.R

class MyFirebaseMessagingService : FirebaseMessagingService() {

    override fun onMessageReceived(remoteMessage: RemoteMessage) {
        super.onMessageReceived(remoteMessage)
        val deepLink: String? = remoteMessage.data["link"]
        showNotification(
            context = this,
            title = remoteMessage.notification?.title ?: "Notification",
            message = remoteMessage.notification?.body ?: "",
            deepLink = deepLink
        )
    }
    
    private fun handleDeepLink(deepLink: String) {
        val intent: Intent = Intent(Intent.ACTION_VIEW, Uri.parse(deepLink))
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        startActivity(intent)
    }
    
    override fun onNewToken(token: String) {
        super.onNewToken(token)
        val intent = Intent("NEW_TOKEN_ACTION")
        intent.putExtra("token", token)
        sendBroadcast(intent)
    }

    fun showNotification(
        context: Context,
        title: String,
        message: String,
        deepLink: String? = null
    ) {
        val channelId = "default_channel_id"
        val intent = Intent(context, MainActivity::class.java).apply {
            action = Intent.ACTION_VIEW
            data = "https://oneroot.farm/buyer/crop/97a3124b-c173-417c-8610-b1f840157835".toUri()
//            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        }
        val pendingIntent = TaskStackBuilder.create(context).run {
            addNextIntentWithParentStack(intent)
            getPendingIntent(
                0,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )
        }
        
//        val pendingIntent: PendingIntent = PendingIntent.getActivity(
//            context,
//            0,
//            intent,
//            PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
//        )

        val notificationBuilder = NotificationCompat.Builder(context, channelId)
            .setSmallIcon(R.drawable.img_markhet)
            .setContentTitle(title)
            .setContentText(message)
            .setContentIntent(pendingIntent)
            .setAutoCancel(true)
            .setPriority(NotificationCompat.PRIORITY_MAX)
        
        val notificationManager = NotificationManagerCompat.from(context)
        val channel = NotificationChannel(
            channelId,
            "Default Channel",
            NotificationManager.IMPORTANCE_DEFAULT
        )
        notificationManager.createNotificationChannel(channel)
	    if (ActivityCompat.checkSelfPermission(
            this,
            Manifest.permission.POST_NOTIFICATIONS
        ) != PackageManager.PERMISSION_GRANTED
	    ) {
		    return
	    }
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