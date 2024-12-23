package com.example.markhetbuyerclient.bookings.data.remote.mapper

import com.example.markhetbuyerclient.bookings.data.remote.dto.InintBookingDto
import com.example.markhetbuyerclient.bookings.data.remote.dto.TenderCoconutBookingDto
import com.example.markhetbuyerclient.bookings.domain.modal.Booking
import com.example.markhetbuyerclient.home.data.remote.mapper.toTenderCoconut
import com.example.markhetbuyerclient.home.domain.modal.Crop
import com.example.markhetbuyerclient.bookings.domain.modal.getStatus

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

fun TenderCoconutBookingDto.toReservation(): Booking<out Crop> {
	return Booking(
		createdAt = createdAt,
		reservationId = id,
		price = price,
		reservationDate = reservationDate,
		status = getStatus(status),
		updatedAt = updatedAt,
		crop = crop.toTenderCoconut()
	)
}