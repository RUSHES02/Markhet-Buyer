package enp.oneroot.marketplace.authentication.domain.modal

data class RefreshToken(
	val accessToken: String,
	val refreshToken: String
)