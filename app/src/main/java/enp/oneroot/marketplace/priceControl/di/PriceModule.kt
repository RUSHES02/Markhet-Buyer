package enp.oneroot.marketplace.priceControl.di

import enp.oneroot.marketplace.core.data.local.database.AppDatabase
import enp.oneroot.marketplace.priceControl.data.local.dao.PriceDao
import enp.oneroot.marketplace.priceControl.data.remote.networking.PriceDataSource
import enp.oneroot.marketplace.priceControl.data.repository.PriceRepositoryImpl
import enp.oneroot.marketplace.priceControl.domain.PriceRepository
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

val priceModule = module{
	single { PriceDataSource(get()) }
	singleOf(::PriceRepositoryImpl).bind<PriceRepository>()
//	viewModelOf(::AuthenticationViewModel)
	single<PriceDao> { get<AppDatabase>().priceDao }
}