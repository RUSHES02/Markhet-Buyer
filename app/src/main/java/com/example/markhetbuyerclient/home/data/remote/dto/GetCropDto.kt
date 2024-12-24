package com.example.markhetbuyerclient.home.data.remote.dto

import kotlinx.serialization.Polymorphic
import kotlinx.serialization.Serializable

@Serializable
data class GetCropDto(
	@Polymorphic val data: CropDto,
	val message: String? = null,
	val status: Int
)