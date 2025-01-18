package enp.oneroot.marketplace.authentication.domain.modal

import enp.oneroot.marketplace.core.domain.modal.Buyer

data class Auth(
	val accessToken: String? = "",
	val message: String = "",
	val refreshToken: String? = "",
	val status: Int = 0,
	val buyer: Buyer = Buyer()
)
