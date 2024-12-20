package com.example.markhetbuyerclient.home.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class TenderCoconutDto(
    val ageOfTree: Int? = null,
    val chutePercentage: Int? = null,
    val createdAt: String? = null,
    val cropName: String,
    val farm: FarmDto,
    val generalHarvestCycleInDays: Int? = null,
    val heightOfTree: Int? = null,
    val id: String,
    val images: List<String> = emptyList<String>(),
    val isOrganic: Boolean? = null,
    val isReadyToHarvest: Boolean? = false,
    val isVerified: Boolean? = null,
    val lastHarvestDate: String? = null,
    val nextHarvestDate: String? = null,
    val numberOfNuts: Int? = null,
    val numberOfTrees: Int? = null,
    val nutsFromLastHarvest: Int? = null,
    val score: Int = 0,
    val tenderCoconutVariety: String? = null,
    val updatedAt: String? = null,
    val meta: List<MetaTagsDto>? = null
)