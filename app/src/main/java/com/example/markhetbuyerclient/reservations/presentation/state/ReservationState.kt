package com.example.markhetbuyerclient.reservations.presentation.state

import com.example.markhetbuyerclient.reservations.domain.modal.Reservation
import com.example.markhetbuyerclient.home.domain.modal.Crop

data class ReservationState(
	val loading: Boolean = false,
	val success: Boolean = false,
	val data: Reservation<out Crop>? = null
)
