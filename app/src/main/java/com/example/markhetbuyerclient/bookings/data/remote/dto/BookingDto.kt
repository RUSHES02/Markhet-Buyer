package com.example.markhetbuyerclient.bookings.data.remote.dto

import com.example.markhetbuyerclient.core.data.networking.CropDtoSerializer
import com.example.markhetbuyerclient.home.data.remote.dto.CropDto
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
