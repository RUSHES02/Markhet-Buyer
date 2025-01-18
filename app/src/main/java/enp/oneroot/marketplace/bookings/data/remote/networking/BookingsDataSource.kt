package enp.oneroot.marketplace.bookings.data.remote.networking

import enp.oneroot.marketplace.bookings.data.remote.dto.BookingDto
import enp.oneroot.marketplace.bookings.data.remote.dto.UpsertBookingDto
import enp.oneroot.marketplace.bookings.data.remote.request.CreateReservationRequest
import enp.oneroot.marketplace.bookings.data.remote.request.UpdateReservationRequest
import enp.oneroot.marketplace.core.data.networking.constructUrl
import enp.oneroot.marketplace.core.data.networking.safeCall
import enp.oneroot.marketplace.core.domain.util.NetworkError
import enp.oneroot.marketplace.core.domain.util.Result
import enp.oneroot.marketplace.bookings.data.remote.dto.BookingListDto
import enp.oneroot.marketplace.core.data.networking.cropJson
import enp.oneroot.marketplace.core.domain.util.map
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.request.headers
import io.ktor.client.request.patch
import io.ktor.client.request.post
import io.ktor.client.request.setBody

class BookingsDataSource(
	private val httpClient: HttpClient,
) {
	private val TAG = "Bookings Data Source"
	
	suspend fun createReservation(request: CreateReservationRequest): Result<UpsertBookingDto, NetworkError> {
		return safeCall<UpsertBookingDto> {
			httpClient.post(
				urlString = constructUrl("/reservations")
			){
				setBody(request)
			}
		}
	}
	
	suspend fun updateReservation(id: String, request: UpdateReservationRequest): Result<UpsertBookingDto, NetworkError> {
		return safeCall<UpsertBookingDto> {
			httpClient.patch(
				urlString = constructUrl("/reservations/${id}/status")
			){
				setBody(request)
			}
		}
	}
	
	suspend fun getBookingById(id: String, language: String): Result<BookingDto, NetworkError> {
		return safeCall<String> {
			httpClient.patch(
				urlString = constructUrl("/reservations/${id}")
			){
				headers{
					append("Accept-Language", language)
				}
			}
		}.map {
			cropJson.decodeFromString(BookingDto.serializer(), it)
			
		}
	}

	suspend fun getReservations(language: String): Result<BookingListDto, NetworkError>{
		return safeCall<String> {
			httpClient.get(
				urlString = constructUrl("/reservations")
			){
				headers{
					append("Accept-Language", language)
				}
			}
		}.map {
			cropJson.decodeFromString(BookingListDto.serializer(), it)
		}
	}
}