package enp.oneroot.marketplace.home.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
@SerialName("Banana")
data class BananaDto(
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

    val bananaVariety: String? = null,
    val cutCount: Int? = null,
    val cutType: String? = null,
    val generalHarvestCycleInDays: Int? = null,
    val numberOfTrees: Int? = null,
    val numberOfTreesRTH: Int? = null,
    val readyToHarvestDate: String? = null,
    val tarShape: String? = null,
    val tarWeight: Double? = null
): CropDto()