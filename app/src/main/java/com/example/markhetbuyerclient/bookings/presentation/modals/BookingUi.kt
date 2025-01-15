package com.example.markhetbuyerclient.bookings.presentation.modals

import android.content.Context
import com.example.markhetbuyerclient.core.presentation.modal.CropOverviewUi
import com.example.markhetbuyerclient.bookings.domain.modal.Booking
import com.example.markhetbuyerclient.home.domain.modal.Crop
import com.example.markhetbuyerclient.home.domain.modal.toCropOverviewUi
import com.example.markhetbuyerclient.bookings.domain.modal.BookingStatus
import com.example.markhetbuyerclient.bookings.presentation.utils.getFriendlyDate

data class BookingUi(
	val createdAt: String,
	val reservationId: String,
	val price: String,
	val reservationDate: String,
	val status: BookingStatus,
	val farmerId: String,
	val updatedAt: String,
	val crop: CropOverviewUi
)

fun <crop: Crop>Booking<crop>.toBookingUi(context: Context): BookingUi {
	return BookingUi(
		createdAt = createdAt,
		reservationId = reservationId,
		price = "₹ ${price}",
		reservationDate = getFriendlyDate(reservationDate),
		status = status,
		updatedAt = updatedAt,
		crop = crop!!.toCropOverviewUi(context),
		farmerId = crop.farmer.farmerId
	)
}
