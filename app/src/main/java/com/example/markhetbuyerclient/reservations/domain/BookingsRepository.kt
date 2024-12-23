package com.example.markhetbuyerclient.reservations.domain

import com.example.markhetbuyerclient.reservations.domain.modal.Reservation
import com.example.markhetbuyerclient.core.domain.util.NetworkError
import com.example.markhetbuyerclient.core.domain.util.Result
import com.example.markhetbuyerclient.home.domain.modal.Crop

interface BookingsRepository {
	suspend fun createReservation(cropId: String, price: Double, reservationDate: String): Result<Reservation<out Crop>, NetworkError>
	suspend fun updateReservation(): Result<Reservation<out Crop>, NetworkError>
	suspend fun getReservationById(cropId: String,): Result<Reservation<out Crop>, NetworkError>
	suspend fun getReservations(): Result<List<Reservation<out Crop>>, NetworkError>
}