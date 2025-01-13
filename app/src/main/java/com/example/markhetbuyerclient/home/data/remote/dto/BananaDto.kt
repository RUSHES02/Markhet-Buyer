package com.example.markhetbuyerclient.home.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
@SerialName("Banana")
data class BananaDto(
    override val id: String,
    override val farm: FarmDto,
    override val isReadyToHarvest: Boolean? = false,
    override val score: Int,
    override val meta: List<MetaTagsDto> = emptyList(),
    val bananaVariety: String,
    val cutCount: Int,
    val cutType: String,
    val generalHarvestCycleInDays: Int,
    val isVerified: Boolean,
    val numberOfTrees: Int,
    val numberOfTreesRTH: Int,
    val readyToHarvestDate: String,
    val tarShape: String,
    val tarWeight: Double
): CropDto()