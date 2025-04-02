package enp.oneroot.marketplace.marketPrices.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class MarketDto(
    val createdAt: String,
    val cropNames: List<String>? = emptyList(),
    val district: String? = null,
    val id: String? = null,
    val marketPrices: List<MarketPriceDto>? = emptyList<MarketPriceDto>(),
    val name: String? = null,
    val pincode: String? = null,
    val taluk: String? = null,
    val updatedAt: String
)