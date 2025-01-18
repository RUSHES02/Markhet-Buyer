package enp.oneroot.marketplace.home.di

import enp.oneroot.marketplace.home.data.remote.networking.HomeDataSource
import enp.oneroot.marketplace.home.data.repository.HomeRepositoryImpl
import enp.oneroot.marketplace.home.domain.HomeRepository
import enp.oneroot.marketplace.home.presentation.viewModel.HomeViewModel
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module

val homeModule = module{
	single{ HomeDataSource(get()) }
	singleOf(::HomeRepositoryImpl).bind<HomeRepository>()
	viewModelOf(::HomeViewModel)
}