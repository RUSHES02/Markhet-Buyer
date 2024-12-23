package com.example.markhetbuyerclient.bookings.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class TenderCoconutBookingListDto(
	val status: Int,
	val message: String,
	val data: List<TenderCoconutBookingDto> = emptyList()
)
