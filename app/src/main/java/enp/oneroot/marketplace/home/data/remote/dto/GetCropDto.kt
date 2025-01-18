package enp.oneroot.marketplace.home.data.remote.dto

import enp.oneroot.marketplace.core.data.networking.CropDtoSerializer
import kotlinx.serialization.Serializable

@Serializable
data class GetCropDto(
	val data: @Serializable(with = CropDtoSerializer::class) CropDto,
	val message: String? = null,
	val status: Int
)