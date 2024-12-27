package com.example.markhetbuyerclient.bookings.domain.modal

enum class BookingStatus {
    INITIATED,
	PENDING,
	BOOKED,
	REJECTED,
	COMPLETED,
	CANCELLED
}

fun getStatus(status: String): BookingStatus {
	return when(status.uppercase()){
		"PENDING" -> BookingStatus.PENDING
		"BOOKED" -> BookingStatus.BOOKED
		"REJECTED" -> BookingStatus.REJECTED
		"COMPLETED" -> BookingStatus.COMPLETED
		"CANCELLED" -> BookingStatus.CANCELLED
		else -> BookingStatus.PENDING
	}
}

fun getStatusName(status: BookingStatus): String {
	return when(status){
		BookingStatus.PENDING -> {
			"PENDING"
		}
		BookingStatus.BOOKED -> {
			"BOOKED"
		}
		BookingStatus.REJECTED -> {
			"REJECTED"
		}
		BookingStatus.COMPLETED -> {
			"COMPLETED"
		}
		BookingStatus.CANCELLED -> {
			"CANCELED"
		}
		
		BookingStatus.INITIATED -> "INITIATED"
	}
}