package enp.oneroot.marketplace.profile.data.remote.dto

import enp.oneroot.marketplace.authentication.data.remote.dto.BuyerDto
import kotlinx.serialization.Serializable

@Serializable
data class UpdateUserDto(
    val data: BuyerDto,
    val message: String,
    val status: Int
)