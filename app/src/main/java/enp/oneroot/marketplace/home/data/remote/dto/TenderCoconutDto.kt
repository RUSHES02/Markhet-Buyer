package enp.oneroot.marketplace.home.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
@SerialName("Tender Coconut")
data class TenderCoconutDto(
    override val id: String,
    override val farm: FarmDto,
    override val isVerified: Boolean? = false,
    override val isReadyToHarvest: Boolean? = false,
    override val nextHarvestDate: String? = null,
    override val score: Int? = 0,
    override val meta: List<MetaTagsDto> = emptyList(),
    override val isPremium: Boolean? = false,
    override val measure: String? = null,
    override val price: Int? = null,
    override val quantity: Float? = null,
    override val cropCoordinates: CoordinatesDto? = null,
    override val cropStatus: String? = null,
    override val createdAt: String? = null,
    override val images: List<String>? = emptyList(),
    override val cropName: String,
    override val otherVarietySelected: Boolean? = null,
    override val otherVarietyName: String? = null,
    override val isImageVarified: Boolean? = false,

    // ===== Tender Coconut–specific fields =====
    val ageOfTree: Float? = null,
    val numberOfTrees: Int? = null,
    val numberOfNuts: Int? = null,
    val isOrganic: Boolean? = null,
    val heightOfTree: Float? = null,
    val chutePercentage: Float? = null,
    val tenderCoconutVariety: String? = null,
    val lastHarvestDate: String? = null,
    val nutsFromLastHarvest: Int? = null,
    val generalHarvestCycleInDays: Int? = null,
    val hasSpots: Boolean? = null,
    val updatedAt: String? = null,
): CropDto()