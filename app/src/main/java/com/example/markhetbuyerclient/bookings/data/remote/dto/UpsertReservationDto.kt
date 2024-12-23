package com.example.markhetbuyerclient.bookings.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class UpsertReservationDto(
    val data: InintReservationDto,
    val message: String,
    val status: Int
)