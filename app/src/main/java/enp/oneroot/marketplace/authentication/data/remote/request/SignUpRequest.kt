package enp.oneroot.marketplace.authentication.data.remote.request

import java.io.File

data class SignUpRequest(
    val name: String,
    val state: String,
    val district: String,
    val taluk: String,
    val village: String,
    val pincode: String,
    val mobileNumber: String,
    val identity: String,
    val language: String,
    val cropNames: List<String>,
    val deviceId: String,
    val fcmToken: String,
    val profileImage: File? = null
)