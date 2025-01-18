package enp.oneroot.marketplace.authentication.presentation.state

import enp.oneroot.marketplace.authentication.domain.modal.StreamToken

data class GetStreamTokenState(
	val loading: Boolean = false,
	val success: Boolean = false,
	val data: StreamToken? = StreamToken(),
)
