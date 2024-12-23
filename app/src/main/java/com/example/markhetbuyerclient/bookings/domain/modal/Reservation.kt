package com.example.markhetbuyerclient.bookings.domain.modal

import com.example.markhetbuyerclient.home.domain.modal.Crop

data class Reservation<crop: Crop>(
	val createdAt: String,
	val id: String,
	val price: Double,
	val reservationDate: String,
	val status: String,
	val updatedAt: String,
	val crop: crop? = null
)