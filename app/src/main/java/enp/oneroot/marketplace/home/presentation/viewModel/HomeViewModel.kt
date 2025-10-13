package enp.oneroot.marketplace.home.presentation.viewModel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import enp.oneroot.marketplace.calls.domain.CallsRepository
import enp.oneroot.marketplace.calls.presentation.state.CreateCallState
import enp.oneroot.marketplace.calls.presentation.state.ServiceNumState
import enp.oneroot.marketplace.core.data.local.BuyerCoordinateManager
import enp.oneroot.marketplace.core.data.local.CropTypeManager
import enp.oneroot.marketplace.core.data.local.LastSessionManager
import enp.oneroot.marketplace.core.domain.CropTypes
import enp.oneroot.marketplace.core.domain.modal.Buyer
import enp.oneroot.marketplace.core.domain.util.ErrorEvent
import enp.oneroot.marketplace.core.domain.util.onError
import enp.oneroot.marketplace.core.domain.util.onSuccess
import enp.oneroot.marketplace.core.presentation.utils.DistanceCalculator
import enp.oneroot.marketplace.core.presentation.utils.DistanceCalculator.roundToTwoDecimalPlaces
import enp.oneroot.marketplace.core.presentation.utils.NetworkMonitor
import enp.oneroot.marketplace.core.presentation.utils.getCropName
import enp.oneroot.marketplace.home.data.repository.GetCropsPaginator
import enp.oneroot.marketplace.home.domain.HomeRepository
import enp.oneroot.marketplace.home.domain.modal.Coordinates
import enp.oneroot.marketplace.home.domain.modal.Crop
import enp.oneroot.marketplace.home.domain.modal.CropReportedType
import enp.oneroot.marketplace.home.domain.modal.Turmeric
import enp.oneroot.marketplace.home.presentation.modals.FilterTagUi
import enp.oneroot.marketplace.home.presentation.state.BananaFilterState
import enp.oneroot.marketplace.home.presentation.state.CropState
import enp.oneroot.marketplace.home.presentation.state.DryCoconutFilterState
import enp.oneroot.marketplace.home.presentation.state.FiltersState
import enp.oneroot.marketplace.home.presentation.state.GetCropListState
import enp.oneroot.marketplace.home.presentation.state.GetCropState
import enp.oneroot.marketplace.home.presentation.state.OthersFilterState
import enp.oneroot.marketplace.home.presentation.state.TenderCoconutFilterState
import enp.oneroot.marketplace.home.presentation.state.TurmericFilterState
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * View model for home module screens.
 * It handles functionalities related to home module related functionalities like,
 * fetch crops, filter crops,, fetch daily prices, update daily prices etc.
 *
 * @param homeRepository repository for home module
 * @param cropTypeManager manager for crop type
 */
