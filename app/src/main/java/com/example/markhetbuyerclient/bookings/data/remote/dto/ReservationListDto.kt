package com.example.markhetbuyerclient.bookings.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class ReservationListDto(
	val data: List<ReservationDto>,
	val message: String,
	val status: Int
)
