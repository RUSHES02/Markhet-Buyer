package com.example.markhetbuyerclient.home.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class CoordinatesDto(
    val coordinates: List<Double>,
    val type: String
)