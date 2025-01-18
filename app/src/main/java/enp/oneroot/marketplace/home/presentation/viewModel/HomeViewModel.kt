package enp.oneroot.marketplace.home.presentation.viewModel

import android.util.Log
import androidx.compose.runtime.mutableStateOf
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
import enp.oneroot.marketplace.core.presentation.utils.getCropName
import enp.oneroot.marketplace.home.data.repository.GetCropsPaginator
import enp.oneroot.marketplace.home.domain.HomeRepository
import enp.oneroot.marketplace.home.domain.modal.Crop
import enp.oneroot.marketplace.home.domain.modal.Turmeric
import enp.oneroot.marketplace.home.presentation.modals.FilterTagUi
import enp.oneroot.marketplace.home.presentation.state.BananaFilterState
import enp.oneroot.marketplace.home.presentation.state.DryCoconutFilterState
import enp.oneroot.marketplace.home.presentation.state.FiltersState
import enp.oneroot.marketplace.home.presentation.state.GetCropListState
import enp.oneroot.marketplace.home.presentation.state.GetCropState
import enp.oneroot.marketplace.home.presentation.state.GetDailyPriceState
import enp.oneroot.marketplace.home.presentation.state.TenderCoconutFilterState
import enp.oneroot.marketplace.home.presentation.state.TurmericFilterState
import enp.oneroot.marketplace.priceControl.domain.PriceRepository
import enp.oneroot.marketplace.profile.presentation.state.UpdateDetailState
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

