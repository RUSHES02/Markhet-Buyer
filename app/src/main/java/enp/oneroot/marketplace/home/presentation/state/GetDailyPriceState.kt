package enp.oneroot.marketplace.home.presentation.state

import enp.oneroot.marketplace.priceControl.domain.modal.Price

data class GetDailyPriceState(
	val loading: Boolean = false,
	val success: Boolean = false,
	val priceList: List<Price> = emptyList()
)
