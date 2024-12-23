package com.example.markhetbuyerclient.bookings.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class UpsertBookingDto(
    val data: InintBookingDto,
    val message: String,
    val status: Int
)