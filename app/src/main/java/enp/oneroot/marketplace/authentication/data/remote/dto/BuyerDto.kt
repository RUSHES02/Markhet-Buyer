package enp.oneroot.marketplace.authentication.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class BuyerDto(
    val cropNames: List<String>,
    val deviceId: String,
    val district: String,
    val fcmToken: String,
    val id: String,
    val identity: String,
    val isVerified: Boolean,
    val language: String,
    val mobileNumber: String,
    val name: String,
    val pincode: String,
    val taluk: String,
    val village: String,

    val latitude: Double? = null,
    val longitude: Double? = null,
    val profileImage: String? = null,
    val score: Int = 0,
    val userPlan: String? = null,
)