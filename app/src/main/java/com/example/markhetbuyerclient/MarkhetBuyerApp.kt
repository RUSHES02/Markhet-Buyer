package com.example.markhetbuyerclient

import android.app.Application
import android.util.Log
import com.example.markhetbuyerclient.authentication.di.authModule
import com.example.markhetbuyerclient.bookings.di.bookingsModule
import com.example.markhetbuyerclient.calls.di.callsModule
import com.example.markhetbuyerclient.core.di.appModule
import com.example.markhetbuyerclient.core.domain.modal.Buyer
import com.example.markhetbuyerclient.home.di.homeModule
import com.example.markhetbuyerclient.priceControl.di.priceModule
import com.example.markhetbuyerclient.profile.di.profileModule
import com.example.markhetbuyerclient.spalsh.di.splashModule
import io.getstream.log.Priority
import io.getstream.video.android.core.GEO
import io.getstream.video.android.core.StreamVideo
import io.getstream.video.android.core.StreamVideoBuilder
import io.getstream.video.android.core.logging.LoggingLevel
import io.getstream.video.android.model.User
import io.getstream.video.android.model.UserType
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.GlobalContext
import org.koin.core.logger.Level

class MarkhetBuyerApp: Application() {
	var client: StreamVideo? = null
	
	fun initVideoClient(user: Buyer, token: String) {
		client = StreamVideoBuilder(
			context = applicationContext,
			apiKey = BuildConfig.STREAM_API_KEY,
			user = User(
				id = user.id!!,
				name = user.name,
				type = UserType.Authenticated
			),
			token = token,
			loggingLevel = LoggingLevel(priority = Priority.DEBUG),
			geo = GEO.GlobalEdgeNetwork,
		).build()

		Log.d("GetStreamIO", "initVideoClient: $client")
	}
	
	override fun onCreate() {
		super.onCreate()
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
				callsModule
			)
		}
//		KotlinStreamLogger.installPlatformStreamLogger(minPriority = Priority.DEBUG, maxTagLength = 23)
//		AndroidStreamLogger.installOnDebuggableApp(this)
//		StreamLog.install(AndroidStreamLogger())
//		StreamLog.setValidator { priority, tag ->
//			priority.level >= Priority.DEBUG.level && tag == "TAG_NAME"
//		}
	}
}