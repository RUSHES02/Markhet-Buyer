package com.example.markhetbuyerclient.reservations.presentation.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.markhetbuyerclient.reservations.domain.BookingsRepository
import com.example.markhetbuyerclient.reservations.presentation.state.ReservationState
import com.example.markhetbuyerclient.core.domain.util.onError
import com.example.markhetbuyerclient.core.domain.util.onSuccess
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class CreateReservationViewModel(
	private val bookingsRepository: BookingsRepository
): ViewModel() {
	
	private val TAG = "CreateReservationVM"
	
	private val _createReservationState = MutableStateFlow(ReservationState())
	val createReservationState = _createReservationState.asStateFlow()
	fun createReservation(
		cropId: String,
		price: Double,
		reservationDate: String
	){
		viewModelScope.launch(Dispatchers.IO) {
			_createReservationState.update { it.copy(loading = true) }
			bookingsRepository
				.createReservation(
					cropId = cropId,
					price = price,
					reservationDate = reservationDate
				)
				.onSuccess {
					_createReservationState.update {
						it.copy(
							loading = false,
							success = true,
							data = it.data
						)
					}
				}
				.onError {
					_createReservationState.update {
						it.copy(
							loading = false,
							success = false
						)
					}
				}
		}
	}
	
	private val _getReservationByIdState = MutableStateFlow(ReservationState())
	val getReservationByIdState = _getReservationByIdState.asStateFlow()
	fun _getReservationById(
		cropId: String,
		price: Double,
		reservationDate: String
	){
		viewModelScope.launch(Dispatchers.IO) {
			_getReservationByIdState.update { it.copy(loading = true) }
			bookingsRepository
				.getReservationById(
					cropId = cropId,
				)
				.onSuccess {
					_getReservationByIdState.update {
						it.copy(
							loading = false,
							success = true,
							data = it.data
						)
					}
				}
				.onError {
					_getReservationByIdState.update {
						it.copy(
							loading = false,
							success = false
						)
					}
				}
		}
	}
}