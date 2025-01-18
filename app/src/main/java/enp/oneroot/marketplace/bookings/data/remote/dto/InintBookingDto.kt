package enp.oneroot.marketplace.bookings.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class InintBookingDto(
    val createdAt: String,
    val id: String,
    val price: Double,
    val reservationDate: String,
    val status: String,
    val updatedAt: String
)