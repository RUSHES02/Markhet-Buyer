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
    val cropVariety: String,
    val district: String,
    val expiresAt: String,
    val id: String,
    val interests: List<String>,
    val isActive: Boolean,
    val measure: String,
    val minQuantity: Int,
    val moisturePercent: Int,
    val price_measure: String,
    val price_rate: Int,
    val quality: String,
    val specification_en: String,
    val specification_kn: String,
    val specification_te: String,
    val taluk: String,
    val termsAndConditions_en: String,
    val termsAndConditions_kn: String,
    val termsAndConditions_te: String,
    val unit: String,
    val updatedAt: String,
    val village: String
)