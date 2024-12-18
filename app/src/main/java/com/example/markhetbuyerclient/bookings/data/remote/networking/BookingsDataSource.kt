package com.example.markhetbuyerclient.bookings.data.remote.networking

import com.example.markhetbuyerclient.bookings.data.remote.dto.ReservationListDto
import com.example.markhetbuyerclient.bookings.data.remote.dto.SingleReservationDto
import com.example.markhetbuyerclient.bookings.data.remote.request.CreateReservationRequest
import com.example.markhetbuyerclient.bookings.data.remote.request.UpdateReservationRequest
import com.example.markhetbuyerclient.core.data.networking.constructUrl
import com.example.markhetbuyerclient.core.data.networking.safeCall
import com.example.markhetbuyerclient.core.domain.util.NetworkError
import com.example.markhetbuyerclient.core.domain.util.Result
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.request.patch
import io.ktor.client.request.post
import io.ktor.client.request.setBody

class BookingsDataSource(
	private val httpClient: HttpClient,
) {
	private val TAG = "Bookings Data Source"
	
	suspend fun createReservation(request: CreateReservationRequest): Result<SingleReservationDto, NetworkError> {
		return safeCall<SingleReservationDto> {
			httpClient.post(
				urlString = constructUrl("/reservations")
			){
				setBody(request)
			}
		}
	}
	
	suspend fun updateReservation(id: String, request: UpdateReservationRequest): Result<SingleReservationDto, NetworkError> {
		return safeCall<SingleReservationDto> {
			httpClient.patch(
				urlString = constructUrl("/reservations/${id}/status")
			){
				setBody(request)
			}
		}
	}
	
	suspend fun getReservationById(id: String): Result<SingleReservationDto, NetworkError> {
		return safeCall<SingleReservationDto> {
			httpClient.patch(
				urlString = constructUrl("/reservations/${id}")
			)
		}
	}
	
	suspend fun getReservations(): Result<ReservationListDto, NetworkError>{
		return safeCall<ReservationListDto> {
			httpClient.get(
				urlString = constructUrl("/reservations")
			)
		}
	}
}