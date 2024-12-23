package com.example.markhetbuyerclient.bookings.presentation.state

import com.example.markhetbuyerclient.bookings.domain.modal.Booking
import com.example.markhetbuyerclient.home.domain.modal.Crop

data class BookingState(
	val loading: Boolean = false,
	val success: Boolean = false,
	val data: Booking<out Crop>? = null
)
