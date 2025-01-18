package enp.oneroot.marketplace.calls.di

import enp.oneroot.marketplace.calls.data.remote.networking.CallDataSource
import enp.oneroot.marketplace.calls.data.repository.CallsRepositoryImpl
import enp.oneroot.marketplace.calls.domain.CallsRepository
import enp.oneroot.marketplace.calls.presentation.viewModel.CallsViewModel
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module

val callsModule = module {
	single { CallDataSource(get()) }
	singleOf(::CallsRepositoryImpl).bind<CallsRepository>()
	viewModelOf(::CallsViewModel)
}