package com.example.markhetbuyerclient.reservations.data.remote.request

import kotlinx.serialization.Serializable

@Serializable
data class UpdateReservationRequest(
    val status: String
)