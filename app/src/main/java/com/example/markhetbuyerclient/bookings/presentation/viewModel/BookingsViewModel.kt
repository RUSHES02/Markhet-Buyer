package com.example.markhetbuyerclient.bookings.presentation.viewModel

import android.util.Log
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.markhetbuyerclient.bookings.domain.BookingsRepository
import com.example.markhetbuyerclient.bookings.presentation.state.BookingListState
import com.example.markhetbuyerclient.bookings.presentation.state.BookingState
import com.example.markhetbuyerclient.calls.domain.CallsRepository
import com.example.markhetbuyerclient.calls.presentation.state.CreateCallState
import com.example.markhetbuyerclient.calls.presentation.state.ServiceNumState
import com.example.markhetbuyerclient.core.data.local.CropTypeManager
import com.example.markhetbuyerclient.core.domain.modal.Buyer
import com.example.markhetbuyerclient.core.domain.util.onError
import com.example.markhetbuyerclient.core.domain.util.onSuccess
import com.example.markhetbuyerclient.profile.domain.ProfileRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class BookingsViewModel(
	private val bookingsRepository: BookingsRepository,
	private val profileRepository: ProfileRepository,
	cropTypeManager: CropTypeManager,
	private val callsRepository: CallsRepository,
): ViewModel() {
	
	private val TAG = "BookingsViewModel"
	val cropType = cropTypeManager.getCropType()
	
	private val _buyerFlow = MutableStateFlow(Buyer())
	val buyerFlow = _buyerFlow
		.onStart {
			getBuyerDetails()
		}
		.stateIn(
			scope = viewModelScope,
			started = SharingStarted.WhileSubscribed(5000L),
			initialValue = Buyer()
		)
	
	fun getBuyerDetails() {
		viewModelScope.launch(Dispatchers.IO) {
			try {
				val buyer = profileRepository.getBuyerDetails()
				Log.d(TAG, "Buyer ${buyer}")
				_buyerFlow.update { buyer }
			} catch (e: Exception) {
				Log.e(TAG, "Error fetching buyer details", e)
			}
		}
	}
	
	private val _bookingsListState = MutableStateFlow(BookingListState())
	val bookingsListState = _bookingsListState
		.onStart {
			getReservations()
		}
		.stateIn(
			scope = viewModelScope,
			started = SharingStarted.WhileSubscribed(5000L),
			initialValue = BookingListState()
		)
	
	fun getReservations(){
		viewModelScope.launch(Dispatchers.IO){
			_bookingsListState.update { it.copy(loading = true) }
			bookingsRepository
				.getBookingList()
				.onSuccess { bookingList ->
					_bookingsListState.update {
						it.copy(
							loading = false,
							success = true,
							data = bookingList
						)
					}
					Log.d(TAG, "getReservations: ${bookingList}")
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
	
	private val _getReservationByIdState = MutableStateFlow(BookingState())
	val getReservationByIdState = _getReservationByIdState.asStateFlow()
	fun getReservationById(
		reservationId: String,
	){
		viewModelScope.launch(Dispatchers.IO) {
			_getReservationByIdState.update { it.copy(loading = true) }
			val selectedBooking = _bookingsListState.value.data.find { it.reservationId == reservationId }
			Log.d(TAG, "getReservationById: ${reservationId}")
			Log.d(TAG, "getReservationById: ${selectedBooking}")
			_getReservationByIdState.update {
				it.copy(
					data = selectedBooking,
					loading = false,
					success = true
				)
			}
		}
	}
	
	private val _updateReservationState = MutableStateFlow(BookingState())
	val updateReservationState = _updateReservationState.asStateFlow()
	fun cancelReservation(reservationId: String){
		viewModelScope.launch(Dispatchers.IO){
			_updateReservationState.update { it.copy(loading = true) }
			bookingsRepository
				.updateBooking(reservationId)
				.onSuccess { booking ->
					_updateReservationState.update {
						it.copy(
							loading = false,
							success = true,
							data = booking
						)
					}
					Log.d(TAG, "cancelReservation: ${booking}")
				}
				.onError {
					_updateReservationState.update {
						it.copy(
							loading = false,
							success = false
						)
					}
				}
		}
	}
	
	private val _callState = MutableStateFlow(CreateCallState())
	fun createCall(
		toId: String,
		cropId: String
	) {
		viewModelScope.launch(Dispatchers.IO) {
			_callState.update { it.copy(loading = true) }
			_serviceCallState.update { it.copy(loading = true) }
			callsRepository
				.createCall(
					fromId = buyerFlow.value!!.id!!,
					toId = toId,
					cropType = cropType,
					cropId = cropId
				)
				.onSuccess {call ->
					_callState.update {
						it.copy(
							loading = false,
							success = true,
							data = call
						)
					}
					Log.d(TAG, "createCall: $call")
					getServiceNum()
				}
				.onError {
					_callState.update {
						it.copy(
							loading = false,
							success = false
						)
					}
					_serviceCallState.update {
						it.copy(
							loading = false,
							success = false
						)
					}
				}
		}
	}
	
	private val _serviceCallState = MutableStateFlow(ServiceNumState())
	val serviceCallState = _serviceCallState.asStateFlow()
	private fun getServiceNum(){
		viewModelScope.launch(Dispatchers.IO) {
			callsRepository
				.getServiceNumber()
				.onSuccess { number ->
					_serviceCallState.update {
						it.copy(
							loading = false,
							success = true,
							data = number
						)
					}
					Log.d(TAG, "getServiceNum: $number")
				}
				.onError {
					_serviceCallState.update {
						it.copy(
							loading = false,
							success = false
						)
					}
				}
		}
	}
	
	fun clearServiceState(){
		_serviceCallState.update {
			it.copy(
				loading = false,
				success = false,
				data = ""
			)
		}
	}
}