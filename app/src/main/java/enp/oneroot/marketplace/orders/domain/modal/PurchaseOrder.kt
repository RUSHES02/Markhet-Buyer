package enp.oneroot.marketplace.orders.domain.modal

import enp.oneroot.marketplace.core.domain.CropTypes
import enp.oneroot.marketplace.home.domain.modal.Coordinates

data class PurchaseOrder(
    val id: String,
    val companyName: String,
    val companyLogo: String,
    val isActive: Boolean,
    val isVerified: Boolean = true,
    val coordinates: Coordinates,
    val distance: Double,

    val cropType: CropTypes,
    val cropVariety: String,

    val village: String,
    val district: String,
    val taluk: String,

    val measure: String,
    val minQuantity: Int,
    val moisturePercent: Int,
    val unit: String,
    val price_measure: String,
    val price_rate: Int,
    val quality: String,

    val specification_en: String,
    val specification_kn: String,
    val specification_te: String,

    val termsAndConditions_en: String,
    val termsAndConditions_kn: String,
    val termsAndConditions_te: String,

    val expiresAt: String,
    val createdAt: String,
    val updatedAt: String,
)
