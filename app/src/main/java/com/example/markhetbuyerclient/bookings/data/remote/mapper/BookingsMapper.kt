package com.example.markhetbuyerclient.bookings.data.remote.mapper

import com.example.markhetbuyerclient.bookings.data.remote.dto.InintBookingDto
import com.example.markhetbuyerclient.bookings.data.remote.dto.BookingDto
import com.example.markhetbuyerclient.bookings.domain.modal.Booking
import com.example.markhetbuyerclient.home.data.remote.mapper.toTenderCoconut
import com.example.markhetbuyerclient.home.domain.modal.Crop
import com.example.markhetbuyerclient.bookings.domain.modal.getStatus
import com.example.markhetbuyerclient.home.data.remote.dto.BananaDto
import com.example.markhetbuyerclient.home.data.remote.dto.DryCoconutDto
import com.example.markhetbuyerclient.home.data.remote.dto.TenderCoconutDto
import com.example.markhetbuyerclient.home.data.remote.dto.TurmericDto
import com.example.markhetbuyerclient.home.data.remote.mapper.toBanana
import com.example.markhetbuyerclient.home.data.remote.mapper.toDryCoconut
import com.example.markhetbuyerclient.home.data.remote.mapper.toTurmeric

fun InintBookingDto.toReservation(): Booking<out Crop> {
	return Booking(
		createdAt = createdAt,
		reservationId = id,
		price = price,
		reservationDate = reservationDate,
		status = getStatus(status),
		updatedAt = updatedAt,
	)
}

fun BookingDto.toReservation(): Booking<out Crop> {
	return Booking(
		createdAt = createdAt,
		reservationId = id,
		price = price,
		reservationDate = reservationDate,
		status = getStatus(status),
		updatedAt = updatedAt,
		crop = when(crop){
			is TenderCoconutDto -> {
				crop.toTenderCoconut()
			}
			is DryCoconutDto -> {
				crop.toDryCoconut()
			}
			
			is TurmericDto -> {
				crop.toTurmeric()
			}
			is BananaDto -> {
				crop.toBanana()
			}
		}
	)
}