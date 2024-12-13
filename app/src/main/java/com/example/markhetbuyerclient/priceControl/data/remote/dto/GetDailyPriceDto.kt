package com.example.markhetbuyerclient.priceControl.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class GetDailyPriceDto(
    val data: List<PriceDto>,
    val message: String,
    val status: Int
)