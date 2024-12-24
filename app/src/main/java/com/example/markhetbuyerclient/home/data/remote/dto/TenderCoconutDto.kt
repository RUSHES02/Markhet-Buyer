package com.example.markhetbuyerclient.home.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
@SerialName("Tender Coconut")
data class TenderCoconutDto(
    val ageOfTree: Int? = null,
    val chutePercentage: Int? = null,
    val createdAt: String? = null,
    override val farm: FarmDto,
    val generalHarvestCycleInDays: Int? = null,
    val heightOfTree: Int? = null,
    override val id: String,
    val images: List<String> = emptyList<String>(),
    val isOrganic: Boolean? = null,
    override val isReadyToHarvest: Boolean = false,
    val isVerified: Boolean? = null,
    val lastHarvestDate: String? = null,
    val nextHarvestDate: String? = null,
    val numberOfNuts: Int? = null,
    val numberOfTrees: Int? = null,
    val nutsFromLastHarvest: Int? = null,
    override val score: Int = 0,
    val tenderCoconutVariety: String? = null,
    val updatedAt: String? = null,
    override val meta: List<MetaTagsDto> = emptyList()
): CropDto()