package com.example.markhetbuyerclient.reservations.data.remote.mapper

import com.example.markhetbuyerclient.reservations.data.remote.dto.InintReservationDto
import com.example.markhetbuyerclient.reservations.data.remote.dto.TenderCoconutReservationDto
import com.example.markhetbuyerclient.reservations.domain.modal.Reservation
import com.example.markhetbuyerclient.home.data.remote.mapper.toTenderCoconut
import com.example.markhetbuyerclient.home.domain.modal.Crop
import com.example.markhetbuyerclient.reservations.domain.modal.getStatus

fun InintReservationDto.toReservation(): Reservation<out Crop> {
	return Reservation(
		createdAt = createdAt,
		reservationId = id,
		price = price,
		reservationDate = reservationDate,
		status = getStatus(status),
		updatedAt = updatedAt,
	)
}

fun TenderCoconutReservationDto.toReservation(): Reservation<out Crop> {
	return Reservation(
		createdAt = createdAt,
		reservationId = id,
		price = price,
		reservationDate = reservationDate,
		status = getStatus(status),
		updatedAt = updatedAt,
		crop = crop.toTenderCoconut()
	)
}