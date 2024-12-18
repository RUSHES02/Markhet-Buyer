package com.example.markhetbuyerclient.bookings.di

import com.example.markhetbuyerclient.bookings.data.remote.networking.BookingsDataSource
import org.koin.dsl.module

val bookingsModule = module {
	single { BookingsDataSource(get()) }
}