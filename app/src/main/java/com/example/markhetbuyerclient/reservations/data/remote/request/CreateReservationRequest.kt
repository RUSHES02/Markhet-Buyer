package com.example.markhetbuyerclient.reservations.data.remote.request

import kotlinx.serialization.Serializable

@Serializable
data class CreateReservationRequest(
    val cropId: String,
    val cropName: String,
    val price: Double,
    val reservationDate: String
)