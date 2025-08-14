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

    val activity: Int,
    val createdAt: String,
    val lastActiveAt: String,
    val latitude: Double,
    val longitude: Double,
    val onApp: Boolean,
    val profileImage: String,
    val score: Int,
    val updatedAt: String,
    val userPlan: String,
    val userStatus: String,
)