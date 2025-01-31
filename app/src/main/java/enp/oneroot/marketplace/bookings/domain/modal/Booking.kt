package enp.oneroot.marketplace.bookings.domain.modal

import enp.oneroot.marketplace.home.domain.modal.Crop

data class Booking<crop: Crop>(
	val createdAt: String,
	val reservationId: String,
	val price: Double,
	val reservationDate: String,
	val status: BookingStatus,
	val updatedAt: String,
	val crop: crop? = null
)