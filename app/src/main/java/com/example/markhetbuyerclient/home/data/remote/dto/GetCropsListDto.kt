package com.example.markhetbuyerclient.home.data.remote.dto

import kotlinx.serialization.Polymorphic
import kotlinx.serialization.Serializable

@Serializable
data class GetCropsListDto(
    val data: List<@Polymorphic CropDto> = emptyList<CropDto>(),
    val message: String? = null,
    val status: Int
)