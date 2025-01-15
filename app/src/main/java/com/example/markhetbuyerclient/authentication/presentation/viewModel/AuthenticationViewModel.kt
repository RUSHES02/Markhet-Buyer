package com.example.markhetbuyerclient.authentication.presentation.viewModel

import android.app.Application
import android.content.Context
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.markhetbuyerclient.MarkhetBuyerApp
import com.example.markhetbuyerclient.authentication.domain.AuthenticationRepository
import com.example.markhetbuyerclient.authentication.domain.modal.PincodeInfo
import com.example.markhetbuyerclient.authentication.presentation.state.AuthenticationState
import com.example.markhetbuyerclient.authentication.presentation.state.GetStreamTokenState
import com.example.markhetbuyerclient.authentication.presentation.state.OnBoardingUserSate
import com.example.markhetbuyerclient.authentication.presentation.state.OtpState
import com.example.markhetbuyerclient.authentication.presentation.state.SendOtpState
import com.example.markhetbuyerclient.authentication.presentation.state.VoiceSdkConnectState
import com.example.markhetbuyerclient.core.data.local.BuyerCoordinateManager
import com.example.markhetbuyerclient.core.data.local.CropTypeManager
import com.example.markhetbuyerclient.core.data.local.TokenManager
import com.example.markhetbuyerclient.core.domain.util.ErrorEvent
import com.example.markhetbuyerclient.core.domain.util.onError
import com.example.markhetbuyerclient.core.domain.util.onSuccess
import com.example.markhetbuyerclient.core.presentation.utils.ChatHelper
import com.example.markhetbuyerclient.priceControl.domain.PriceRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class AuthenticationViewModel(
	private val authenticationRepository: AuthenticationRepository,
	private val priceRepository: PriceRepository,
	private val tokenManager: TokenManager,
	private val app: Application,
	private val cropTypeManager: CropTypeManager,
	private val coordinateManager: BuyerCoordinateManager
): ViewModel() {
	private val TAG = "AuthVM"
//	private var client: StreamVideo? = null
	
	private val _events = Channel<ErrorEvent>()
	val events = _events.receiveAsFlow()
	
	private val _state = MutableStateFlow(OtpState())
	val state = _state.asStateFlow()
	
	fun onAction(action: OtpAction) {
		when(action) {
			is OtpAction.OnChangeFieldFocused -> {
				_state.update { it.copy(
					focusedIndex = action.index
				) }
			}
			is OtpAction.OnEnterNumber -> {
				enterNumber(action.number, action.index)
			}
			OtpAction.OnKeyboardBack -> {
				val previousIndex = getPreviousFocusedIndex(state.value.focusedIndex)
				_state.update { it.copy(
					code = it.code.mapIndexed { index, number ->
						if(index == previousIndex) {
							null
						} else {
							number
						}
					},
					focusedIndex = previousIndex
				) }
			}
		}
	}
	
	private fun enterNumber(number: Int?, index: Int) {
		val newCode = state.value.code.mapIndexed { currentIndex, currentNumber ->
			if(currentIndex == index) {
				number
			} else {
				currentNumber
			}
		}
		val wasNumberRemoved = number == null
		_state.update { it.copy(
			code = newCode,
			focusedIndex = if(wasNumberRemoved || it.code.getOrNull(index) != null) {
				it.focusedIndex
			} else {
				getNextFocusedTextFieldIndex(
					currentCode = it.code,
					currentFocusedIndex = it.focusedIndex
				)
			},
			isValid = if(newCode.none { it == null }) {
				_sendOtpState.value.success
			} else null
		) }
	}
	
	private fun getPreviousFocusedIndex(currentIndex: Int?): Int? {
		return currentIndex?.minus(1)?.coerceAtLeast(0)
	}
	
	private fun getNextFocusedTextFieldIndex(
		currentCode: List<Int?>,
		currentFocusedIndex: Int?
	): Int? {
		if(currentFocusedIndex == null) {
			return null
		}
		
		if(currentFocusedIndex == 3) {
			return currentFocusedIndex
		}
		
		return getFirstEmptyFieldIndexAfterFocusedIndex(
			code = currentCode,
			currentFocusedIndex = currentFocusedIndex
		)
	}
	
	private fun getFirstEmptyFieldIndexAfterFocusedIndex(
		code: List<Int?>,
		currentFocusedIndex: Int
	): Int {
		code.forEachIndexed { index, number ->
			if(index <= currentFocusedIndex) {
				return@forEachIndexed
			}
			if(number == null) {
				return index
			}
		}
		return currentFocusedIndex
	}
	
	private val _sendOtpState = MutableStateFlow(SendOtpState())
	val sendOtpState = _sendOtpState.asStateFlow()
	fun sendOtp(
		mobileNumber: String
	){
		Log.d(TAG, "SendOtp: 1")
		viewModelScope.launch(Dispatchers.IO) {
			_sendOtpState.update {  it.copy(loading = true) }
			Log.d(TAG, "SendOtp: 2")
			authenticationRepository
				.sendOtp(
					mobileNumber = mobileNumber
				)
				.onSuccess { result ->
					_sendOtpState.update {
						it.copy(
							loading = false,
							data = result,
							success = true
						)
					}
					Log.d(TAG, "SendOtp: ${result}, ${_sendOtpState.value}")
				}
				.onError {
					_sendOtpState.update {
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
	
	private val _pincodeInfoList = MutableStateFlow<List<PincodeInfo>>(emptyList())
	val pincodeInfoList: StateFlow<List<PincodeInfo>> = _pincodeInfoList
	
	fun getPincodeInfoList(pincode: String){
		viewModelScope.launch(Dispatchers.IO) {
			authenticationRepository
				.getPincodeInfo(
					pincode = pincode
				)
				.onSuccess { pincodeInfoList ->
					_pincodeInfoList.value = pincodeInfoList.data
					Log.d(TAG, "Pincode: ${pincodeInfoList.data}")
				}
				.onError {
					_authenticationState.update {
						it.copy(
							loading = false,
							success = false
						)
					}
					_events.send(ErrorEvent.Error(it))
					Log.d(TAG, "Pincode: Error")
				}
		}
	}
	
	private val _onBoardingUserState = MutableStateFlow(OnBoardingUserSate())
	val onBoardingUserState = _onBoardingUserState.asStateFlow()
	fun saveLanguage(lang: String){
		_onBoardingUserState.update {
			it.copy(
				user = it.user.copy(
					language = lang,
				)
			)
		}
	}
	
	fun saveMobileNumber(
		mobileNumber: String
	){
		_onBoardingUserState.update {
			it.copy(
				user = it.user.copy(
					mobileNumber = mobileNumber
				)
			)
		}
	}
	
	fun saveAuthDetails(
		name: String,
		selectedCrop: String,
		pincode: String,
		village: String
	){
		Log.d(TAG, "saveRegister: $name,")
		val locationDetails = _pincodeInfoList.value.find {
			it.village == village
		}
		_onBoardingUserState.update {
			it.copy(
				user = it.user.copy(
					name = name,
					pincode = locationDetails!!.pincode,
					village = locationDetails.village,
					district = locationDetails.district,
					taluk = locationDetails.taluk,
					crops = listOf(selectedCrop)
				)
			)
		}
		Log.d(TAG, "saveRegister: ${_onBoardingUserState.value}")
		
	}
	
	private val _authenticationState = MutableStateFlow(AuthenticationState())
	val authenticationState = _authenticationState.asStateFlow()
	fun checkUser(
		context: Context,
		otp: String
	) {
		viewModelScope.launch(Dispatchers.IO) {
			_authenticationState.update { it.copy(loading = true) }
			
			val fcmToken = ChatHelper.getFcmToken()
			val deviceId = ChatHelper.getAndroidId(context)
			Log.d(TAG, "FcmToken: $fcmToken || DeviceId: $deviceId")
			
			_onBoardingUserState.value.user.let { loginUser ->
				authenticationRepository
					.loginUser(
						mobileNumber = loginUser.mobileNumber,
						otp = otp,
						deviceId = deviceId
					)
					.onSuccess { auth ->
						Log.d(TAG, "checkUser $auth")
						_onBoardingUserState.update {
							it.copy(
								user = it.user.copy(
									deviceId = deviceId,
								)
							)
						}
						if (auth.status != 404) {
							tokenManager.saveAccessTokens(
								accessToken = auth.accessToken!!,
								refreshToken = auth.refreshToken!!
							)
							tokenManager.saveFcmToken(
								fcmToken = fcmToken
							)
							cropTypeManager.saveCropType(auth.buyer.crops)
							getCoordinates(auth.buyer.village!!)
							priceRepository.getDailyPrice()
							Log.d(TAG, "Login: Success")
							_authenticationState.update {
								it.copy(
									loading = false,
									success = true,
									auth = auth,
									state = auth.status
								)
							}
							saveUser()
						}else{
							_authenticationState.update {
								it.copy(
									loading = false,
									success = false,
									auth = auth,
									state = auth.status
								)
							}
						}
					}
					.onError {
						_authenticationState.update {
							it.copy(
								loading = false,
								success = false
							)
						}
						_events.send(ErrorEvent.Error(it))
						Log.d(TAG, "Login: Error")
					}
			}
		}
	}
	
	fun signUpUser() {
		viewModelScope.launch(Dispatchers.IO) {
			_authenticationState.update { it.copy(loading = true) }
			val fcmToken = ChatHelper.getFcmToken()
			Log.d(TAG, "FcmToken: $fcmToken")
			_onBoardingUserState.value.user.let { onBoardingUser ->
				authenticationRepository
					.signUpUser(
						deviceId = onBoardingUser.deviceId,
						fcmToken = fcmToken,
						mobileNumber = onBoardingUser.mobileNumber,
						name = onBoardingUser.name,
						language = onBoardingUser.language,
						identity = "BUYER",
						village = onBoardingUser.village,
						district = onBoardingUser.district,
						taluk = onBoardingUser.taluk,
						pincode = onBoardingUser.pincode,
						crops = onBoardingUser.crops
					)
					.onSuccess { auth ->
						tokenManager.saveAccessTokens(
							accessToken = auth.accessToken!!,
							refreshToken = auth.refreshToken!!
						)
						tokenManager.saveFcmToken(
							fcmToken = fcmToken
						)
						cropTypeManager.saveCropType(auth.buyer.crops)
						getCoordinates(village = auth.buyer.village ?: "")
//						getStreamToken()
							Log.d(TAG, "SignUp: Success")
						_authenticationState.update {
							it.copy(
								loading = false,
								success = true,
								auth = auth,
							)
						}
						saveUser()
						
					}
					.onError {
						_authenticationState.update {
							it.copy(
								loading = false,
								success = false
							)
						}
						_events.send(ErrorEvent.Error(it))
						Log.d(TAG, "SignUp: Error")
					}
			}
		}
	}
	
	private fun getCoordinates(village: String) {
		viewModelScope.launch(Dispatchers.IO) {
			authenticationRepository
				.getCoordinates(village)
				.onSuccess {coordinate ->
					coordinateManager.saveCoordinates(
						latitude = coordinate.latitude,
						longitude = coordinate.longitude
					)
					Log.d(TAG, "Coordinates: ${coordinate}")
				}
				.onError {
					_events.send(ErrorEvent.Error(it))
					Log.d(TAG, "Coordinates: Error")
				}
		}
	}
	
//	private val _getStreamTokenState = MutableStateFlow(GetStreamTokenState())
//	val getStreamTokenState = _getStreamTokenState.asStateFlow()
//	private fun getStreamToken(){
//		viewModelScope.launch(Dispatchers.IO) {
//			_getStreamTokenState.update { it.copy(loading = true) }
//			authenticationRepository
//				.getStreamToken()
//				.onSuccess {streamToken ->
//					_getStreamTokenState.update {
//						it.copy(
//							loading = false,
//							success = true,
//							data = streamToken
//						)
//					}
//					connectToVoiceSdk()
//					Log.d(TAG, streamToken.token)
//				}
//				.onError {
//					_getStreamTokenState.update {
//						it.copy(
//							loading = false,
//							success = false
//						)
//					}
//					_events.send(ErrorEvent.Error(it))
//					Log.d(TAG, "StreamToken: Error ${it.message}")
//				}
//		}
//	}

	private fun saveUser(){
		viewModelScope.launch(Dispatchers.IO) {
			Log.d(TAG, "saveUser: ${_authenticationState.value.auth.buyer}")
			authenticationRepository.saveUser(
				buyer = _authenticationState.value.auth.buyer
			)
		}
	}
//	private val _voiceConnectState = MutableStateFlow(VoiceSdkConnectState())
//	private fun connectToVoiceSdk(){
//		(app as MarkhetBuyerApp).initVideoClient(
//			user = _authenticationState.value.auth.buyer,
//			token = _getStreamTokenState.value.data!!.token
//		)
//		Log.d("GetStreamIO", "initVideoClient:")
//		_voiceConnectState.update { it.copy(isConnected = true) }
//	}
}