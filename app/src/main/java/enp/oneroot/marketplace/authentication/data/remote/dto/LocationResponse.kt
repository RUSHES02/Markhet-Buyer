package enp.oneroot.marketplace.authentication.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class LocationResponse(
    val data: LocationDto,
    val message: String,
    val status: Int
)

@Serializable
data class LocationDto(
    val district: String,
    val pincode: String,
    val state: String,
    val taluk: String,
    val village: String
)