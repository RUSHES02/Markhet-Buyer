package enp.oneroot.marketplace

import android.Manifest
import android.app.Activity
import android.app.Application
import android.app.PendingIntent
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.util.Log
import androidx.core.app.ActivityCompat
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.net.toUri
import com.clevertap.android.sdk.ActivityLifecycleCallback
import com.clevertap.android.sdk.pushnotification.amp.CTPushAmpListener
import com.clevertap.android.sdk.pushnotification.fcm.CTFcmMessageHandler
import com.smartlook.android.core.api.Smartlook
import enp.oneroot.marketplace.analytics.analyticsModule
import enp.oneroot.marketplace.authentication.di.authModule
import enp.oneroot.marketplace.bookings.di.bookingsModule
import enp.oneroot.marketplace.calls.di.callsModule
import enp.oneroot.marketplace.core.data.fcm.NotificationRoutes
import enp.oneroot.marketplace.core.di.appModule
import enp.oneroot.marketplace.home.di.homeModule
import enp.oneroot.marketplace.marketPrices.di.marketPriceModule
import enp.oneroot.marketplace.priceControl.di.priceModule
import enp.oneroot.marketplace.profile.di.profileModule
import enp.oneroot.marketplace.spalsh.di.splashModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.GlobalContext
import org.koin.core.logger.Level
import java.util.Locale
import java.util.UUID
import kotlin.text.toUpperCase

class MarkhetBuyerApp: Application(), CTPushAmpListener {
	
	override fun onCreate() {
		ActivityLifecycleCallback.register(this)
		super.onCreate()

		val smartlook = Smartlook.instance
		smartlook.preferences.projectKey = BuildConfig.SMARTLOOK
		smartlook.start()

		GlobalContext.startKoin {
			androidContext(this@MarkhetBuyerApp)
			androidLogger(Level.DEBUG)
			modules(
				appModule,
				authModule,
				profileModule,
				homeModule,
				priceModule,
				bookingsModule,
				splashModule,
				callsModule,
				marketPriceModule,
				analyticsModule
			)
		}
	}

	override fun onPushAmpPayloadReceived(p0: Bundle?) {
		Log.d("CTPushAmp", "Received Pull Notification Payload: $p0")

		// Extract data from CleverTap Pull Notification
		val title = p0?.getString("nt") ?: "Markhet Buyer"
		val message = p0?.getString("nm") ?: "Missed to check the app"
		val deepLink = p0?.getString("wzrk_dl") ?: p0?.getString("link")
		val page = p0?.getString("page")
		val notificationRoute = "https://oneroot.farm/buyer/" +
				when(page?.uppercase(Locale.ROOT)){
					"HOME" -> NotificationRoutes.HOME
					"PRICE" -> NotificationRoutes.PRICE
					"PROFILE" -> NotificationRoutes.PROFILE
					"CALLS" -> NotificationRoutes.CALLS
					"BOOKINGS" -> NotificationRoutes.BOOKINGS
					else -> NotificationRoutes.HOME
				}
		// Call showNotification() with extracted data
		showNotification(
			title = title,
			message = message,
			deepLink = deepLink ?: notificationRoute,
		)
	}

	fun showNotification(
		title: String,
		message: String,
		deepLink: String? = null,
	) {
		Log.d("FCM", "Received DeepLink: $deepLink")
		val channelId = "default_channel_id"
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