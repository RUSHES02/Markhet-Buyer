package enp.oneroot.marketplace.home.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
@SerialName("Tender Coconut")
data class TenderCoconutDto(
    override val id: String,
    override val farm: FarmDto,
    override val isReadyToHarvest: Boolean? = false,
    override val score: Int? = 0,
    override val meta: List<MetaTagsDto> = emptyList(),
    override val isPremium: Boolean? = false,
    override val measure: String? = null,
    override val price: Int? = null,
    override val quantity: Int? = null,
    override val cropCoordinates: CoordinatesDto?,
    override val cropReportedType: String?,
    override val createdAt: String?,
    override val images: List<String>? = emptyList(),
    override val isVerified: Boolean? = false,

    val ageOfTree: Int? = null,
    val chutePercentage: Int? = null,
    val generalHarvestCycleInDays: Int? = null,
    val heightOfTree: Int? = null,
    val isOrganic: Boolean? = null,
    val lastHarvestDate: String? = null,
    val nextHarvestDate: String? = null,
    val numberOfNuts: Int? = null,
    val numberOfTrees: Int? = null,
    val nutsFromLastHarvest: Int? = null,
    val tenderCoconutVariety: String? = null,
    val updatedAt: String? = null,

    val cropName: String,
    val hasSpots: Boolean? = null,
    val isImageVarified: Boolean,
): CropDto()