package enp.oneroot.marketplace.orders.data.remote.dto

import enp.oneroot.marketplace.home.data.remote.dto.CoordinatesDto
import kotlinx.serialization.Serializable

@Serializable
data class PurchaseOrderDto(
    val companyName: String,
    val company_logo: String,
    val coordinates: CoordinatesDto,
    val createdAt: String,
    val cropName: String,
    val cropVariety: String? = null,
    val district: String,
    val expiresAt: String,
    val id: String,
    val interests: List<String> = emptyList(),
    val isActive: Boolean,
    val measure: String,
    val minQuantity: Float,
    val moisturePercent: Float? = null,
    val price_measure: String,
    val price_rate: Float,
    val quality: String? = null,
    val specification_en: String? = null,
    val specification_kn: String? = null,
    val specification_te: String? = null,
    val taluk: String,
    val termsAndConditions_en: String? = null,
    val termsAndConditions_kn: String? = null,
    val termsAndConditions_te: String? = null,
    val unit: String,
    val updatedAt: String,
    val village: String
)