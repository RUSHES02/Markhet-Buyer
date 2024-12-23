package com.example.markhetbuyerclient.bookings.data.remote.dto

import com.example.markhetbuyerclient.home.data.remote.dto.TenderCoconutDto
import kotlinx.serialization.Serializable

@Serializable
data class TenderCoconutBookingDto(
	val createdAt: String,
	val id: String,
	val price: Double,
	val reservationDate: String,
	val status: String,
	val updatedAt: String,
	val crop: TenderCoconutDto
)
