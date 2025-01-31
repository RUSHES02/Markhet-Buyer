package enp.oneroot.marketplace.priceControl.domain.modal

data class PriceUpdate(
	val message: String,
	val status: Int,
	val price: Price
)
