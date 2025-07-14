package enp.oneroot.marketplace.authentication.di

import enp.oneroot.marketplace.authentication.data.remote.networking.AuthDataSource
import enp.oneroot.marketplace.authentication.data.repository.AuthenticationRepositoryImpl
import enp.oneroot.marketplace.authentication.domain.AuthenticationRepository
import enp.oneroot.marketplace.authentication.presentation.analytics.UserAnalyticsTracker
import enp.oneroot.marketplace.authentication.presentation.viewModel.AuthenticationViewModel
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module

val authModule = module{
	single { AuthDataSource(get()) }
	singleOf(::AuthenticationRepositoryImpl).bind<AuthenticationRepository>()
	viewModelOf(::AuthenticationViewModel)
	single {
		UserAnalyticsTracker(
			mixpanel = get(),
			cleverTap = get(),
			amplitude = get()
		)
	}
}