package com.example.markhetbuyerclient.reservations.domain.modal

enum class ReservationStatus {
	PENDING,
	BOOKED,
	REJECTED,
	COMPLETED,
	CANCELLED
}

fun getStatus(status: String): ReservationStatus {
	return when(status.uppercase()){
		"PENDING" -> ReservationStatus.PENDING
		"BOOKED" -> ReservationStatus.BOOKED
		"REJECTED" -> ReservationStatus.REJECTED
		"COMPLETED" -> ReservationStatus.COMPLETED
		"CANCELLED" -> ReservationStatus.CANCELLED
		else -> ReservationStatus.PENDING
	}
}

fun getStatusName(status: ReservationStatus): String {
	return when(status){
		ReservationStatus.PENDING -> "PENDING"
		ReservationStatus.BOOKED -> "BOOKED"
		ReservationStatus.REJECTED -> "REJECTED"
		ReservationStatus.COMPLETED -> "COMPLETED"
		ReservationStatus.CANCELLED -> "CANCELED"
	}
}