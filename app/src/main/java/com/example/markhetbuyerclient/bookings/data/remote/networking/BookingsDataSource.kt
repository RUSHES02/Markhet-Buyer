package com.example.markhetbuyerclient.bookings.data.remote.networking

import com.example.markhetbuyerclient.bookings.data.remote.dto.BookingDto
import com.example.markhetbuyerclient.bookings.data.remote.dto.UpsertBookingDto
import com.example.markhetbuyerclient.bookings.data.remote.request.CreateReservationRequest
import com.example.markhetbuyerclient.bookings.data.remote.request.UpdateReservationRequest
import com.example.markhetbuyerclient.core.data.networking.constructUrl
import com.example.markhetbuyerclient.core.data.networking.safeCall
import com.example.markhetbuyerclient.core.domain.util.NetworkError
import com.example.markhetbuyerclient.core.domain.util.Result
import com.example.markhetbuyerclient.bookings.data.remote.dto.BookingListDto
import com.example.markhetbuyerclient.core.data.networking.cropJson
import com.example.markhetbuyerclient.core.domain.util.map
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