package enp.oneroot.marketplace.authentication.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class AuthenticateDto(
    val message: String,
    val status: Int,
    val data: AuthUserDto
)