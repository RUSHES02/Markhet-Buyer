package com.example.markhetbuyerclient.bookings.domain

import com.example.markhetbuyerclient.bookings.domain.modal.Reservation
import com.example.markhetbuyerclient.core.domain.util.NetworkError
import com.example.markhetbuyerclient.core.domain.util.Result

interface BookingsRepository {
	suspend fun createReservation(): Result<Reservation, NetworkError>
	suspend fun updateReservation(): Result<Reservation, NetworkError>
	suspend fun getReservationById(): Result<Reservation, NetworkError>
	suspend fun getReservations(): Result<List<Reservation>, NetworkError>
}