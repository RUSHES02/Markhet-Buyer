package enp.oneroot.marketplace.bookings.presentation.state

import enp.oneroot.marketplace.bookings.domain.modal.Booking
import enp.oneroot.marketplace.home.domain.modal.Crop

data class BookingState(
	val loading: Boolean = false,
	val success: Boolean = false,
	val data: Booking<out Crop>? = null
)
