package com.example.markhetbuyerclient.bookings.domain.modal

data class Reservation(
	val createdAt: String,
	val id: String,
	val price: Double,
	val reservationDate: String,
	val status: String,
	val updatedAt: String,
	val cropId: String
)
