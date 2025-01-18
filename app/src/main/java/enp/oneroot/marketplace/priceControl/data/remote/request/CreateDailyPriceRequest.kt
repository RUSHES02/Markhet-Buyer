package enp.oneroot.marketplace.priceControl.data.remote.request

import kotlinx.serialization.Serializable

@Serializable
data class CreateDailyPriceRequest(
    val cropName: String,
    val cropVariety: String,
    val price: Double
)