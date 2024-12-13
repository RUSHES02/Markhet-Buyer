package com.example.markhetbuyerclient.priceControl.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class UpdatePriceDto(
    val data: PriceDto,
    val message: String,
    val status: Int
)