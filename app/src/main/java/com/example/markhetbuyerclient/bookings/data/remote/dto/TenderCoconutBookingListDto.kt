package com.example.markhetbuyerclient.bookings.data.remote.dto

data class TenderCoconutBookingListDto(
	val status: Int,
	val message: String,
	val reservations: List<TenderCoconutBookingDto>
)
