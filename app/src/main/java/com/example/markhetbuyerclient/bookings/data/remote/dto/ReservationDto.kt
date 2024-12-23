package com.example.markhetbuyerclient.bookings.data.remote.dto

data class ReservationDto(
	val createdAt: String,
	val id: String,
	val price: Double,
	val reservationDate: String,
	val status: String,
	val updatedAt: String,
//	val crop: CropDto
)
