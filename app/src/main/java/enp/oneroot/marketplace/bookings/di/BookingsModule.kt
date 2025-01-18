package enp.oneroot.marketplace.bookings.di

import enp.oneroot.marketplace.bookings.data.remote.networking.BookingsDataSource
import enp.oneroot.marketplace.bookings.data.repository.BookingsRepositoryImpl
import enp.oneroot.marketplace.bookings.domain.BookingsRepository
import enp.oneroot.marketplace.bookings.presentation.viewModel.BookingsViewModel
import enp.oneroot.marketplace.bookings.presentation.viewModel.CreateBookingViewModel
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module

val bookingsModule = module {
	single { BookingsDataSource(get()) }
	singleOf(::BookingsRepositoryImpl).bind<BookingsRepository>()
	viewModelOf(::CreateBookingViewModel)
	viewModelOf(::BookingsViewModel)
}