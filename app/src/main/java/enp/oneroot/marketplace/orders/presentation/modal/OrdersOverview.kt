package enp.oneroot.marketplace.orders.presentation.modal

import enp.oneroot.marketplace.core.domain.CropTypes

data class OrdersOverview(
    val id: String,
    val cropType: CropTypes,
    val companyDetails: CompanyDetails,

    val measure: String,
    val minQuantity: Float,
    val unit: String,
    val moisturePercent: Float? = null,

    val priceMeasure: String,
    val priceRate: Float,

    val expiresAt: String,
)
