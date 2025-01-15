package com.example.markhetbuyerclient.home.data.remote.dto

import com.example.markhetbuyerclient.core.data.networking.CropDtoSerializer
import kotlinx.serialization.Serializable

@Serializable
data class GetCropDto(
	val data: @Serializable(with = CropDtoSerializer::class) CropDto,
	val message: String? = null,
	val status: Int
)