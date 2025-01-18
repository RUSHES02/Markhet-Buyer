package enp.oneroot.marketplace

import android.app.Application
import enp.oneroot.marketplace.authentication.di.authModule
import enp.oneroot.marketplace.bookings.di.bookingsModule
import enp.oneroot.marketplace.calls.di.callsModule
import enp.oneroot.marketplace.core.di.appModule
import enp.oneroot.marketplace.home.di.homeModule
import enp.oneroot.marketplace.priceControl.di.priceModule
import enp.oneroot.marketplace.profile.di.profileModule
import enp.oneroot.marketplace.spalsh.di.splashModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.GlobalContext
import org.koin.core.logger.Level

class MarkhetBuyerApp: Application() {
	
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