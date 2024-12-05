package com.example.markhetbuyerclient.home.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class FarmDto(
    val coordinates: CoordinatesDto?,
    val id: String
)