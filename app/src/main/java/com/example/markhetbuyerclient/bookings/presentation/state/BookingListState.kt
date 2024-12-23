package com.example.markhetbuyerclient.bookings.presentation.state

import com.example.markhetbuyerclient.home.domain.modal.Crop
import com.example.markhetbuyerclient.bookings.domain.modal.Booking

data class BookingListState(
	val loading: Boolean = false,
	val success: Boolean = false,
	val data: List<Booking<out Crop>> = emptyList<Booking<out Crop>>()
)