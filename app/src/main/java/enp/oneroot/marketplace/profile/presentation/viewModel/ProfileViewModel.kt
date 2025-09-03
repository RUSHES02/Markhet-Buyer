package enp.oneroot.marketplace.profile.presentation.viewModel

import android.content.Context
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import enp.oneroot.marketplace.core.data.local.CropTypeManager
import enp.oneroot.marketplace.core.data.local.TokenManager
import enp.oneroot.marketplace.core.domain.CropTypes
import enp.oneroot.marketplace.core.domain.modal.Buyer
import enp.oneroot.marketplace.core.domain.util.ErrorEvent
import enp.oneroot.marketplace.core.domain.util.onError
import enp.oneroot.marketplace.core.domain.util.onSuccess
import enp.oneroot.marketplace.core.presentation.utils.ChatHelper
import enp.oneroot.marketplace.core.presentation.utils.getCropName
import enp.oneroot.marketplace.home.domain.HomeRepository
import enp.oneroot.marketplace.home.presentation.state.CropState
import enp.oneroot.marketplace.home.presentation.state.GetDailyPriceState
import enp.oneroot.marketplace.marketPrices.domain.MarketPriceRepository
import enp.oneroot.marketplace.marketPrices.presentation.state.MarketPriceState
import enp.oneroot.marketplace.priceControl.domain.PriceRepository
import enp.oneroot.marketplace.profile.domain.ProfileRepository
import enp.oneroot.marketplace.profile.presentation.state.LogoutState
import enp.oneroot.marketplace.profile.presentation.state.UpdateDetailState
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ProfileViewModel(
	private val homeRepository: HomeRepository,
	private val profileRepository: ProfileRepository,
	private val tokenManager: TokenManager,
	private val cropTypeManager: CropTypeManager,
	private val priceRepository: PriceRepository,
	private val marketPriceRepository: MarketPriceRepository,
): ViewModel() {
	
	var cropType = cropTypeManager.getCropType()
	private val _events = Channel<ErrorEvent>()
	val events = _events.receiveAsFlow()
	
	private val _buyerFlow = MutableStateFlow(Buyer())
	val buyerFlow = _buyerFlow
		.onStart {
			getBuyerDetails()
			getDailyPrice()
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
				_buyerFlow.update { buyer }
				Log.d("ProfileVm", "Buyer: $buyer")
			} catch (e: Exception) {
			}
		}
	}
	
	private val _getDailyPrice = MutableStateFlow(GetDailyPriceState())
	val getDailyPrice = _getDailyPrice.asStateFlow()
	fun getDailyPrice(){
		viewModelScope.launch(Dispatchers.IO){
			_getDailyPrice.update { it.copy(loading = true) }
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
				}
				.onError {
					_getDailyPrice.update {
						it.copy(
							loading = false,
							success = false
						)
					}
					_events.send(ErrorEvent.Error(it))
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
						getDailyPrice()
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
					}
			}
		}
	}
	
	private val _updateLanguage = MutableStateFlow(UpdateDetailState())
	val updateLanguage = _updateLanguage.asStateFlow()
	fun updateLanguage(language: String){
		if (buyerFlow.value?.language != language) {
			viewModelScope.launch(Dispatchers.IO)  {
				_updateLanguage.update { it.copy(loading = true) }
				profileRepository
					.updateLanguage(language)
					.onSuccess {
						_updateLanguage.update {
							it.copy(
								success = true,
								loading = false
							)
						}
						clearLanguageState()
					}
					.onError {
						_updateLanguage.update {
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
	fun clearLanguageState(){
		_updateLanguage.update {
			it.copy(
				loading = false,
				success = false,
			)
		}
	}

	private val _logoutState = MutableStateFlow(LogoutState())
	val logoutState = _logoutState.asStateFlow()
	fun logout(context: Context) {
		viewModelScope.launch(Dispatchers.IO) {
			
			_logoutState.update { it.copy(loading = true) }
			var deviceId = ChatHelper.getAndroidId(context)
			profileRepository
				.logoutUser(
					deviceId = deviceId,
					userId = buyerFlow.value.id!!
				)
				.onSuccess {
					tokenManager.clearToken()
					_logoutState.update { it.copy(
						loading = false,
						success = true
					) }
				}
				.onError {
					_logoutState.update { it.copy(
						loading = false,
						success = false
					) }
				}
		}
	}

	private val _marketPriceState = MutableStateFlow(MarketPriceState())
	val marketPriceState = _marketPriceState.asStateFlow()
	fun loadMarketPrice() {
		viewModelScope.launch(Dispatchers.IO) {
			_marketPriceState.update { it.copy(loading = true) }
			marketPriceRepository
				.fetchMarkets(cropType)
				.onSuccess { marketList ->
					_marketPriceState.update { state ->
						state.copy(
							loading = false,
							success = true,
							marketList = marketList
						)
					}
					Log.d("HomeVm", "Market Price: ${_marketPriceState.value}")
				}
				.onError {
					_marketPriceState.update { state ->
						state.copy(
							loading = false,
							success = false
						)
					}
				}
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