package enp.oneroot.marketplace.orders.presentation.state

data class InterestedState(
    val loading: Boolean = false,
    val success: Boolean = false,
    val message: String = ""
)
