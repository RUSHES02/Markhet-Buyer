package com.example.markhetbuyerclient.reservations.presentation.modals

import com.example.markhetbuyerclient.core.presentation.modal.CropOverviewUi
import com.example.markhetbuyerclient.reservations.domain.modal.Reservation
import com.example.markhetbuyerclient.home.domain.modal.Crop
import com.example.markhetbuyerclient.home.domain.modal.toCropOverviewUi
import com.example.markhetbuyerclient.reservations.domain.modal.ReservationStatus
import com.example.markhetbuyerclient.reservations.presentation.utils.getFriendlyDate

data class ReservationUi(
	val createdAt: String,
	val reservationId: String,
	val price: String,
	val reservationDate: String,
	val status: ReservationStatus,
	val updatedAt: String,
	val crop: CropOverviewUi
)

fun Reservation<Crop>.toReservationUi(): ReservationUi {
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
