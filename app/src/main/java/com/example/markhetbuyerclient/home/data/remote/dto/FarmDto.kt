package com.example.markhetbuyerclient.home.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class FarmDto(
    val coordinates: CoordinatesDto,
    val createdAt: String? = null,
    val district: String? = null,
    val id: String,
    val isVerified: Boolean? = null,
    val lastWeatherUpdateAt: String? = null,
    val taluk: String? = null,
    val updatedAt: String? = null,
    val user: FarmerDto? = null,
    val village: String? = null,
    val weather: String? = null
)