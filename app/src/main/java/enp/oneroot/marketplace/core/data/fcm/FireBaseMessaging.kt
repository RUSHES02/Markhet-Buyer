package enp.oneroot.marketplace.core.data.fcm

import android.Manifest
import android.app.PendingIntent
import android.content.Intent
import android.content.pm.PackageManager
import android.util.Log
import androidx.core.app.ActivityCompat
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.net.toUri
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage
import enp.oneroot.marketplace.R

class MyFirebaseMessagingService : FirebaseMessagingService() {

    override fun onMessageReceived(remoteMessage: RemoteMessage) {
        super.onMessageReceived(remoteMessage)
        val deepLink: String? = remoteMessage.data["link"]
        Log.d("FCM", "Received DeepLink: $deepLink")
        
        showNotification(
//            title = remoteMessage.data["title"]?: "Notification",
//            message = remoteMessage.data["body"] ?: "Abhijaan",
            title = remoteMessage.data["title"] ?: "Markhet Buyer",
            message = remoteMessage.data["body"] ?: "Missed to check the app",
            deepLink = deepLink
        )
    }
    
    override fun onNewToken(token: String) {
        super.onNewToken(token)
        val intent = Intent("NEW_TOKEN_ACTION")
        intent.putExtra("token", token)
        sendBroadcast(intent)
    }

    fun showNotification(
        title: String,
        message: String,
        deepLink: String? = null
    ) {
        Log.d("FCM", "Received DeepLink: $deepLink")
        val channelId = "default_channel_id"
        val intent = Intent(Intent.ACTION_VIEW).apply {
            data = deepLink?.toUri()
            setPackage(packageName)
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_SINGLE_TOP
        }
        
        val pendingIntent = PendingIntent.getActivity(
            this,
            0,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        
        val notificationBuilder = NotificationCompat.Builder(this, channelId)
            .setSmallIcon(R.drawable.img_markhet)
            .setContentTitle(title)
            .setContentText(message)
            .setContentIntent(pendingIntent)
            .setAutoCancel(true)
            .setPriority(NotificationCompat.PRIORITY_MAX)
        
        val notificationManager = NotificationManagerCompat.from(this)
            if (ActivityCompat.checkSelfPermission(
                    this,
                    Manifest.permission.POST_NOTIFICATIONS
                ) != PackageManager.PERMISSION_GRANTED
            ) {
                return
            }
            notificationManager.notify(0, notificationBuilder.build())
    }
}
