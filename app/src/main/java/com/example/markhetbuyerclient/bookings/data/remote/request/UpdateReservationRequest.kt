package com.example.markhetbuyerclient.bookings.data.remote.request

import kotlinx.serialization.Serializable

@Serializable
data class UpdateReservationRequest(
    val status: String
)