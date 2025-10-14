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
    val distance: Double = 0.0,

    val cropType: CropTypes,
    val cropVariety: String? = null,

    val village: String,
    val district: String,
    val taluk: String,

    val measure: String,
    val minQuantity: Float,
    val moisturePercent: Float? = null,
    val unit: String,
    val priceMeasure: String,
    val priceRate: Float,
    val quality: String? = null,

    val specificationEn: String? = null,
    val specificationKn: String? = null,
    val specificationTe: String? = null,

    val termsAndConditionsEn: String? = null,
    val termsAndConditionsKn: String? = null,
    val termsAndConditionsTe: String? = null,

    val expiresAt: String,
    val createdAt: String,
    val updatedAt: String,

    val interestedList: List<String> = emptyList(),
)
