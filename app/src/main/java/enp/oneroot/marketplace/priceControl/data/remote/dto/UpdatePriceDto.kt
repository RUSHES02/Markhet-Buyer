package enp.oneroot.marketplace.priceControl.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class UpdatePriceDto(
    val data: PriceDto,
    val message: String,
    val status: Int
)