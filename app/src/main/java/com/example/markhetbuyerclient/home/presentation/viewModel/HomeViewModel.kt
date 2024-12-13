package com.example.markhetbuyerclient.home.presentation.viewModel

import android.util.Log
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import com.example.markhetbuyerclient.core.data.local.CropTypeManager
import com.example.markhetbuyerclient.core.data.local.LastSessionManager
import com.example.markhetbuyerclient.core.domain.modal.Buyer
import com.example.markhetbuyerclient.core.domain.util.ErrorEvent
import com.example.markhetbuyerclient.home.domain.HomeRepository
import com.example.markhetbuyerclient.home.domain.modal.Crop
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class HomeViewModel (
	private val homeRepository: HomeRepository,
	private val cropTypeManager: CropTypeManager,
	private val lastSessionManager: LastSessionManager
): ViewModel() {
	
	private val TAG = "HOME VIEW MODEL"
	private val _events = Channel<ErrorEvent>()
	val events = _events.receiveAsFlow()
	
	val cropType = cropTypeManager.getCropType()
	var buyerFlow = mutableStateOf<Buyer?>(null)
		private set
	
	init {
		getBuyerDetails()
	}
	
	fun getBuyerDetails(){
		viewModelScope.launch {
			homeRepository.getBuyerDetails().collect { buyer ->
				buyerFlow.value = buyer
			}
		}
	}
	
	private val _isFirstSession = MutableStateFlow(false)
	val isFirstSession: StateFlow<Boolean> = _isFirstSession
	fun isFirstSession(){
		viewModelScope.launch {
			val lastDate = lastSessionManager.getLastSession()
			val formatedDate = SimpleDateFormat("dd-MM-yyyy", Locale.getDefault()).format(Date())
			
			if (lastDate != formatedDate) {
				Log.d(TAG, "isFirstSessionIf: $lastDate || $formatedDate")
				lastSessionManager.saveLastSession(formatedDate)
				_isFirstSession.update { true }
			} else {
				Log.d(TAG, "isFirstSessionElse: $lastDate || $formatedDate")
				_isFirstSession.update { false }
			}
		}
	}
	
	private val _crops = MutableStateFlow<Flow<PagingData<Crop>>?>(null)
	val crops: StateFlow<Flow<PagingData<Crop>>?> = _crops
	fun getCrops(){
		viewModelScope.launch{
			_crops.value = homeRepository.getTenderCoconuts()
			Log.d(TAG, "getCrops: ${crops.toString()}")
		}
	}
}


//	private val paginator: GetCropsPaginator<Int, Crop> = GetCropsPaginator(
//		initialKey = _cropsState.value.page,
//		onLoadUpdated = { loading ->
//			_cropsState.update { it.copy(isLoading = loading)}
//		},
//		onRequest = { nextPage ->
//			when(buyerFlow.value?.crops){
//				CropTypes.TENDER_COCONUT -> {
//					homeRepository.getTenderCoconuts(nextPage, 10)
//				}
//				CropTypes.DRY_COCONUT -> {
//					homeRepository.getDryCoconuts(nextPage, 10)
//				}
//				CropTypes.TURMERIC -> {
//					homeRepository.getTurmeric(nextPage, 10)
//				}
//				CropTypes.BANANA -> {
//					homeRepository.getBanana(nextPage, 10)
//				}
//				null -> {}
//			}
//			homeRepository.getTenderCoconuts(nextPage, 10)
//		},
//		getNextKey = {
//			_cropsState.value.page + 1
//		},
//		onResult = { result ->
//			result
//				.onSuccess { items ->
//					_cropsState.update {
//						it.copy(
//							crops = _cropsState.value.crops + items,
//							page = _cropsState.value.page + 1,
//							endReached = items.isEmpty(),
//							isLoading = false,
//							success = true
//						)
//					}
//				}
//				.onError { error ->
//					_cropsState.update {
//						it.copy(
//							error = error.message,
//							isLoading = false,
//							success = false
//						)
//					}
//					_events.send(ErrorEvent.Error(error))
//				}
//		}
//	)
