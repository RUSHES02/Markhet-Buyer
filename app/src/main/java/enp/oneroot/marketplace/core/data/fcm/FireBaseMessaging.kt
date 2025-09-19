package enp.oneroot.marketplace.core.data.fcm

import android.Manifest
import android.app.PendingIntent
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.util.Log
import androidx.compose.ui.text.toLowerCase
import androidx.core.app.ActivityCompat
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.net.toUri
import com.clevertap.android.sdk.CleverTapAPI
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage
import enp.oneroot.marketplace.R
import java.util.Locale
import java.util.UUID

/**
 * MyFirebaseMessagingService
 *
 * This class handles Firebase Cloud Messaging (FCM) messages received by the application.
 * It extends FirebaseMessagingService to override methods for handling incoming messages and new registration tokens.
 */
class MyFirebaseMessagingService : FirebaseMessagingService() {

    /**
     * This function is called when a new FCM (Firebase Cloud Messaging) message is received.
     *
     * It extracts the data payload from the message, logs the deep link (if present),
     * and then triggers the display of a notification with the provided title, message, and deep link.
     * Data play load is used instead of notification play load so that the data passed from the server can be
     * processed in all states(foreground, background, killed) of the app.
     *
     * @param remoteMessage The RemoteMessage object containing the data payload and other message details.
     *
     * The function performs the following actions:
     * 1. **Calls the superclass implementation:** `super.onMessageReceived(remoteMessage)` ensures any default
     *    processing by the parent class is also executed.
     * 2. **Extracts the deep link:** It attempts to retrieve a deep link URL from the message's data
     *    payload using the key "link".
     * 3. **Logs the deep link:** If a deep link is found, it logs it to the console for debugging purposes
     *    using the tag "FCM".
     * 4. **Constructs the notification data:** It extracts the notification's title and message from the
     *    data payload using the keys "title" and "body", respectively. If these keys are not present, default
     *    values ("Markhet Buyer" for title and "Missed to check the app" for message) are used.
     * 5. **Displays the notification:** It calls the `showNotification` function, passing the extracted
     *    title, message, and deep link.
     *
     * @see showNotification
     */
    override fun onMessageReceived(remoteMessage: RemoteMessage) {
        super.onMessageReceived(remoteMessage)
        
        // Check if it's from CleverTap
        if (remoteMessage.data.isNotEmpty()) {
            val extras = Bundle()
            Log.d("FCM","${remoteMessage.data}")
            for ((key, value) in remoteMessage.data) {
                extras.putString(key, value)
            }

            // Process CleverTap Push Notification to avoid duplicates
            CleverTapAPI.processPushNotification(applicationContext, extras)

            // Manually process non-CleverTap notifications
            val deepLink: String? = remoteMessage.data["wzrk_dl"] ?: remoteMessage.data["link"]
            val page = remoteMessage.data["page"]
            val channel = remoteMessage.data["wzrk_cid"] ?: "default"
            val notificationRoute = "https://oneroot.farm/buyer/" +
                    when(page?.uppercase(Locale.ROOT)){
                        "HOME" -> NotificationRoutes.HOME
                        "PRICE" -> NotificationRoutes.PRICE
                        "PROFILE" -> NotificationRoutes.PROFILE
                        "CALLS" -> NotificationRoutes.CALLS
                        "BOOKINGS" -> NotificationRoutes.BOOKINGS
                        "ORDER" -> NotificationRoutes.ORDER
                        else -> NotificationRoutes.HOME
                    }
            Log.d("FCM", "Page: $page")
            Log.d("FCM", "NotificationRoute: $notificationRoute")
            showNotification(
                title = remoteMessage.data["nt"] ?: remoteMessage.data["title"] ?: "Markhet Buyer",
                message = remoteMessage.data["nm"] ?: remoteMessage.data["body"] ?: "Missed to check the app",
                deepLink = if(deepLink != null) deepLink else notificationRoute,
                channel = channel
            )
        }
    }
    
    /**
     * This class extends FirebaseMessagingService and handles the reception of new registration tokens.
     */
    override fun onNewToken(token: String) {
        super.onNewToken(token)
        CleverTapAPI.getDefaultInstance(applicationContext)?.pushFcmRegistrationId(token, true)
        val intent = Intent("NEW_TOKEN_ACTION")
        intent.putExtra("token", token)
        sendBroadcast(intent)
    }

    /**
     * Displays a notification to the user.
     *
     * This function creates and shows a notification with the specified title and message.
     * It also handles deep linking if a deepLink URL is provided.
     *
     * @param title The title of the notification.
     * @param message The main message content of the notification.
     * @param deepLink (Optional) A deep link URL that will be opened when the notification is tapped.
     *                 If null, tapping the notification will not open a deep link.
     *
     * @throws SecurityException if the app does not have the POST_NOTIFICATIONS permission. It is checked before posting the notification.
     *
     * The function performs the following actions:
     *  1. Creates an intent for opening the deep link (if provided) or launching the app.
     *  2. Creates a PendingIntent to be executed when the notification is tapped.
     *  3. Builds the notification using NotificationCompat.Builder, setting properties like:
     *      - Small icon
     *      - Title
     *      - Message
     *      - Content intent (the PendingIntent)
     *      - Auto-cancel (the notification is dismissed when tapped)
     *      - Priority (set to maximum)
     *  4. Retrieves the NotificationManagerCompat to manage notifications.
     *  5. Checks for the POST_NOTIFICATIONS permission. If not granted, the function returns early and no notification is posted.
     *  6. Posts the notification using the NotificationManagerCompat.
     *
     * **Note:** This function assumes that a notification channel with the ID "default_channel_id"
     * already exists. You need to create this channel in your application's code during initialization.
     *
     * **Note:** This function assumes that `this` refers to a Context instance
     *
     */
    fun showNotification(
        title: String,
        message: String,
        deepLink: String? = null,
        channel: String
    ) {
        Log.d("FCM", "Received DeepLink: $deepLink")

        val channelId = when(channel.lowercase(Locale.ROOT)){
            "default" -> NotiChannel.Default().channelId
            "harvest" -> NotiChannel.Harvest().channelId
            "price" -> NotiChannel.MarketPrice().channelId
            "engage" -> NotiChannel.Engage().channelId
            "conversation" -> NotiChannel.Conversation().channelId
            "surveys" -> NotiChannel.Surveys().channelId
            "updates" -> NotiChannel.Updates().channelId
            else -> NotiChannel.Default().channelId
        }

        val intent = Intent(Intent.ACTION_VIEW).apply {
            data = deepLink?.toUri()
            setPackage(packageName)
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_SINGLE_TOP
        }
        val requestCode = (System.currentTimeMillis() % Int.MAX_VALUE).toInt()
        
        val pendingIntent = PendingIntent.getActivity(
            this,
            requestCode,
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
        val notificationId = UUID.randomUUID().hashCode()
        notificationManager.notify(notificationId, notificationBuilder.build())
    }
}