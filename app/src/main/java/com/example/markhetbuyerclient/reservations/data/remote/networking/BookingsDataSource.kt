package com.example.markhetbuyerclient.reservations.data.remote.networking

import com.example.markhetbuyerclient.reservations.data.remote.dto.TenderCoconutReservationDto
import com.example.markhetbuyerclient.reservations.data.remote.dto.UpsertReservationDto
import com.example.markhetbuyerclient.reservations.data.remote.request.CreateReservationRequest
import com.example.markhetbuyerclient.reservations.data.remote.request.UpdateReservationRequest
import com.example.markhetbuyerclient.core.data.networking.constructUrl
import com.example.markhetbuyerclient.core.data.networking.safeCall
import com.example.markhetbuyerclient.core.domain.util.NetworkError
import com.example.markhetbuyerclient.core.domain.util.Result
import com.example.markhetbuyerclient.reservations.data.remote.dto.TenderCoconutReservationListDto
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.request.patch
import io.ktor.client.request.post
import io.ktor.client.request.setBody

class BookingsDataSource(
	private val httpClient: HttpClient,
) {
	private val TAG = "Bookings Data Source"
	
	suspend fun createReservation(request: CreateReservationRequest): Result<UpsertReservationDto, NetworkError> {
		return safeCall<UpsertReservationDto> {
			httpClient.post(
				urlString = constructUrl("/reservations")
			){
				setBody(request)
			}
		}
	}
	
	suspend fun updateReservation(id: String, request: UpdateReservationRequest): Result<UpsertReservationDto, NetworkError> {
		return safeCall<UpsertReservationDto> {
			httpClient.patch(
				urlString = constructUrl("/reservations/${id}/status")
			){
				setBody(request)
			}
		}
	}
	
	suspend fun getTenderReservationById(id: String): Result<TenderCoconutReservationDto, NetworkError> {
		return safeCall<TenderCoconutReservationDto> {
			httpClient.patch(
				urlString = constructUrl("/reservations/${id}")
			)
		}
	}

	suspend fun getTenderReservationsReservations(): Result<TenderCoconutReservationListDto, NetworkError>{
		return safeCall<TenderCoconutReservationListDto> {
			httpClient.get(
				urlString = constructUrl("/reservations")
			)
		}
	}
}