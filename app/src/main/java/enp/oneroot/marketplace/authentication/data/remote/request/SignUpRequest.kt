package enp.oneroot.marketplace.authentication.data.remote.request

import kotlinx.serialization.Serializable

@Serializable
data class SignUpRequest(
    val cropNames: List<String>,
    val deviceId: String,
    val district: String,
    val fcmToken: String,
    val identity: String,
    val language: String,
    val mobileNumber: String,
    val name: String,
    val pincode: String,
    val taluk: String,
    val village: String,
    val meta: List<MetaTagsRequest> = emptyList<MetaTagsRequest>()
)

@Serializable
data class MetaTagsRequest(
    val key: String,
    val value: String,
)
