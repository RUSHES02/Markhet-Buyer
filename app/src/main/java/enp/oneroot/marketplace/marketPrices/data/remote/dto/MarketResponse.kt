package enp.oneroot.marketplace.marketPrices.data.remote.dto

import enp.oneroot.marketplace.marketPrices.data.remote.dto.MarketDto
import kotlinx.serialization.Serializable

@Serializable
data class MarketResponse(
	val status: Int,
	val message: String? = null,
	val data: List<MarketDto> = emptyList<MarketDto>()
)
