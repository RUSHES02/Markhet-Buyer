package enp.oneroot.marketplace.profile.data.remote.request

import kotlinx.serialization.Serializable

@Serializable
data class LogoutUserRequest(
    val deviceId: String,
    val userId: String
)