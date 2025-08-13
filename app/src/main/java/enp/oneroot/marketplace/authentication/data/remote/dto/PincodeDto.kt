package enp.oneroot.marketplace.authentication.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class PincodeDto(
    val data: String,
    val message: String,
    val status: Int
)