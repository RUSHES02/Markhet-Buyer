package enp.oneroot.marketplace.calls.data.remote.request

import kotlinx.serialization.Serializable

@Serializable
data class CreateCallRequest(
    val cropId: String? = null,
    val cropName: String,
    val fromId: String,
    val toId: String,
    val serviceNumber: String
)