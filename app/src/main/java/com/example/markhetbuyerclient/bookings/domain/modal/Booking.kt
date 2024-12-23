package com.example.markhetbuyerclient.bookings.domain.modal

import com.example.markhetbuyerclient.home.domain.modal.Crop

data class Booking<crop: Crop>(
	val createdAt: String,
	val reservationId: String,
	val price: Double,
	val reservationDate: String,
	val status: BookingStatus,
	val updatedAt: String,
	val crop: crop? = null
)