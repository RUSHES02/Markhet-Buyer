package com.example.markhetbuyerclient.bookings.domain

import com.example.markhetbuyerclient.bookings.domain.modal.Booking
import com.example.markhetbuyerclient.core.domain.util.NetworkError
import com.example.markhetbuyerclient.core.domain.util.Result
import com.example.markhetbuyerclient.home.domain.modal.Crop

interface BookingsRepository {
	suspend fun createBooking(cropId: String, price: Double, reservationDate: String): Result<Booking<out Crop>, NetworkError>
	suspend fun updateBooking(reservationId: String): Result<Booking<out Crop>, NetworkError>
	suspend fun getBookingById(cropId: String,): Result<Booking<out Crop>, NetworkError>
	suspend fun getBookingList(): Result<List<Booking<out Crop>>, NetworkError>
}