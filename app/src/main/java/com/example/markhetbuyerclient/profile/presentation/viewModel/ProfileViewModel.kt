package com.example.markhetbuyerclient.profile.presentation.viewModel

import android.content.Context
import android.util.Log
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.markhetbuyerclient.core.data.local.CropTypeManager
import com.example.markhetbuyerclient.core.data.local.TokenManager
import com.example.markhetbuyerclient.core.domain.modal.Buyer
import com.example.markhetbuyerclient.core.domain.util.ErrorEvent
import com.example.markhetbuyerclient.core.domain.util.onError
import com.example.markhetbuyerclient.core.domain.util.onSuccess
import com.example.markhetbuyerclient.core.presentation.utils.ChatHelper
import com.example.markhetbuyerclient.core.presentation.utils.getCropName
import com.example.markhetbuyerclient.home.presentation.state.GetCropListState
import com.example.markhetbuyerclient.home.presentation.state.GetDailyPriceState
import com.example.markhetbuyerclient.priceControl.domain.PriceRepository
import com.example.markhetbuyerclient.profile.domain.ProfileRepository
import com.example.markhetbuyerclient.profile.presentation.state.LogoutState
import com.example.markhetbuyerclient.profile.presentation.state.UpdateDetailState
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
	private val profileRepository: ProfileRepository,
	private val tokenManager: TokenManager,
	cropTypeManager: CropTypeManager,
	private val priceRepository: PriceRepository
): ViewModel() {
	
	private val TAG = "ProfileVM"
	val cropType = cropTypeManager.getCropType()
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
				Log.d(TAG, "Buyer ${buyer}")
				_buyerFlow.update { buyer }
			} catch (e: Exception) {
				Log.e(TAG, "Error fetching buyer details", e)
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
						Log.d(TAG, "SendOtp: Error")
					}
			}
		}
	}
	
	
	private fun clearLanguageState(){
		_updateLanguage.update {
			it.copy(
				loading = true,
				success = false,
			)
		}
	}
	private val _logoutState = MutableStateFlow(LogoutState())
	val logoutState = _logoutState.asStateFlow()
	fun logout(context: Context) {
		viewModelScope.launch(Dispatchers.IO) {
			tokenManager.clearToken()
			_logoutState.update { it.copy(loading = true) }
			var deviceId = ChatHelper.getAndroidId(context)
			profileRepository
				.logoutUser(
					deviceId = deviceId,
					userId = buyerFlow.value?.id!!
				)
				.onSuccess {
					Log.d(TAG, "logout: Success")
					_logoutState.update { it.copy(
						loading = false,
						success = true
					) }
				}
				.onError {
					Log.d(TAG, "logout: $it")
					_logoutState.update { it.copy(
						loading = false,
						success = false
					) }
				}
		}
	}
}