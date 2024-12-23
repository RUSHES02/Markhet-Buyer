package com.example.markhetbuyerclient.bookings.presentation.modals

import com.example.markhetbuyerclient.core.presentation.modal.CropOverviewUi
import com.example.markhetbuyerclient.bookings.domain.modal.Booking
import com.example.markhetbuyerclient.home.domain.modal.Crop
import com.example.markhetbuyerclient.home.domain.modal.toCropOverviewUi
import com.example.markhetbuyerclient.bookings.domain.modal.BookingStatus
import com.example.markhetbuyerclient.bookings.presentation.utils.getFriendlyDate

data class ReservationUi(
	val createdAt: String,
	val reservationId: String,
	val price: String,
	val reservationDate: String,
	val status: BookingStatus,
	val updatedAt: String,
	val crop: CropOverviewUi
)

fun Booking<Crop>.toReservationUi(): ReservationUi {
	return ReservationUi(
		createdAt = createdAt,
		reservationId = reservationId,
		price = "₹ ${price}",
		reservationDate = getFriendlyDate(reservationDate),
		status = status,
		updatedAt = updatedAt,
		crop = crop!!.toCropOverviewUi()
	)
}
