package enp.oneroot.marketplace.bookings.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class UpsertBookingDto(
    val data: InintBookingDto,
    val message: String,
    val status: Int
)