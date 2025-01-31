package enp.oneroot.marketplace.bookings.data.remote.dto

import enp.oneroot.marketplace.core.data.networking.CropDtoSerializer
import enp.oneroot.marketplace.home.data.remote.dto.CropDto
import kotlinx.serialization.Polymorphic
import kotlinx.serialization.Serializable

@Serializable
data class BookingDto(
	val createdAt: String,
	val id: String,
	val price: Double,
	val reservationDate: String,
	val status: String,
	val updatedAt: String,
	val crop: @Serializable(with = CropDtoSerializer::class) CropDto
)
