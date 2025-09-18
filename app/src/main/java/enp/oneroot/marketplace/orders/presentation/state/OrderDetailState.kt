package enp.oneroot.marketplace.orders.presentation.state

import enp.oneroot.marketplace.orders.domain.modal.PurchaseOrder

data class OrderDetailState(
    val loading: Boolean = false,
    val success: Boolean = false,
    val orderDetail: PurchaseOrder? = null
)
