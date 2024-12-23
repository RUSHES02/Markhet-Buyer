package com.example.markhetbuyerclient.reservations.domain.modal

import com.example.markhetbuyerclient.home.domain.modal.Crop

data class Reservation<crop: Crop>(
	val createdAt: String,
	val reservationId: String,
	val price: Double,
	val reservationDate: String,
	val status: ReservationStatus,
	val updatedAt: String,
	val crop: crop? = null
)