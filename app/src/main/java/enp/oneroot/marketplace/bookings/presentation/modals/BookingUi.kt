package enp.oneroot.marketplace.bookings.presentation.modals

import android.content.Context
import enp.oneroot.marketplace.core.presentation.modal.CropOverviewUi
import enp.oneroot.marketplace.bookings.domain.modal.Booking
import enp.oneroot.marketplace.home.domain.modal.Crop
import enp.oneroot.marketplace.home.domain.modal.toCropOverviewUi
import enp.oneroot.marketplace.bookings.domain.modal.BookingStatus
import enp.oneroot.marketplace.bookings.presentation.utils.getFriendlyDate

data class BookingUi(
	val createdAt: String,
	val reservationId: String,
	val price: String,
	val reservationDate: String,
	val status: BookingStatus,
	val farmerId: String,
	val updatedAt: String,
	val crop: CropOverviewUi? = null
)

fun <crop: Crop>Booking<crop>.toBookingUi(context: Context): BookingUi {
	return BookingUi(
		createdAt = createdAt,
		reservationId = reservationId,
		price = "₹ ${price}",
		reservationDate = getFriendlyDate(reservationDate),
		status = status,
		updatedAt = updatedAt,
		crop = crop?.toCropOverviewUi(context),
		farmerId = crop?.farmer?.farmerId ?: ""
	)
}
