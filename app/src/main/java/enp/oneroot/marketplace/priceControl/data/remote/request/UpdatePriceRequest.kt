package enp.oneroot.marketplace.priceControl.data.remote.request

import kotlinx.serialization.Serializable

@Serializable
data class UpdatePriceRequest(
    val price: Double
)