package com.example.markhetbuyerclient.reservations.data.remote.dto

data class TenderCoconutReservationListDto(
	val status: Int,
	val message: String,
	val reservations: List<TenderCoconutReservationDto>
)
