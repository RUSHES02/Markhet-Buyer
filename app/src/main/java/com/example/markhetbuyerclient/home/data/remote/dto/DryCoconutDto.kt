package com.example.markhetbuyerclient.home.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
@SerialName("Dry Coconut")
data class DryCoconutDto(
    override val id: String,
    override val farm: FarmDto,
    override val isReadyToHarvest: Boolean? = false,
    override val score: Int,
    override val meta: List<MetaTagsDto> = emptyList(),
    val createdAt: String? = null,
    val generalHarvestCycleInDays: Int? = null,
    val images: List<String> = emptyList<String>(),
    val isHarvested: Boolean = false,
    val isOnTree: Boolean? = null,
    val isVerified: Boolean? = null,
    val isWithHusk: Boolean? = null,
    val isWithSemiHusk: Boolean? = null,
    val numberOfNutsAvailable: Int? = null,
    val readyToHarvestDate: String? = null,
    val updatedAt: String? = null
): CropDto()