package com.example.markhetbuyerclient.bookings.presentation.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.markhetbuyerclient.core.domain.util.onError
import com.example.markhetbuyerclient.core.domain.util.onSuccess
import com.example.markhetbuyerclient.bookings.domain.BookingsRepository
import com.example.markhetbuyerclient.bookings.presentation.state.BookingListState
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class BookingsViewModel(
	private val bookingsRepository: BookingsRepository
): ViewModel() {
	
	private val TAG = "BookingsViewModel"
	
	private val _bookingsListState = MutableStateFlow(BookingListState())
	val bookingsListState = _bookingsListState.asStateFlow()
	fun getReservations(){
		viewModelScope.launch(Dispatchers.IO){
			_bookingsListState.update { it.copy(loading = false) }
			bookingsRepository
				.getBookingList()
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