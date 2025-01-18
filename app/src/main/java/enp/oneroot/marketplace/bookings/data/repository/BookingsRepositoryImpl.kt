package enp.oneroot.marketplace.bookings.data.repository

import androidx.appcompat.app.AppCompatDelegate
import enp.oneroot.marketplace.bookings.data.remote.mapper.toReservation
import enp.oneroot.marketplace.bookings.data.remote.networking.BookingsDataSource
import enp.oneroot.marketplace.bookings.data.remote.request.CreateReservationRequest
import enp.oneroot.marketplace.bookings.data.remote.request.UpdateReservationRequest
import enp.oneroot.marketplace.bookings.domain.BookingsRepository
import enp.oneroot.marketplace.bookings.domain.modal.Booking
import enp.oneroot.marketplace.core.data.local.CropTypeManager
import enp.oneroot.marketplace.core.domain.util.NetworkError
import enp.oneroot.marketplace.core.domain.util.Result
import enp.oneroot.marketplace.core.domain.util.map
import enp.oneroot.marketplace.core.presentation.utils.getCropName
import enp.oneroot.marketplace.home.domain.modal.Crop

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
