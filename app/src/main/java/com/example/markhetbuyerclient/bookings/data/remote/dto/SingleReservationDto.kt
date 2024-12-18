package com.example.markhetbuyerclient.bookings.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class SingleReservationDto(
    val data: ReservationDto,
    val message: String,
    val status: Int
)