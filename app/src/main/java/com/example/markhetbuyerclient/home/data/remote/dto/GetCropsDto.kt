package com.example.markhetbuyerclient.home.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class GetCropsDto(
    val data: DataDto?,
    val message: String,
    val status: Int
)