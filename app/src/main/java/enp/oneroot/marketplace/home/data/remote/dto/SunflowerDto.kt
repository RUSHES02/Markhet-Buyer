package enp.oneroot.marketplace.home.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
@SerialName("Sunflower")
data class SunflowerDto(
    override val farm: FarmDto,
    override val id: String,
    override val isReadyToHarvest: Boolean?,
    override val score: Int?,
    override val meta: List<MetaTagsDto>,
    override val isPremium: Boolean?,
    override val measure: String?,
    override val price: Int?,
    override val quantity: Int?,
    override val cropCoordinates: CoordinatesDto?,
    override val cropReportedType: String?,
    override val createdAt: String?,
    override val images: List<String>?,
    override val isVerified: Boolean?,
    val sunflowerVariety: String? = null,
): CropDto()