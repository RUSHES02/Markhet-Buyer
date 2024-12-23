package com.example.markhetbuyerclient.reservations.presentation.state

import com.example.markhetbuyerclient.home.domain.modal.Crop
import com.example.markhetbuyerclient.reservations.domain.modal.Reservation

data class ReservationListState(
	val loading: Boolean = false,
	val success: Boolean = false,
	val data: List<Reservation<out Crop>>? = null
)