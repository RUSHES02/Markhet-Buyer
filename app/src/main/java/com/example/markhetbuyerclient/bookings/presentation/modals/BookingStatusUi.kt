package com.example.markhetbuyerclient.bookings.presentation.modals

import com.example.markhetbuyerclient.bookings.domain.modal.BookingStatus
import com.example.markhetbuyerclient.bookings.presentation.components.StatusBarType

data class BookingStatusUi(
	val status: BookingStatus,
	val heading: String,
	val subheading: String,
	val barType: StatusBarType
)
