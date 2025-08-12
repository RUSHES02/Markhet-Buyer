package enp.oneroot.marketplace.authentication.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class LocationListDto(
    val data: List<String>,
    val message: String,
    val status: Int
)