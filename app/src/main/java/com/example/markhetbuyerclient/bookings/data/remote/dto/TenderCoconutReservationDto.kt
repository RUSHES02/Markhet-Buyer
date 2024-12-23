package com.example.markhetbuyerclient.bookings.data.remote.dto

import com.example.markhetbuyerclient.home.data.remote.dto.TenderCoconutDto

data class TenderCoconutReservationDto(
	val createdAt: String,
	val id: String,
	val price: Double,
	val reservationDate: String,
	val status: String,
	val updatedAt: String,
	val crop: TenderCoconutDto
)
