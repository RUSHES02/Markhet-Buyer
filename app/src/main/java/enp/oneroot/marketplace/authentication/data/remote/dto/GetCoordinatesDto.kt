package enp.oneroot.marketplace.authentication.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class GetCoordinatesDto(
    val data: CoordsDto,
    val message: String,
    val status: Int
)