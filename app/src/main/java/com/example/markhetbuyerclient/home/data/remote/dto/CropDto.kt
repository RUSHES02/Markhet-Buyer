package com.example.markhetbuyerclient.home.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
sealed class CropDto {
	abstract val cropName: String
	abstract val farm: FarmDto
	abstract val id: String
	abstract val isReadyToHarvest: Boolean
	abstract val score: Int
	abstract val meta: List<MetaTagsDto?>
}
