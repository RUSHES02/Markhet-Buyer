package enp.oneroot.marketplace.core.di

import androidx.room.Room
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
import io.ktor.client.engine.cio.CIO
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

val appModule = module {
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
			.fallbackToDestructiveMigration(true)
//			.addMigrations(MIGRATION_1_2)
		.build()
	}
	single<BuyerDao> { get<AppDatabase>().buyerDao }
}
