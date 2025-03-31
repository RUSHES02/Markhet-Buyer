package enp.oneroot.marketplace.marketPrices.domain.modals

import enp.oneroot.marketplace.core.domain.CropTypes


data class MarketPrice(
	val createdAt: String,
	val cropType: CropTypes,
	val cropVariety: String,
	val id: String,
	val price: Float,
	val updatedAt: String
)