package com.example.markhetbuyerclient.reservations.di

import com.example.markhetbuyerclient.reservations.data.remote.networking.BookingsDataSource
import com.example.markhetbuyerclient.reservations.data.repository.BookingsRepositoryImpl
import com.example.markhetbuyerclient.reservations.domain.BookingsRepository
import com.example.markhetbuyerclient.reservations.presentation.viewModel.CreateReservationViewModel
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module

val bookingsModule = module {
	single { BookingsDataSource(get()) }
	singleOf(::BookingsRepositoryImpl).bind<BookingsRepository>()
	viewModelOf(::CreateReservationViewModel)
}