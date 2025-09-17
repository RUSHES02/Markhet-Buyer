package enp.oneroot.marketplace.orders.data.remote.request

data class AddInterestRequest(
    val commitDate: String,
    val poId: String,
    val quantity: Int
)