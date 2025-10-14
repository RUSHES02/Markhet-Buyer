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
    val infoList: List<String> = emptyList(),

    val priceMeasure: String,
    val priceRate: Float,

    val expiresAt: String,

    val markedInterested: Boolean = false
)
