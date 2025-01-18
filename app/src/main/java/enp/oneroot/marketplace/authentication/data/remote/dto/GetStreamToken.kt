package enp.oneroot.marketplace.authentication.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class GetStreamTokenDto(
    val data: StreamTokenDto,
    val message: String,
    val status: Int
)

@Serializable
data class StreamTokenDto(
    val token: String
)