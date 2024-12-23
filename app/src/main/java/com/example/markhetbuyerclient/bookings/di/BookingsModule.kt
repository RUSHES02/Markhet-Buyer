package com.example.markhetbuyerclient.bookings.di

import com.example.markhetbuyerclient.bookings.data.remote.networking.BookingsDataSource
import com.example.markhetbuyerclient.bookings.data.repository.BookingsRepositoryImpl
import com.example.markhetbuyerclient.bookings.domain.BookingsRepository
import com.example.markhetbuyerclient.bookings.presentation.viewModel.BookingsViewModel
import com.example.markhetbuyerclient.bookings.presentation.viewModel.CreateBookingViewModel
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