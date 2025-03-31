package enp.oneroot.marketplace.marketPrices.presentation.modals

import enp.oneroot.marketplace.core.domain.CropTypes

data class MarketPriceUi(
	val cropVariety: String,
	val price: String,
	val marketPriceId: String,
	val cropType: CropTypes
)
