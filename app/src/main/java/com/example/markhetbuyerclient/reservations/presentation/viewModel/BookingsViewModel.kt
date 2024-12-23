package com.example.markhetbuyerclient.reservations.presentation.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.markhetbuyerclient.core.domain.util.onError
import com.example.markhetbuyerclient.core.domain.util.onSuccess
import com.example.markhetbuyerclient.reservations.domain.BookingsRepository
import com.example.markhetbuyerclient.reservations.presentation.state.ReservationListState
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class BookingsViewModel(
	private val bookingsRepository: BookingsRepository
): ViewModel() {
	
	private val TAG = "BookingsViewModel"
	
	private val _bookingsListState = MutableStateFlow(ReservationListState())
	val bookingsListState = _bookingsListState.asStateFlow()
	fun getReservations(){
		viewModelScope.launch(Dispatchers.IO){
			_bookingsListState.update { it.copy(loading = false) }
			bookingsRepository
				.getReservations()
				.onSuccess {
					_bookingsListState.update {
						it.copy(
							loading = false,
							success = true,
							data = it.data
						)
					}
				}
				.onError {
					_bookingsListState.update {
						it.copy(
							loading = false,
							success = false
						)
					}
				}
		}
	}
}