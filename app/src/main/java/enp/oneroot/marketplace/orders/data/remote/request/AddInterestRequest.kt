package enp.oneroot.marketplace.orders.data.remote.request

import kotlinx.serialization.Serializable

@Serializable
data class AddInterestRequest(
    val commitDate: String,
    val poId: String,
    val quantity: Int
)