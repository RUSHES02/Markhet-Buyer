package com.example.markhetbuyerclient.home.presentation.viewModel

import android.util.Log
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.filter
import androidx.paging.map
import com.example.markhetbuyerclient.core.data.local.CropTypeManager
import com.example.markhetbuyerclient.core.data.local.LastSessionManager
import com.example.markhetbuyerclient.core.data.local.mapper.getCropName
import com.example.markhetbuyerclient.core.domain.CropTypes
import com.example.markhetbuyerclient.core.domain.modal.Buyer
import com.example.markhetbuyerclient.core.domain.util.ErrorEvent
import com.example.markhetbuyerclient.core.domain.util.onError
import com.example.markhetbuyerclient.core.domain.util.onSuccess
import com.example.markhetbuyerclient.home.data.repository.GetCropsPaginator
import com.example.markhetbuyerclient.home.domain.HomeRepository
import com.example.markhetbuyerclient.home.domain.modal.Crop
import com.example.markhetbuyerclient.home.presentation.modals.FilterTagUi
import com.example.markhetbuyerclient.home.presentation.state.FiltersState
import com.example.markhetbuyerclient.home.presentation.state.GetCropsState
import com.example.markhetbuyerclient.priceControl.domain.PriceRepository
import com.example.markhetbuyerclient.profile.presentation.state.UpdateDetailState
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class HomeViewModel (
	private val homeRepository: HomeRepository,
	private val cropTypeManager: CropTypeManager,
	private val lastSessionManager: LastSessionManager,
	private val priceRepository: PriceRepository
): ViewModel() {
	
	private val TAG = "HOME VIEW MODEL"
	private val _events = Channel<ErrorEvent>()
	val events = _events.receiveAsFlow()
	
	val cropType = cropTypeManager.getCropType()
	var buyerFlow = mutableStateOf<Buyer?>(null)
		private set
	
	init {
		getBuyerDetails()
//		getCrops()
	}
	
	fun getBuyerDetails(){
		viewModelScope.launch {
			homeRepository.getBuyerDetails().collect { buyer ->
				buyerFlow.value = buyer
			}
			Log.d(TAG, "getBuyerDetails: ${buyerFlow.value}")
		}
	}
	
	private val _isFirstSession = MutableStateFlow(false)
	val isFirstSession: StateFlow<Boolean> = _isFirstSession
	fun isFirstSession(){
		viewModelScope.launch(Dispatchers.IO) {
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
	
	private val _updatePrice = MutableStateFlow(UpdateDetailState())
	val updatePrice = _updatePrice.asStateFlow()
	fun updatePrice(price: Double, variety: String){
		viewModelScope.launch(Dispatchers.IO)  {
			val storedPrice = priceRepository.getPriceByVariety(variety)
			if (storedPrice == null){
				priceRepository
					.createDailyPrice(getCropName(cropType), variety, price)
					.onSuccess {
						_updatePrice.update {
							it.copy(
								success = true,
								loading = false
							)
						}
					}
					.onError {
						_updatePrice.update {
							it.copy(
								loading = false,
								success = false
							)
						}
						_events.send(ErrorEvent.Error(it))
						Log.d(TAG, "SendOtp: Error")
					}
			} else {
				priceRepository
					.updatePrice(storedPrice.id, price)
					.onSuccess {
						_updatePrice.update {
							it.copy(
								success = true,
								loading = false
							)
						}
					}
					.onError {
						_updatePrice.update {
							it.copy(
								loading = false,
								success = false
							)
						}
						_events.send(ErrorEvent.Error(it))
						Log.d(TAG, "SendOtp: Error")
					}
			}
		}
	}

	private val _filtersState = MutableStateFlow(FiltersState())
	val filtersState = _filtersState.asStateFlow()

	private val _cropsState = MutableStateFlow(GetCropsState<Crop>())
	val cropState = _cropsState.asStateFlow()
	private val _filterCrops = MutableStateFlow(GetCropsState<Crop>())
	val filterCrops: StateFlow<GetCropsState<Crop>> = _filterCrops
	
	private val paginator: GetCropsPaginator<Int, Crop> = GetCropsPaginator(
		initialKey = _cropsState.value.page,
		onLoadUpdated = { loading ->
			_cropsState.update { it.copy(isLoading = loading)}
		},
		onRequest = { nextPage ->
			homeRepository.getTenderCoconuts(nextPage, 10)
		},
		getNextKey = {
			_cropsState.value.page + 1
		},
		onResult = { result ->
			result
				.onSuccess { items ->
					_cropsState.update {
						it.copy(
							crops = (_cropsState.value.crops + items).distinctBy { it.cropId },
							page = _cropsState.value.page + 1,
							endReached = items.isEmpty(),
							isLoading = false,
							success = true
						)
					}
					_filterCrops.update {
						it.copy(
							crops = _cropsState.value.crops + items,
							page = _cropsState.value.page + 1,
							endReached = items.isEmpty(),
							isLoading = false,
							success = true
						)
					}
				}
				.onError { error ->
					_cropsState.update {
						it.copy(
							error = error.message,
							isLoading = false,
							success = false
						)
					}
					_events.send(ErrorEvent.Error(error))
				}
		}
	)
	
	fun getCrops(){
		viewModelScope.launch{
			paginator.loadNextItems()
		}
	}
	
	fun applyFilters() {
		viewModelScope.launch {
			val selectedDistricts = _filtersState.value.districts.filter { it.isSelected }.map { it.name }
			val selectedTaluks = _filtersState.value.taluks.filter { it.isSelected }.map { it.name }
			val selectedVarieties = _filtersState.value.varieties.filter { it.isSelected }.map { it.name }
			val filters = _filtersState.value
			Log.d(TAG, "beforeFilters: ${_cropsState.value.crops}")
			val filteredCrops = _cropsState.value.crops.filter { crop ->
				val locationFilter = (selectedDistricts.isEmpty() || selectedDistricts.contains(crop.farmer.district)) &&
					(selectedTaluks.isEmpty() || selectedTaluks.contains(crop.farmer.taluk))
				val verifiedFilter = !filters.verified.isSelected || crop.farmer.isFarmVerified
				val harvestedFilter = !filters.harvested.isSelected || crop.isReadyToHarvest
				val varietyFilter = (selectedVarieties.isEmpty() || selectedVarieties.contains(crop.variety))
				
				locationFilter && verifiedFilter && harvestedFilter && varietyFilter
			}
			Log.d(TAG, "applyFilters: ${_cropsState.value.crops} || $filteredCrops")
			_filterCrops.update { it.copy(
				crops = filteredCrops.distinctBy { it.cropId },
			) }
		}
	}
	fun setHarvestedFilter(isSelected: Boolean){
		_filtersState.update {
			it.copy(
				harvested = it.harvested.copy(isSelected = isSelected)
			)
		}
	}
	
	fun setVerifiedFarmFilter(isSelected: Boolean){
		_filtersState.update {
			it.copy(
				verified = it.verified.copy(isSelected = isSelected)
			)
		}
	}
	
	fun setLocationsFilter(districts: List<FilterTagUi>, taluks: List<FilterTagUi>){
		_filtersState.update {
			it.copy(
				districts = districts,
				taluks = taluks
			)
		}
	}
	
	fun setVarietyFilter(varieties: List<FilterTagUi>){
		_filtersState.update {
			it.copy(
				varieties = varieties
			)
		}
	}
}

//	private val _filteredCrops = MutableStateFlow<Flow<PagingData<Crop>>?>(null)
//	private val _crops = MutableStateFlow<Flow<PagingData<Crop>>?>(null)
//	val crops: StateFlow<Flow<PagingData<Crop>>?> = _crops
//	fun getCrops(){
//		viewModelScope.launch(Dispatchers.IO) {
//			_filteredCrops.value = homeRepository.getTenderCoconuts()
////				.collect{ pagingData ->
////					pagingData.map {  cropList ->
////						cropList
////					}.
////				}
//			Log.d(TAG, "getCrops: ${_crops.value}")
//		}
//	}
//	val filteredCrops: StateFlow<Flow<PagingData<Crop>>?> = _filteredCrops
//	fun applyFilters() {
//		homeRepository.setFilterState(_filtersState)
//	}

//	fun applyFilters() {
//		val districts = _filtersState.value.districts.filter { it.isSelected }.map { it.name }
//		val taluks = _filtersState.value.taluks.filter { it.isSelected }.map { it.name }
//		val varieties = _filtersState.value.varieties.filter { it.isSelected }.map { it.name }
//		viewModelScope.launch {
//			_crops.value?.let { pagingFlow ->
//				_filteredCrops.value = pagingFlow.map { pagingData ->
//					pagingData.filter { crop ->
//						_filtersState.value.let {filters ->
//							val locationFilter = (districts.isEmpty() || districts.contains(crop.farmer.district))
//								|| (taluks.isEmpty() || taluks.contains(crop.farmer.taluk))
//							val verifiedFilter = (filters.verified.isSelected || crop.farmer.isFarmVerified)
//							val harvestedFilter = (filters.harvested.isSelected || crop.isReadyToHarvest)
//							val varietyFilter = (varieties.isEmpty() || varieties.contains(crop.variety))
//
//							locationFilter && verifiedFilter && harvestedFilter && varietyFilter
//						}
//					}
//				}
//			}
//		}
//	}