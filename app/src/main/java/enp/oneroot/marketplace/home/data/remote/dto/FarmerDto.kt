package enp.oneroot.marketplace.home.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class FarmerDto(
    val createdAt: String? = null,
    val cropNames: List<String>? = emptyList<String>(),
    val dailyPrice: Double? = null,
    val deviceId: String? = null,
    val district: String? = null,
    val fcmToken: String? = null,
    val id: String,
    val identity: String? = null,
    val isVerified: Boolean? = null,
    val language: String? = null,
    val mobileNumber: String? = null,
    val name: String? = null,
    val pincode: String? = null,
    val taluk: String? = null,
    val updatedAt: String? = null,
    val village: String? = null,
    val preferredPaymentModes: List<String>? = emptyList<String>(),
    val knownLanguages: List<String>? = emptyList<String>(),

    val profileImage: String? = null,
    val userPlan: String? = null,
)