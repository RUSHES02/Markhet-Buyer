package enp.oneroot.marketplace.authentication.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class RefreshTokenResponse(
	val message: String,
	val status: Int,
	val data: RefreshTokenDto
)
