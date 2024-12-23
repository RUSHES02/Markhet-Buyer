package com.example.markhetbuyerclient.reservations.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class InintReservationDto(
    val createdAt: String,
    val id: String,
    val price: Double,
    val reservationDate: String,
    val status: String,
    val updatedAt: String
)