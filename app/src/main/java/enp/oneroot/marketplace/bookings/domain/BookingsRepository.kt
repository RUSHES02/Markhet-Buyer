package enp.oneroot.marketplace.bookings.domain

import enp.oneroot.marketplace.bookings.domain.modal.Booking
import enp.oneroot.marketplace.core.domain.util.NetworkError
import enp.oneroot.marketplace.core.domain.util.Result
import enp.oneroot.marketplace.home.domain.modal.Crop

interface BookingsRepository {
	suspend fun createBooking(cropId: String, price: Double, reservationDate: String): Result<Booking<out Crop>, NetworkError>
	suspend fun updateBooking(reservationId: String): Result<Booking<out Crop>, NetworkError>
	suspend fun getBookingById(cropId: String,): Result<Booking<out Crop>, NetworkError>
	suspend fun getBookingList(): Result<List<Booking<out Crop>>, NetworkError>
}