package enp.oneroot.marketplace.orders.presentation.state

import enp.oneroot.marketplace.orders.domain.modal.PurchaseOrder

data class OrdersListState(
    val loading: Boolean = false,
    val success: Boolean = false,
    val ordersList: List<PurchaseOrder> = emptyList()
)
