package enp.oneroot.marketplace.orders.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class GetPoDto(
    val message: String,
    val status: Int,
    val data: PurchaseOrderDto
)
