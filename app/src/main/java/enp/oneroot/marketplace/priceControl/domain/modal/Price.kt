package enp.oneroot.marketplace.priceControl.domain.modal

import enp.oneroot.marketplace.core.domain.CropTypes

data class Price(
	val cropType: CropTypes,
	val cropVariety: String,
	val id: String = "",
	var price: Double = 0.0,
)
