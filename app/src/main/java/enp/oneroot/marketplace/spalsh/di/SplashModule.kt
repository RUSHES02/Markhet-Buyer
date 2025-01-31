package enp.oneroot.marketplace.spalsh.di

import enp.oneroot.marketplace.spalsh.data.networking.SplashDataSource
import enp.oneroot.marketplace.spalsh.data.repository.SplashRepositoryImpl
import enp.oneroot.marketplace.spalsh.domain.SplashRepository
import enp.oneroot.marketplace.spalsh.presentation.viewModel.SplashViewModel
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module

val splashModule = module{
	single{ SplashDataSource(get()) }
	singleOf(::SplashRepositoryImpl).bind<SplashRepository>()
	viewModelOf(::SplashViewModel)
}