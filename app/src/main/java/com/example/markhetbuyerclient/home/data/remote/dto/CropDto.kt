package com.example.markhetbuyerclient.home.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class CropDto(
    val ageOfTree: Double?,
    val chutePercentage: Int?,
    val farm: FarmDto,
    val generalHarvestCycleInDays: Int?,
    val heightOfTree: Int?,
    val id: String,
    val images: List<Int>?,
    val isOrganic: Boolean?,
    val isReadyToHarvest: Boolean?,
    val lastHarvestDate: String?,
    val nextHarvestDate: String?,
    val numberOfNuts: Int?,
    val numberOfTrees: Int?,
    val nutsFromLastHarvest: Int?,
    val variety: String?
)