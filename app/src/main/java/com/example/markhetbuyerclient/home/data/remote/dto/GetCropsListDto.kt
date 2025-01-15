package com.example.markhetbuyerclient.home.data.remote.dto

import com.example.markhetbuyerclient.core.data.networking.CropDtoSerializer
import kotlinx.serialization.Polymorphic
import kotlinx.serialization.Serializable

@Serializable
data class GetCropsListDto(
    val data: List<@Serializable(with = CropDtoSerializer::class) CropDto> = emptyList<CropDto>(),
    val message: String? = null,
    val status: Int
)