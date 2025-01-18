package enp.oneroot.marketplace.authentication.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class RefreshTokenDto(
    val accessToken: String,
    val refreshToken: String
)