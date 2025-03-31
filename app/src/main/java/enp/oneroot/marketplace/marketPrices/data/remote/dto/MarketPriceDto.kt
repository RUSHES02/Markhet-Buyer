package enp.oneroot.marketplace.marketPrices.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class MarketPriceDto(
    val createdAt: String,
    val cropName: String? = null,
    val cropVariety: String? = null,
    val id: String? = null,
    val price: Float? = null,
    val updatedAt: String
)