package enp.oneroot.marketplace.bookings.presentation.modals

import enp.oneroot.marketplace.bookings.domain.modal.BookingStatus
import enp.oneroot.marketplace.bookings.presentation.components.StatusBarType

data class BookingStatusUi(
	val status: BookingStatus,
	val heading: String,
	val subheading: String,
	val barType: StatusBarType
)
