package enp.oneroot.marketplace.marketPrices.di

import enp.oneroot.marketplace.marketPrices.data.remote.networking.MarketPricesDataSource
import enp.oneroot.marketplace.marketPrices.data.repository.MarketPriceRepositoryImpl
import enp.oneroot.marketplace.marketPrices.domain.MarketPriceRepository
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

val marketPriceModule = module {
	single { MarketPricesDataSource(get()) }
	singleOf(::MarketPriceRepositoryImpl).bind<MarketPriceRepository>()
}