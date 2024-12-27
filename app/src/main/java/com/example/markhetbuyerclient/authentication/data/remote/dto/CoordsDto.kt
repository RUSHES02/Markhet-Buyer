package com.example.markhetbuyerclient.authentication.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class CoordsDto(
    val latitude: Double,
    val longitude: Double
)