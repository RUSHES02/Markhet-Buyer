package enp.oneroot.marketplace.calls.presentation.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import enp.oneroot.marketplace.calls.data.repository.GetCallPaginator
import enp.oneroot.marketplace.calls.domain.CallsRepository
import enp.oneroot.marketplace.calls.domain.modal.Call
import enp.oneroot.marketplace.calls.presentation.state.CallRecordState
import enp.oneroot.marketplace.calls.presentation.state.CreateCallState
import enp.oneroot.marketplace.calls.presentation.state.ServiceNumState
import enp.oneroot.marketplace.core.data.local.BuyerCoordinateManager
import enp.oneroot.marketplace.core.domain.CropTypes
import enp.oneroot.marketplace.core.domain.modal.Buyer
import enp.oneroot.marketplace.core.domain.util.NetworkError
import enp.oneroot.marketplace.core.domain.util.Result
import enp.oneroot.marketplace.core.domain.util.onError
import enp.oneroot.marketplace.core.domain.util.onSuccess
import enp.oneroot.marketplace.core.presentation.utils.DistanceCalculator
import enp.oneroot.marketplace.core.presentation.utils.DistanceCalculator.roundToTwoDecimalPlaces
import enp.oneroot.marketplace.home.domain.modal.Crop
import enp.oneroot.marketplace.profile.domain.ProfileRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.collections.plus

class CallsViewModel(
	private val callsRepository: CallsRepository,
	private val coordinateManager: BuyerCoordinateManager,
	private val profileRepository: ProfileRepository
): ViewModel() {
	var initialize = MutableStateFlow(true)

	private val _buyerFlow = MutableStateFlow(Buyer())
	fun getBuyerDetails(){
		viewModelScope.launch(Dispatchers.IO) {
			_buyerFlow.value = profileRepository.getBuyerDetails()
		}
	}
	
	private val _callRecordState = MutableStateFlow(CallRecordState())
	val callRecordState = _callRecordState
		.onStart {
			getCallRecords()
			getBuyerDetails()
		}
		.stateIn(
			scope = viewModelScope,
			started = SharingStarted.WhileSubscribed(5000L),
			initialValue = CallRecordState()
		)
	
	
	private val paginator: GetCallPaginator<Int, Call<Crop>> = GetCallPaginator(
		initialKey = _callRecordState.value.page,
		onLoadUpdated = { loading ->
			_callRecordState.update { it.copy(isLoading = loading)}
		},
		onRequest = { nextPage ->
			callsRepository.getCallRecords(nextPage, 10) as Result<List<Call<Crop>>, NetworkError>
		},
		getNextKey = {
			_callRecordState.value.page + 1
		},
		onResult = { result ->
			result
				.onSuccess { items ->
					_callRecordState.update {
						val buyerCoordinates = coordinateManager.getCoordinates()
						val updatedItems = items.map { item ->
							item.copy(distance =DistanceCalculator.haversine(
								buyerCoordinates,
								item.farmCoords
							).roundToTwoDecimalPlaces())
						}
						it.copy(
							calls = (_callRecordState.value.calls + updatedItems),
							page = _callRecordState.value.page + 1,
							endReached = items.isEmpty(),
							isLoading = false,
							success = true
						)
					}
				}
				.onError { error ->
					_callRecordState.update {
						it.copy(
							error = error.message,
							isLoading = false,
							success = false
						)
					}
				}
		}
	)
	
	fun getCallRecords(){
		viewModelScope.launch(Dispatchers.IO){
			paginator.loadNextItems()
		}
	}
	
	fun refreshCallRecords() {
		viewModelScope.launch(Dispatchers.IO) {
			_callRecordState.update { it.copy(calls = emptyList()) }
			paginator.reset()
			paginator.loadNextItems()
		}
	}
	
	private val _callState = MutableStateFlow(CreateCallState())
	val callState = _callState.asStateFlow()
	fun initiateCall(
		toId: String,
		cropType: CropTypes,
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
		toId: String,
		cropType: CropTypes,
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
						serviceNumState = _serviceCallState.value.data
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