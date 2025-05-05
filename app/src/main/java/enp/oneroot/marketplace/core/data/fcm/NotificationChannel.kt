package enp.oneroot.marketplace.core.data.fcm

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context

fun Context.createDefaultNotificationChannel() {
    val channel = NotiChannel.Default()
    val importance = NotificationManager.IMPORTANCE_DEFAULT
    val defaultChannel = NotificationChannel(channel.channelId, channel.name, importance).apply {
        description = channel.description
    }
    val notificationManager: NotificationManager =
        getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
    notificationManager.createNotificationChannel(defaultChannel)
}

fun Context.createHarvestNotificationChannel() {
    val channel = NotiChannel.Harvest()
    val importance = NotificationManager.IMPORTANCE_DEFAULT
    val defaultChannel = NotificationChannel(channel.channelId, channel.name, importance).apply {
        description = channel.description
    }
    val notificationManager: NotificationManager =
        getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
    notificationManager.createNotificationChannel(defaultChannel)
}

fun Context.createMarketPriceNotificationChannel() {
    val channel = NotiChannel.MarketPrice()
    val importance = NotificationManager.IMPORTANCE_DEFAULT
    val defaultChannel = NotificationChannel(channel.channelId, channel.name, importance).apply {
        description = channel.description
    }
    val notificationManager: NotificationManager =
        getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
    notificationManager.createNotificationChannel(defaultChannel)
}

fun Context.createEngageNotificationChannel() {
    val channel = NotiChannel.Engage()
    val importance = NotificationManager.IMPORTANCE_DEFAULT
    val defaultChannel = NotificationChannel(channel.channelId, channel.name, importance).apply {
        description = channel.description
    }
    val notificationManager: NotificationManager =
        getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
    notificationManager.createNotificationChannel(defaultChannel)
}

fun Context.createConversationNotificationChannel() {
    val channel = NotiChannel.Conversation()
    val importance = NotificationManager.IMPORTANCE_DEFAULT
    val defaultChannel = NotificationChannel(channel.channelId, channel.name, importance).apply {
        description = channel.description
    }
    val notificationManager: NotificationManager =
        getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
    notificationManager.createNotificationChannel(defaultChannel)
}

fun Context.createSurveysNotificationChannel() {
    val channel = NotiChannel.Surveys()
    val importance = NotificationManager.IMPORTANCE_DEFAULT
    val defaultChannel = NotificationChannel(channel.channelId, channel.name, importance).apply {
        description = channel.description
    }
    val notificationManager: NotificationManager =
        getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
    notificationManager.createNotificationChannel(defaultChannel)
}

fun Context.createUpdatesNotificationChannel() {
    val channel = NotiChannel.Updates()
    val importance = NotificationManager.IMPORTANCE_DEFAULT
    val defaultChannel = NotificationChannel(channel.channelId, channel.name, importance).apply {
        description = channel.description
    }
    val notificationManager: NotificationManager =
        getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
    notificationManager.createNotificationChannel(defaultChannel)
}

sealed class NotiChannel(
    val name: String,
    val description: String,
    val channelId: String
) {
    class Default : NotiChannel(
        name = "Default Channel",
        description = "Channel for default notifications",
        channelId = "default_channel_id"
    )

    class Harvest : NotiChannel(
        name = "Harvest",
        description = "Channel for harvest notifications",
        channelId = "harvest_channel_id"
    )

    class MarketPrice : NotiChannel(
        name = "Market Price",
        description = "Channel for market price notifications",
        channelId = "price_channel_id"
    )

    class Engage : NotiChannel(
        name = "Engagement & Reminders",
        description = "Channel for engagement & reminders notifications",
        channelId = "engage_channel_id"
    )

    class Conversation : NotiChannel(
        name = "Calls & Messages",
        description = "Channel for calls & messages notifications",
        channelId = "convo_channel_id"
    )

    class Surveys : NotiChannel(
        name = "Surveys & Feedback",
        description = "Channel for surveys & feedback notifications",
        channelId = "surveys_channel_id"
    )

    class Updates : NotiChannel(
        name = "System Updates",
        description = "Channel for app updates notifications",
        channelId = "updates_channel_id"
    )
}