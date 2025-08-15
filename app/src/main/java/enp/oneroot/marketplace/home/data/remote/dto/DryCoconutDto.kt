package enp.oneroot.marketplace.home.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
@SerialName("Dry Coconut")
data class DryCoconutDto(
    override val id: String,
    override val farm: FarmDto,
    override val isReadyToHarvest: Boolean? = false,
    override val score: Int? = 0,
    override val meta: List<MetaTagsDto> = emptyList(),
    override val isPremium: Boolean? = false,
    override val measure: String? = null,
    override val price: String? = null,
    override val quantity: Int? = null,
    override val cropCoordinates: CoordinatesDto?,
    override val cropReportedType: String?,
    override val createdAt: String?,

    val generalHarvestCycleInDays: Int? = null,
    val images: List<String> = emptyList<String>(),
    val isHarvested: Boolean? = false,
    val isOnTree: Boolean? = null,
    val isVerified: Boolean? = null,
    val isWithHusk: Boolean? = null,
    val isWithSemiHusk: Boolean? = null,
    val numberOfNutsAvailable: Int? = null,
    val readyToHarvestDate: String? = null,
    val updatedAt: String? = null
): CropDto()