class HomeViewModel (
	private val homeRepository: HomeRepository,
	cropTypeManager: CropTypeManager,
	private val lastSessionManager: LastSessionManager,
	private val priceRepository: PriceRepository,
	private val coordinateManager: BuyerCoordinateManager,
	private val callsRepository: CallsRepository,
): ViewModel() {
	
	private val TAG = "HOME VIEW MODEL"
	private val _events = Channel<ErrorEvent>()
	val events = _events.receiveAsFlow()
	
	val cropType = cropTypeManager.getCropType()
	var buyerFlow = mutableStateOf<Buyer?>(null)
		private set
	
	fun getBuyerDetails(){
		viewModelScope.launch(Dispatchers.IO) {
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
	
	private val _getDailyPrice = MutableStateFlow(GetDailyPriceState())
	val getDailyPrice = _getDailyPrice.asStateFlow()
	fun getDailyPrice(){
		viewModelScope.launch(Dispatchers.IO){
			_getDailyPrice.update { it.copy(loading = true) }
			_updatePrice.update { it.copy(loading = true, success = false) }
			priceRepository
				.getDailyPrice()
				.onSuccess { priceList ->
					_getDailyPrice.update {
						it.copy(
							priceList = priceList,
							loading = false,
							success = true
						)
					}
					Log.d(TAG, "GetDailyPrice: $priceList")
				}
				.onError {
					_getDailyPrice.update {
						it.copy(
							loading = false,
							success = false
						)
					}
					_events.send(ErrorEvent.Error(it))
					Log.d(TAG, "GetDailyPrice: Error")
				}
		}
	}
	
	private val _updatePrice = MutableStateFlow(UpdateDetailState())
	val updatePrice = _updatePrice.asStateFlow()
	fun updatePrice(price: Double, variety: String){
		viewModelScope.launch(Dispatchers.IO)  {
			_updatePrice.update { it.copy(loading = true, success = false) }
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
						getDailyPrice()
						Log.d(TAG, "UpdatedPrice: $it")
					}
					.onError {
						_updatePrice.update {
							it.copy(
								loading = false,
								success = false
							)
						}
						_events.send(ErrorEvent.Error(it))
						Log.d(TAG, "UpdatedPrice: Error")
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
						getDailyPrice()
						Log.d(TAG, "UpdatedPrice: $it")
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

	private val _filtersState = MutableStateFlow<FiltersState>(TenderCoconutFilterState())
	val filtersState = _filtersState.asStateFlow()
	
	private fun setFilterCropType(){
		when (cropType){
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
		}
	}
	private val _cropsState = MutableStateFlow(GetCropListState<Crop>())
	
	val cropState = _cropsState
		.onStart {
			getBuyerDetails()
			getCrops()
			getDailyPrice()
			isFirstSession()
			setFilterCropType()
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
			homeRepository.getCropList(nextPage, 10)
		},
		getNextKey = {
			_cropsState.value.page + 1
		},
		onResult = { result ->
			val buyerCoordinates = coordinateManager.getCoordinates()
			result
				.onSuccess { items ->
//					Log.d(TAG, "coordinates, buyer=${buyerCoordinates} || farmer=${items.first().farmer.coordinates}")
					_cropsState.update {
						it.copy(
							crops = (_cropsState.value.crops + items)
								.distinctBy { it.cropId }
								.map { crop ->
									crop
										.setDistance(
											DistanceCalculator.haversine(
												buyerCoordinates,
												crop.farmer.coordinates
											).roundToTwoDecimalPlaces()
										)
										.setScore()
								},
							page = _cropsState.value.page + 1,
							endReached = items.isEmpty(),
							isLoading = false,
							success = true
						)
					}
					_filterCrops.update {
						it.copy(
							crops = (_cropsState.value.crops + items)
								.distinctBy { it.cropId }
								.map { crop ->
									crop
										.setDistance(
											DistanceCalculator.haversine(
												buyerCoordinates,
												crop.farmer.coordinates
											).roundToTwoDecimalPlaces()
										)
										.setScore()
								},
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
			Log.d(TAG,"Buyer Details: ${buyerFlow.value}")
		}
	}
	
	fun applyFilters() {
		viewModelScope.launch {
			_filterCrops.update { it.copy(loading = true) }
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
				
				when (filters){
					is TurmericFilterState -> {
						val selectedPolish = (_filtersState.value as TurmericFilterState).polished.filter { it.isSelected }.map { it.name }
						val selectedTurmericType = (_filtersState.value as TurmericFilterState).type.filter { it.isSelected }.map { it.name }
					
						val polishFilter = (selectedPolish.isEmpty() || selectedPolish.contains((crop as Turmeric).polishType))
						val turmericTypeFilter = (selectedTurmericType.isEmpty() || selectedTurmericType.contains((crop as Turmeric).turmericType))
						locationFilter && verifiedFilter && harvestedFilter && varietyFilter && polishFilter && turmericTypeFilter
					}
					else ->{
						locationFilter && verifiedFilter && harvestedFilter && varietyFilter
					}
				}
			}
			Log.d(TAG, "applyFilters: ${_cropsState.value.crops} || $filteredCrops")
			_filterCrops.update { it.copy(
				crops = filteredCrops.distinctBy { it.cropId },
				loading = false
			) }
		}
	}
	
	fun setHarvestedFilter(isSelected: Boolean) {
		_filtersState.update { currentFiltersState ->
			when (currentFiltersState) {
				is TenderCoconutFilterState -> currentFiltersState.copy(
					harvested = currentFiltersState.harvested.copy(isSelected = isSelected)
				)
				is DryCoconutFilterState -> currentFiltersState.copy(
					harvested = currentFiltersState.harvested.copy(isSelected = isSelected)
				)
				is TurmericFilterState -> currentFiltersState.copy(
					harvested = currentFiltersState.harvested.copy(isSelected = isSelected)
				)
				is  BananaFilterState -> currentFiltersState.copy(
					harvested = currentFiltersState.harvested.copy(isSelected = isSelected)
				)
				else -> currentFiltersState
			}
		}
	}
	
	fun setVerifiedFarmFilter(isSelected: Boolean) {
		_filtersState.update { currentFiltersState ->
			when (currentFiltersState) {
				is TenderCoconutFilterState -> currentFiltersState.copy(
					verified = currentFiltersState.verified.copy(isSelected = isSelected)
				)
				is DryCoconutFilterState -> currentFiltersState.copy(
					verified = currentFiltersState.verified.copy(isSelected = isSelected)
				)
				is TurmericFilterState -> currentFiltersState.copy(
					verified = currentFiltersState.verified.copy(isSelected = isSelected)
				)
				is BananaFilterState -> currentFiltersState.copy(
					verified = currentFiltersState.verified.copy(isSelected = isSelected)
				)
				else -> currentFiltersState
			}
		}
	}
	
	fun setLocationsFilter(districts: List<FilterTagUi>, taluks: List<FilterTagUi>) {
		_filtersState.update { currentFiltersState ->
			when (currentFiltersState) {
				is TenderCoconutFilterState -> currentFiltersState.copy(
					districts = districts,
					taluks = taluks
				)
				is DryCoconutFilterState -> currentFiltersState.copy(
					districts = districts,
					taluks = taluks
				)
				is TurmericFilterState -> currentFiltersState.copy(
					districts = districts,
					taluks = taluks
				)
				is BananaFilterState -> currentFiltersState.copy(
					districts = districts,
					taluks = taluks
				)
				else -> currentFiltersState
			}
		}
	}
	
	fun setVarietyFilter(varieties: List<FilterTagUi>) {
		_filtersState.update { currentFiltersState ->
			when (currentFiltersState) {
				is TenderCoconutFilterState -> currentFiltersState.copy(
					varieties = varieties
				)
				is DryCoconutFilterState -> currentFiltersState.copy(
					varieties = varieties
				)
				is TurmericFilterState -> currentFiltersState.copy(
					varieties = varieties
				)
				is BananaFilterState -> currentFiltersState.copy(
					varieties = varieties
				)
				else -> currentFiltersState
			}
		}
	}
	
	fun setTurmericFilters(polishType: List<FilterTagUi>, turmericType: List<FilterTagUi>) {
		_filtersState.update { currentFiltersState ->
			when (currentFiltersState) {
				is TurmericFilterState -> currentFiltersState.copy(
					polished = polishType,
					type = turmericType
				)
				else -> currentFiltersState
			}
		}
	}
	
	private val _getCropState = MutableStateFlow(GetCropState<Crop>())
	val getCropState = _getCropState.asStateFlow()
	fun getCropById(id: String){
		viewModelScope.launch(Dispatchers.IO){
			_getCropState.update { it.copy( loading = true) }
			homeRepository
				.getCropById(id)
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