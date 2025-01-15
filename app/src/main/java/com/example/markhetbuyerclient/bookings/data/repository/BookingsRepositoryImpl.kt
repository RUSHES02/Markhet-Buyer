package com.example.markhetbuyerclient.bookings.data.repository

import androidx.appcompat.app.AppCompatDelegate
import com.example.markhetbuyerclient.bookings.data.remote.mapper.toReservation
import com.example.markhetbuyerclient.bookings.data.remote.networking.BookingsDataSource
import com.example.markhetbuyerclient.bookings.data.remote.request.CreateReservationRequest
import com.example.markhetbuyerclient.bookings.data.remote.request.UpdateReservationRequest
import com.example.markhetbuyerclient.bookings.domain.BookingsRepository
import com.example.markhetbuyerclient.bookings.domain.modal.Booking
import com.example.markhetbuyerclient.core.data.local.CropTypeManager
import com.example.markhetbuyerclient.core.domain.util.NetworkError
import com.example.markhetbuyerclient.core.domain.util.Result
import com.example.markhetbuyerclient.core.domain.util.map
import com.example.markhetbuyerclient.core.presentation.utils.getCropName
import com.example.markhetbuyerclient.home.domain.modal.Crop

class BookingsRepositoryImpl(
	private val bookingsDataSource: BookingsDataSource,
	private val cropTypeManager: CropTypeManager
): BookingsRepository {
	override suspend fun createBooking(
		cropId: String,
		price: Double,
		reservationDate: String
	): Result<Booking<out Crop>, NetworkError> {
		val cropType = cropTypeManager.getCropType()
		val response = bookingsDataSource.createReservation(
			request = CreateReservationRequest(
				cropId = cropId,
				cropName = getCropName(cropType),
				price = price,
				reservationDate = reservationDate
			)
		).map { it.data.toReservation() }
		
		return response
	}
	
	override suspend fun updateBooking(reservationId: String): Result<Booking<out Crop>, NetworkError> {
		val response = bookingsDataSource.updateReservation(
			id = reservationId,
			request = UpdateReservationRequest(
				status = "CANCELLED"
			)
		).map { it.data.toReservation() }
		
		return response
	}
	
	override suspend fun getBookingById(
		cropId: String,
	): Result<Booking<out Crop>, NetworkError> {
		val language = AppCompatDelegate.getApplicationLocales().toLanguageTags()
		val response = bookingsDataSource.getBookingById(id = cropId, language = language).map { it.toReservation() }
		return response
	}
	
	override suspend fun getBookingList(): Result<List<Booking<out Crop>>, NetworkError> {
		val language = AppCompatDelegate.getApplicationLocales().toLanguageTags()
		val response = bookingsDataSource.getReservations(language = language).map { it.data.map { it.toReservation() } }
		return response
	}
}
