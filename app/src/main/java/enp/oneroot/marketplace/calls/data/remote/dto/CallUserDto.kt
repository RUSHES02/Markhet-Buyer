package enp.oneroot.marketplace.calls.data.remote.dto

import enp.oneroot.marketplace.priceControl.data.remote.dto.PriceDto
import kotlinx.serialization.Serializable

@Serializable
data class CallUserDto(
    val createdAt: String? = null,
    val dailyPrices: List<PriceDto> = emptyList<PriceDto>(),
    val id: String? = null,
    val identity: String? = null,
    val name: String? = null,
    val village: String? = null
)