class HomeViewModel (
	private val homeRepository: HomeRepository,
	val cropTypeManager: CropTypeManager,
	private val lastSessionManager: LastSessionManager,
	private val coordinateManager: BuyerCoordinateManager,
	private val callsRepository: CallsRepository,
	private val networkMonitor: NetworkMonitor
): ViewModel() {
	
	private val _events = Channel<ErrorEvent>()
	val events = _events.receiveAsFlow()
	var coordinates = MutableStateFlow(Coordinates())
	var cropType = MutableStateFlow(cropTypeManager.getCropType())
//	var cropType = cropTypeManager.getCropType()
	private val _buyerFlow = MutableStateFlow(Buyer())
	val buyerFlow = _buyerFlow.asStateFlow()
	var initialize = MutableStateFlow(true)
	fun getBuyerDetails(){
		viewModelScope.launch(Dispatchers.IO) {
            _buyerFlow.update { it.copy(loading = true) }
			homeRepository
                .getBuyerDetails()
                .onSuccess { buyer ->
                    _buyerFlow.update {
                        it.copy(
                            loading = false,
                            success = true,
                            crops = buyer.crops,
                            id = buyer.id,
                            isVerified = buyer.isVerified,
                            identity = buyer.identity,
                            language = buyer.language,
                            mobileNumber = buyer.mobileNumber,
                            name = buyer.name,
                            pincode = buyer.pincode,
                            taluk = buyer.pincode,
                            village = buyer.village,
                            district = buyer.district,
                            state = buyer.state,
                            profileImage = buyer.profileImage,
                            score = buyer.score,
                            userPlan = buyer.userPlan,
                        )
                    }
                }
                .onError {
                    _buyerFlow.update {
                        it.copy(
                            loading = false,
                            success = false
                        )
                    }
                }
//			Log.d("homeViewModel", "UpdateBuyer: 3")
//			homeRepository.updateBuyer(buyerFlow.value.id)
//			homeRepository.getBuyerDetails().collect { buyer ->
//				_buyerFlow.value = buyer
//			}
		}
	}

    fun updateBuyer(){
        viewModelScope.launch(Dispatchers.IO) {
            homeRepository.updateBuyer(buyerFlow.value.id)
        }
    }
	
	private val _isFirstSession = MutableStateFlow(false)
	val isFirstSession: StateFlow<Boolean> = _isFirstSession
	fun isFirstSession(){
		viewModelScope.launch(Dispatchers.IO) {
			coordinates.update { coordinateManager.getCoordinates()}
			val lastDate = lastSessionManager.getLastSession()
			val formatedDate = SimpleDateFormat("dd-MM-yyyy", Locale.getDefault()).format(Date())
			
			if (lastDate != formatedDate) {
				lastSessionManager.saveLastSession(formatedDate)
				_isFirstSession.update { true }
			} else {
				_isFirstSession.update { false }
			}
		}
	}

	private val _filtersState = MutableStateFlow<FiltersState>(TenderCoconutFilterState())
	val filtersState = _filtersState.asStateFlow()
	
	private fun setFilterCropType(){
		when (cropType.value){
			CropTypes.TENDER_COCONUT -> {
				_filtersState.value = TenderCoconutFilterState()
			}
			CropTypes.DRY_COCONUT -> {
				_filtersState.value = DryCoconutFilterState()
			}
			CropTypes.TURMERIC -> {
				_filtersState.value = TurmericFilterState()
			}
			CropTypes.BANANA -> {
				_filtersState.value = BananaFilterState()
			}
			else -> {
				_filtersState.value = OthersFilterState()
			}
		}
	}
	private val _cropsState = MutableStateFlow(GetCropListState<Crop>())
	val cropState = _cropsState
		.onStart {
			getBuyerDetails()
			getCrops()
			isFirstSession()
			setFilterCropType()
//            updateBuyer()
		}
		.stateIn(
			scope = viewModelScope,
			started = SharingStarted.WhileSubscribed(5000L),
			initialValue = GetCropListState()
		)
	
	private val _filterCrops = MutableStateFlow(GetCropListState<Crop>())
	val filterCrops: StateFlow<GetCropListState<Crop>> = _filterCrops
	
	private val paginator: GetCropsPaginator<Int, Crop> = GetCropsPaginator(
		initialKey = _cropsState.value.page,
		onLoadUpdated = { loading ->
			_cropsState.update { it.copy(isLoading = loading)}
			_filterCrops.update { it.copy(isLoading = loading)}
		},
		onRequest = { nextPage ->
			Log.d("homeViewModel", "FarmsCheck: OR $nextPage")
			Log.d("homeViewModel", "FarmsCheck: NP ${_cropsState.value.page}")
			homeRepository.getCropList(nextPage, 10)
		},
		getNextKey = {
			_cropsState.value.page
		},
		onResult = { result ->
			val buyerCoordinates = coordinateManager.getCoordinates()
			result
				.onSuccess { items ->
					val newList = items
						.map { crop ->
                            Log.d("CustomMarker", "CustomMarker: ${crop.farmer.actualCoordinates}, ${crop.farmer.coordinates}")

                            crop
								.setDistance(
									DistanceCalculator.haversine(
										buyerCoordinates = buyerCoordinates,
										farmerCoordinates = crop.farmer.actualCoordinates ?: crop.farmer.coordinates
									).roundToTwoDecimalPlaces()
								)
								.setScore()
						}
						.sortedByDescending { it.score }

					_cropsState.update {
						it.copy(
							crops = (_cropsState.value.crops + newList)
								.distinctBy { it.cropId },
							page = it.page + 1, // <--- IMPORTANT
							endReached = items.isEmpty(),
							isLoading = false,
							success = true
						)
					}

					_filterCrops.update {
						it.copy(
							crops = (_filterCrops.value.crops + newList)
								.distinctBy { it.cropId },
							page = it.page + 1, // <--- mirror the increment
							endReached = items.isEmpty(),
							isLoading = false,
							success = true
						)
					}
					applyFilters()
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
	
	private var _currentLocation = Coordinates()
	fun setCurrentLocation(coordinates: Coordinates){
		viewModelScope.launch(Dispatchers.IO) {
			_currentLocation = coordinates
			coordinateManager.saveCoordinates(
				latitude = coordinates.latitude,
				longitude = coordinates.longitude
			)
			_filterCrops.update {
				it.copy(
					crops = it.crops.map {crop ->
						crop.setDistance(
							DistanceCalculator.haversine(
								coordinates,
								crop.farmer.coordinates
							).roundToTwoDecimalPlaces()
						)
					}
				)
			}
		}
	}
	
	fun applyFilters() {
		viewModelScope.launch {
			Log.d("HomeViewModel", "Filters Before: ${_filtersState.value}")
			_filterCrops.update { it.copy(loading = true) }
			val selectedDistricts = _filtersState.value.districts.filter { it.isSelected }.map { it.name }
			val selectedTaluks = _filtersState.value.taluks.filter { it.isSelected }.map { it.name }
			val selectedVarieties = _filtersState.value.varieties.filter { it.isSelected }.map { it.name }
			val filters = _filtersState.value

			val selectedReportedTypes = buildList {
				if (filters.mayBeReady.isSelected) add(CropReportedType.MAYBE_READY)
				if (filters.cnfReady.isSelected) add(CropReportedType.PAKKA_READY)
				if (filters.farmerReported.isSelected) add(CropReportedType.FARMER_REPORTED)
			}

			val filteredCrops = _cropsState.value.crops.filter { crop ->
				val locationFilter = (selectedDistricts.isEmpty() || selectedDistricts.contains(crop.farmer.district)) &&
					(selectedTaluks.isEmpty() || selectedTaluks.contains(crop.farmer.taluk))

				val reportedTypeFilter = selectedReportedTypes.isEmpty() || selectedReportedTypes.contains(crop.cropReportedType)

				val varietyFilter = (selectedVarieties.isEmpty() || selectedVarieties.contains(crop.variety))

				when (filters){
					is TurmericFilterState -> {
						val selectedPolish = (_filtersState.value as TurmericFilterState).polished.filter { it.isSelected }.map { it.name }
						val selectedTurmericType = (_filtersState.value as TurmericFilterState).type.filter { it.isSelected }.map { it.name }

						val polishFilter = (selectedPolish.isEmpty() || selectedPolish.contains((crop as Turmeric).polishType))
						val turmericTypeFilter = (selectedTurmericType.isEmpty() || selectedTurmericType.contains((crop as Turmeric).turmericType))
						locationFilter && reportedTypeFilter && varietyFilter && polishFilter && turmericTypeFilter
					}
					else ->{
						locationFilter && reportedTypeFilter && varietyFilter
					}
				}
			}
			_filterCrops.update { it.copy(
				crops = filteredCrops
					.distinctBy { it.cropId },
				loading = false
			) }
			Log.d("HomeViewModel", "Filters After: ${_filtersState.value}")
		}
	}
	
	fun setFilters(
		cnfReady: Boolean? = null,
		mayBeReady: Boolean? = null,
		farmerReported: Boolean? = null,
		districts: List<FilterTagUi>? = null,
		taluks: List<FilterTagUi>? = null,
		varieties: List<FilterTagUi>? = null,
		polishType: List<FilterTagUi>? = null,
		turmericType: List<FilterTagUi>? = null,
	){
		_filtersState.update { currentFiltersState ->
			when (currentFiltersState) {
				is TenderCoconutFilterState -> currentFiltersState.copy(
					cnfReady = currentFiltersState.cnfReady.copy(isSelected = cnfReady ?: currentFiltersState.cnfReady.isSelected),
					mayBeReady = mayBeReady?.let { currentFiltersState.mayBeReady.copy(isSelected = it) } ?: currentFiltersState.mayBeReady,
					farmerReported = farmerReported?.let { currentFiltersState.farmerReported.copy(isSelected = it) } ?: currentFiltersState.farmerReported,
					districts = districts ?: currentFiltersState.districts,
					taluks = taluks ?: currentFiltersState.taluks,
					varieties = varieties ?: currentFiltersState.varieties,
				)
				
				is DryCoconutFilterState -> currentFiltersState.copy(
					cnfReady = currentFiltersState.cnfReady.copy(isSelected = cnfReady ?: currentFiltersState.cnfReady.isSelected),
					mayBeReady = mayBeReady?.let { currentFiltersState.mayBeReady.copy(isSelected = it) } ?: currentFiltersState.mayBeReady,
					farmerReported = farmerReported?.let { currentFiltersState.farmerReported.copy(isSelected = it) } ?: currentFiltersState.farmerReported,
					districts = districts ?: currentFiltersState.districts,
					taluks = taluks ?: currentFiltersState.taluks,
					varieties = varieties ?: currentFiltersState.varieties,
				)
				
				is TurmericFilterState -> currentFiltersState.copy(
					cnfReady = currentFiltersState.cnfReady.copy(isSelected = cnfReady ?: currentFiltersState.cnfReady.isSelected),
					mayBeReady = mayBeReady?.let { currentFiltersState.mayBeReady.copy(isSelected = it) } ?: currentFiltersState.mayBeReady,
					farmerReported = farmerReported?.let { currentFiltersState.farmerReported.copy(isSelected = it) } ?: currentFiltersState.farmerReported,
					districts = districts ?: currentFiltersState.districts,
					taluks = taluks ?: currentFiltersState.taluks,
					varieties = varieties ?: currentFiltersState.varieties,
					polished = polishType ?: currentFiltersState.polished,
					type = turmericType ?: currentFiltersState.type,
				)
				
				is BananaFilterState -> currentFiltersState.copy(
					cnfReady = currentFiltersState.cnfReady.copy(isSelected = cnfReady ?: currentFiltersState.cnfReady.isSelected),
					mayBeReady = mayBeReady?.let { currentFiltersState.mayBeReady.copy(isSelected = it) } ?: currentFiltersState.mayBeReady,
					farmerReported = farmerReported?.let { currentFiltersState.farmerReported.copy(isSelected = it) } ?: currentFiltersState.farmerReported,
					districts = districts ?: currentFiltersState.districts,
					taluks = taluks ?: currentFiltersState.taluks,
					varieties = varieties ?: currentFiltersState.varieties,
				)

				is OthersFilterState -> currentFiltersState.copy(
					cnfReady = currentFiltersState.cnfReady.copy(isSelected = cnfReady ?: currentFiltersState.cnfReady.isSelected),
					mayBeReady = mayBeReady?.let { currentFiltersState.mayBeReady.copy(isSelected = it) } ?: currentFiltersState.mayBeReady,
					farmerReported = farmerReported?.let { currentFiltersState.farmerReported.copy(isSelected = it) } ?: currentFiltersState.farmerReported,
					districts = districts ?: currentFiltersState.districts,
					taluks = taluks ?: currentFiltersState.taluks,
				)
				else -> currentFiltersState
			}
		}
		applyFilters()
	}
	
	private val _getCropState = MutableStateFlow(GetCropState<Crop>())
	val getCropState = _getCropState.asStateFlow()
	fun getCropById(id: String, selectedCropType: CropTypes){
		viewModelScope.launch(Dispatchers.IO){
            Log.d("homeViewModel", "getCropById:  $id || $selectedCropType")
			if (buyerFlow.value.crops.contains(selectedCropType)) {
				cropTypeManager.saveCropType(selectedCropType)
				cropType.update {
					cropTypeManager.getCropType()
				}
				_getCropState.update { it.copy(loading = true) }
				homeRepository
					.getCropById(id, selectedCropType)
					.onSuccess { crop ->
						_getCropState.update {
							it.copy(
								loading = false,
								success = true,
								crop = crop
							)
						}
					}
					.onError {
						_getCropState.update {
							it.copy(
								loading = false,
								success = false
							)
						}
						_events.send(ErrorEvent.Error(it))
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
				cropType = cropType.value,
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
						serviceNumber = number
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
		serviceNumber: String
	) {
		viewModelScope.launch(Dispatchers.IO) {
			callsRepository
				.createCall(
					fromId = _buyerFlow.value.id!!,
					toId = toId,
					cropType = cropType,
					cropId = cropId,
					serviceNumber = serviceNumber
				)
				.onSuccess {call ->
					_callState.update {
						it.copy(
							loading = false,
							success = true,
							phoneNumber = serviceNumber,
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

	fun switchCrop(crop: CropTypes) {
		viewModelScope.launch(Dispatchers.IO) {
			cropTypeManager.saveCropType(crop)
			paginator.reset()
			_cropsState.update { GetCropListState() }
			_filterCrops.update { GetCropListState() }
			getCrops()
			cropType.update {
				cropTypeManager.getCropType()
			}
			Log.d("homeViewModel", "CropType: ${cropType.value}")
		}
	}

	private val _updateCropState = MutableStateFlow(CropState())
	val updateCropState = _updateCropState.asStateFlow()
	fun addCrop(cropType: CropTypes){
		viewModelScope.launch {
			_updateCropState.update { it.copy(loading = true) }
			var crops = buyerFlow.value.crops
			crops = crops + cropType
			val userId = buyerFlow.value.id
//			_buyerFlow.update {
//				it.copy(
//					crops = crops
//				)
//			}

			homeRepository.updateCrops(
				crops = crops.map { getCropName(it) },
				userId = userId
			)
				.onSuccess {
					_updateCropState.update {
						it.copy(
							loading = false,
							success = true
						)
					}
				}
				.onError {
					_updateCropState.update {
						it.copy(
							loading = false,
							success = false
						)
					}
				}
		}
	}

	fun deleteCrop(cropType: CropTypes){
		viewModelScope.launch {
			_updateCropState.update { it.copy(loading = true) }
			var crops = buyerFlow.value.crops
			crops = crops - cropType
			val userId = buyerFlow.value.id
//			_buyerFlow.update {
//				it.copy(
//					crops = crops
//				)
//			}

			homeRepository.updateCrops(
				crops = crops.map { getCropName(it) },
				userId = userId
			)
				.onSuccess {
					_updateCropState.update {
						it.copy(
							loading = false,
							success = true
						)
					}
				}
				.onError {
					_updateCropState.update {
						it.copy(
							loading = false,
							success = false
						)
					}
				}
		}
	}
}