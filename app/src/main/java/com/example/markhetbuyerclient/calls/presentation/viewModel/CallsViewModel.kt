package com.example.markhetbuyerclient.calls.presentation.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.markhetbuyerclient.calls.data.repository.GetCallPaginator
import com.example.markhetbuyerclient.calls.domain.CallsRepository
import com.example.markhetbuyerclient.calls.domain.modal.Call
import com.example.markhetbuyerclient.calls.presentation.state.CallRecordState
import com.example.markhetbuyerclient.calls.presentation.state.CreateCallState
import com.example.markhetbuyerclient.calls.presentation.state.ServiceNumState
import com.example.markhetbuyerclient.core.data.local.BuyerCoordinateManager
import com.example.markhetbuyerclient.core.domain.CropTypes
import com.example.markhetbuyerclient.core.domain.modal.Buyer
import com.example.markhetbuyerclient.core.domain.util.NetworkError
import com.example.markhetbuyerclient.core.domain.util.Result
import com.example.markhetbuyerclient.core.domain.util.onError
import com.example.markhetbuyerclient.core.domain.util.onSuccess
import com.example.markhetbuyerclient.core.presentation.utils.DistanceCalculator
import com.example.markhetbuyerclient.core.presentation.utils.DistanceCalculator.roundToTwoDecimalPlaces
import com.example.markhetbuyerclient.home.domain.modal.Crop
import com.example.markhetbuyerclient.profile.domain.ProfileRepository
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
	
	private val TAG = "CallsVM"
	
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
	
	private val _callState = MutableStateFlow(CreateCallState())
	fun createCall(
		toId: String,
		cropType: CropTypes,
		cropId: String
	) {
		viewModelScope.launch(Dispatchers.IO) {
			_callState.update { it.copy(loading = true) }
			callsRepository
				.createCall(
					fromId = _buyerFlow.value.id!!,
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
					getServiceNum()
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
	
	private val _serviceCallState = MutableStateFlow(ServiceNumState())
	val serviceCallState = _serviceCallState.asStateFlow()
	private fun getServiceNum(){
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