package enp.oneroot.marketplace.bookings.data.remote.mapper

import enp.oneroot.marketplace.bookings.data.remote.dto.InintBookingDto
import enp.oneroot.marketplace.bookings.data.remote.dto.BookingDto
import enp.oneroot.marketplace.bookings.domain.modal.Booking
import enp.oneroot.marketplace.home.data.remote.mapper.toTenderCoconut
import enp.oneroot.marketplace.home.domain.modal.Crop
import enp.oneroot.marketplace.bookings.domain.modal.getStatus
import enp.oneroot.marketplace.home.data.remote.dto.BananaDto
import enp.oneroot.marketplace.home.data.remote.dto.DryCoconutDto
import enp.oneroot.marketplace.home.data.remote.dto.TenderCoconutDto
import enp.oneroot.marketplace.home.data.remote.dto.TurmericDto
import enp.oneroot.marketplace.home.data.remote.mapper.toBanana
import enp.oneroot.marketplace.home.data.remote.mapper.toDryCoconut
import enp.oneroot.marketplace.home.data.remote.mapper.toTurmeric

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
			else -> null
		}
	)
}