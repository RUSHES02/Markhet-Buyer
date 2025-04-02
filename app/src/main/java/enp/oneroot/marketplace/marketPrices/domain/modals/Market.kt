package enp.oneroot.marketplace.marketPrices.domain.modals


data class Market(
	val createdAt: String,
	val cropNames: List<String> = emptyList(),
	val district: String,
	val id: String,
	val marketPrices: List<MarketPrice> = emptyList<MarketPrice>(),
	val name: String,
	val pincode: String,
	val taluk: String,
	val updatedAt: String
)