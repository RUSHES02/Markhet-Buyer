package enp.oneroot.marketplace.home.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
@SerialName("Banana")
data class BananaDto(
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

    // ===== Banana-specific fields =====
    val bananaVariety: String? = null,
    val tarShape: String? = null,
    val tarWeight: Float? = null,
    val numberOfTrees: Int? = null,
    val numberOfTreesRTH: Int? = null,
    val generalHarvestCycleInDays: Int? = null,
    val cutCount: Int? = null,
    val cutType: String? = null,
    val updatedAt: String? = null,
): CropDto()