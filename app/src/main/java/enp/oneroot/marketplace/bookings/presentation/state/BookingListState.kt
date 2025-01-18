package enp.oneroot.marketplace.bookings.presentation.state

import enp.oneroot.marketplace.home.domain.modal.Crop
import enp.oneroot.marketplace.bookings.domain.modal.Booking

data class BookingListState(
	val loading: Boolean = false,
	val success: Boolean = false,
	val data: List<Booking<out Crop>> = emptyList<Booking<out Crop>>()
)