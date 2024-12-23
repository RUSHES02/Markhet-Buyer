package com.example.markhetbuyerclient.bookings.data.remote.mapper

import com.example.markhetbuyerclient.bookings.data.remote.dto.InintReservationDto
import com.example.markhetbuyerclient.bookings.data.remote.dto.TenderCoconutReservationDto
import com.example.markhetbuyerclient.bookings.domain.modal.Reservation
import com.example.markhetbuyerclient.home.data.remote.mapper.toTenderCoconut
import com.example.markhetbuyerclient.home.domain.modal.Crop

fun InintReservationDto.toReservation(): Reservation<out Crop> {
	return Reservation(
		createdAt = createdAt,
		id = id,
		price = price,
		reservationDate = reservationDate,
		status = status,
		updatedAt = updatedAt,
	)
}

fun TenderCoconutReservationDto.toReservation(): Reservation<out Crop> {
	return Reservation(
		createdAt = createdAt,
		id = id,
		price = price,
		reservationDate = reservationDate,
		status = status,
		updatedAt = updatedAt,
		crop = crop.toTenderCoconut()
	)
}