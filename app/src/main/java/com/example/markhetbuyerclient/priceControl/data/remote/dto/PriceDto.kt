package com.example.markhetbuyerclient.priceControl.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class PriceDto(
    val createdAt: String,
    val cropName: String,
    val cropVariety: String,
    val id: String,
    val price: Double,
    val updatedAt: String
)