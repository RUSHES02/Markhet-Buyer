package enp.oneroot.marketplace.core.di

import androidx.room.Room
import com.amplitude.android.Amplitude
import com.amplitude.android.Configuration
import com.amplitude.core.ServerZone
import com.clevertap.android.sdk.CleverTapAPI
import enp.oneroot.marketplace.BuildConfig
import enp.oneroot.marketplace.core.data.local.BuyerCoordinateManager
import enp.oneroot.marketplace.core.data.local.CropTypeManager
import enp.oneroot.marketplace.core.data.local.LastSessionManager
import enp.oneroot.marketplace.core.data.local.TokenManager
import enp.oneroot.marketplace.core.data.local.dao.BuyerDao
import enp.oneroot.marketplace.core.data.local.database.AppDatabase
import enp.oneroot.marketplace.core.data.networking.CoreDataSource
import enp.oneroot.marketplace.core.data.networking.HttpClientFactory
import enp.oneroot.marketplace.core.data.repository.CoreRepositoryImpl
import enp.oneroot.marketplace.core.domain.CoreRepository
import enp.oneroot.marketplace.core.presentation.utils.NetworkMonitor
import com.mixpanel.android.mpmetrics.MixpanelAPI
import enp.oneroot.marketplace.core.data.local.migration.MIGRATION_1_2
import io.ktor.client.engine.cio.CIO
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

val appModule = module {
	single {
		MixpanelAPI.getInstance(androidContext(), BuildConfig.MIXPANEL, false)
	}
	single {
		CleverTapAPI.setDebugLevel(CleverTapAPI.LogLevel.DEBUG)
		CleverTapAPI.getDefaultInstance(androidContext())
	}
	singleOf(::TokenManager)
	singleOf(::CropTypeManager)
	singleOf(::LastSessionManager)
	singleOf(::BuyerCoordinateManager)
	single { HttpClientFactory.create(CIO.create(), get()) }
	single { CoreDataSource(get()) }
	singleOf(::CoreRepositoryImpl).bind<CoreRepository>()
	singleOf(::NetworkMonitor)
	single<AppDatabase>{
		Room.databaseBuilder(
			get(),
			AppDatabase::class.java,
			"app_database"
		)
			.addMigrations(MIGRATION_1_2)
			.fallbackToDestructiveMigration()
		.build()
	}
	single<BuyerDao> { get<AppDatabase>().buyerDao }
	single {
		Amplitude(
			Configuration(
				apiKey = BuildConfig.AMPLITUDE,
				context = androidContext(),
				serverZone = ServerZone.US,
				flushIntervalMillis = 10000,
				flushQueueSize = 20,
				flushEventsOnClose = true,
			)
		)
	}
}
