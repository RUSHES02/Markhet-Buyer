package enp.oneroot.marketplace.home.data.remote.dto

import enp.oneroot.marketplace.core.data.networking.CropDtoSerializer
import kotlinx.serialization.Polymorphic
import kotlinx.serialization.Serializable

@Serializable
data class GetCropsListDto(
    val data: List<@Serializable(with = CropDtoSerializer::class) CropDto> = emptyList<CropDto>(),
    val message: String? = null,
    val status: Int
)