package enp.oneroot.marketplace.bookings.presentation.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import enp.oneroot.marketplace.bookings.domain.BookingsRepository
import enp.oneroot.marketplace.bookings.presentation.state.BookingListState
import enp.oneroot.marketplace.bookings.presentation.state.BookingState
import enp.oneroot.marketplace.calls.domain.CallsRepository
import enp.oneroot.marketplace.calls.presentation.state.CreateCallState
import enp.oneroot.marketplace.calls.presentation.state.ServiceNumState
import enp.oneroot.marketplace.core.data.local.CropTypeManager
import enp.oneroot.marketplace.core.domain.CropTypes
import enp.oneroot.marketplace.core.domain.modal.Buyer
import enp.oneroot.marketplace.core.domain.util.onError
import enp.oneroot.marketplace.core.domain.util.onSuccess
import enp.oneroot.marketplace.profile.domain.ProfileRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.onSuccess

class BookingsViewModel(
	private val bookingsRepository: BookingsRepository,
	private val profileRepository: ProfileRepository,
	cropTypeManager: CropTypeManager,
	private val callsRepository: CallsRepository,
): ViewModel() {
	
	val cropType = cropTypeManager.getCropType()
	
	private val _buyerFlow = MutableStateFlow(Buyer())
	val buyerFlow = _buyerFlow.asStateFlow()
	fun getBuyerDetails() {
		viewModelScope.launch(Dispatchers.IO) {
			try {
				val buyer = profileRepository.getBuyerDetails()
				_buyerFlow.update { buyer }
			} catch (e: Exception) {
			}
		}
	}
	
	private val _bookingsListState = MutableStateFlow(BookingListState())
	val bookingsListState = _bookingsListState
		.onStart {
			getReservations()
			getBuyerDetails()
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
					getReservations()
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
	val callState = _callState.asStateFlow()
	fun initiateCall(
		toId: String,
		cropId: String
	){
		viewModelScope.launch(Dispatchers.IO) {
			_callState.update { it.copy(loading = true) }
			getServiceNum(
				toId = toId,
				cropType = cropType,
				cropId = cropId,
			)
		}
	}

	private val _serviceCallState = MutableStateFlow(ServiceNumState())
	private fun getServiceNum(
		cropType: CropTypes,
		toId: String,
		cropId: String
	){
		viewModelScope.launch(Dispatchers.IO) {
			_serviceCallState.update { it.copy(loading = true) }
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
					createCall(
						toId = toId,
						cropType = cropType,
						cropId = cropId,
						serviceNumState = number
					)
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

	fun clearCallState(){
		_serviceCallState.update {
			it.copy(
				loading = false,
				success = false,
				data = ""
			)
		}
		_callState.update {
			it.copy(
				loading = false,
				success = false,
				phoneNumber = ""
			)
		}
	}

	private fun createCall(
		toId: String,
		cropType: CropTypes,
		cropId: String,
		serviceNumState: String
	) {
		viewModelScope.launch(Dispatchers.IO) {
			callsRepository
				.createCall(
					fromId = _buyerFlow.value.id!!,
					toId = toId,
					cropType = cropType,
					cropId = cropId,
					serviceNumber = serviceNumState
				)
				.onSuccess {call ->
					_callState.update {
						it.copy(
							loading = false,
							success = true,
							phoneNumber = serviceNumState
						)
					}
				}
				.onError {
					_callState.update {
						it.copy(
							loading = false,
							success = false
						)
					}
				}
		}
	}
}