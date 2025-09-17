package enp.oneroot.marketplace.orders.presentation.viewmodel

import androidx.lifecycle.ViewModel
import enp.oneroot.marketplace.orders.domain.OrdersRepository

class OrdersViewModel(
    private val ordersRepository: OrdersRepository,
): ViewModel() {
}