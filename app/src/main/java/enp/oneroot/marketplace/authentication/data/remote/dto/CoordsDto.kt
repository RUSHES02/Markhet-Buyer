package enp.oneroot.marketplace.authentication.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class CoordsDto(
    val latitude: Double = 0.0,
    val longitude: Double = 0.0
)