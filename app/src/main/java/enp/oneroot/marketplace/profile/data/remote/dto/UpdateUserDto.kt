package enp.oneroot.marketplace.profile.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class UpdateUserDto(
    val data: UserDto,
    val message: String,
    val status: Int
)