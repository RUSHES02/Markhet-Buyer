package com.example.markhetbuyerclient.home.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
@SerialName("Turmeric")
data class TurmericDto(
    override val id: String,
    override val farm: FarmDto,
    override val isReadyToHarvest: Boolean? = false,
    override val score: Int,
    override val meta: List<MetaTagsDto> = emptyList(),
    val bulbQuantity: Double? = null,
    val createdAt: String? = null,
    val fingerQuantity: Double? = null,
    val generalHarvestCycleInDays: Int? = null,
    val images: List<String>? = null,
    val isDoublePolished: Boolean? = null,
    val isIPM: Boolean? = null,
    val isOrganic: Boolean? = null,
    val isPolished: Boolean? = null,
    val isRaw: Boolean? = null,
    val isRegular: Boolean? = null,
    val isSinglePolished: Boolean? = null,
    val isUnpolished: Boolean? = null,
    val isVerified: Boolean? = false,
    val isHarvested: Boolean? = false,
    val readyToHarvestDate: String? = null,
    val region: String? = null,
    val totalQuantity: Double? = null,
    val turmericVariety: String? = null,
    val updatedAt: String? = null
): CropDto()