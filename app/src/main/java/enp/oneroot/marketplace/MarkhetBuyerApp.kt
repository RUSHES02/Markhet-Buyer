package enp.oneroot.marketplace

import android.app.Activity
import android.app.Application
import android.os.Bundle
import com.clevertap.android.sdk.ActivityLifecycleCallback
import enp.oneroot.marketplace.authentication.di.authModule
import enp.oneroot.marketplace.bookings.di.bookingsModule
import enp.oneroot.marketplace.calls.di.callsModule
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

class MarkhetBuyerApp: Application() {
	
	override fun onCreate() {
		ActivityLifecycleCallback.register(this)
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
				callsModule,
				marketPriceModule
			)
		}
	}
}