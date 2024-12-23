package com.example.markhetbuyerclient.reservations.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class UpsertReservationDto(
    val data: InintReservationDto,
    val message: String,
    val status: Int
)