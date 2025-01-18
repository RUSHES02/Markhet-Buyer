package enp.oneroot.marketplace.bookings.presentation.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import enp.oneroot.marketplace.bookings.domain.BookingsRepository
import enp.oneroot.marketplace.bookings.presentation.state.BookingState
import enp.oneroot.marketplace.core.domain.util.onError
import enp.oneroot.marketplace.core.domain.util.onSuccess
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class CreateBookingViewModel(
	private val bookingsRepository: BookingsRepository
): ViewModel() {
	
	private val TAG = "CreateReservationVM"
	
	private val _createReservationState = MutableStateFlow(BookingState())
	val createReservationState = _createReservationState.asStateFlow()
	fun createReservation(
		cropId: String,
		price: Double,
		reservationDate: String
	){
		viewModelScope.launch(Dispatchers.IO) {
			_createReservationState.update { it.copy(loading = true) }
			bookingsRepository
				.createBooking(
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
}