package com.example.markhetbuyerclient.home.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
@SerialName("Tender Coconut")
data class TenderCoconutDto(
    override val id: String,
    override val farm: FarmDto,
    override val isReadyToHarvest: Boolean? = false,
    override val score: Int,
    override val meta: List<MetaTagsDto> = emptyList(),
    val ageOfTree: Int? = null,
    val chutePercentage: Int? = null,
    val createdAt: String? = null,
    val generalHarvestCycleInDays: Int? = null,
    val heightOfTree: Int? = null,
    val images: List<String> = emptyList<String>(),
    val isOrganic: Boolean? = null,
    val isVerified: Boolean? = null,
    val lastHarvestDate: String? = null,
    val nextHarvestDate: String? = null,
    val numberOfNuts: Int? = null,
    val numberOfTrees: Int? = null,
    val nutsFromLastHarvest: Int? = null,
    val tenderCoconutVariety: String? = null,
    val updatedAt: String? = null,
): CropDto()