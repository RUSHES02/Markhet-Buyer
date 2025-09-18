package enp.oneroot.marketplace.orders.presentation.modal

data class OrdersOverview(
    val id: String,
    val companyDetails: CompanyDetails,

    val measure: String,
    val minQuantity: Float,
    val unit: String,
    val moisturePercent: Float? = null,

    val priceMeasure: String,
    val priceRate: Float,

    val expiresAt: String,
)
