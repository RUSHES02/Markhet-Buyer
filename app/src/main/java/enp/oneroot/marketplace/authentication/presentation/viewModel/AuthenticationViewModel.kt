package enp.oneroot.marketplace.authentication.presentation.viewModel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import enp.oneroot.marketplace.authentication.domain.AuthenticationRepository
import enp.oneroot.marketplace.authentication.domain.modal.PincodeInfo
import enp.oneroot.marketplace.authentication.domain.modal.SendOtp
import enp.oneroot.marketplace.authentication.presentation.state.AuthenticationState
import enp.oneroot.marketplace.authentication.presentation.state.OnBoardingUserSate
import enp.oneroot.marketplace.authentication.presentation.state.OtpState
import enp.oneroot.marketplace.authentication.presentation.state.SendOtpState
import enp.oneroot.marketplace.core.data.local.BuyerCoordinateManager
import enp.oneroot.marketplace.core.data.local.CropTypeManager
import enp.oneroot.marketplace.core.data.local.TokenManager
import enp.oneroot.marketplace.core.domain.util.ErrorEvent
import enp.oneroot.marketplace.core.domain.util.onError
import enp.oneroot.marketplace.core.domain.util.onSuccess
import enp.oneroot.marketplace.core.presentation.utils.ChatHelper
import enp.oneroot.marketplace.core.presentation.utils.getEnglishCropName
import enp.oneroot.marketplace.priceControl.domain.PriceRepository
import com.mixpanel.android.mpmetrics.MixpanelAPI
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.json.JSONObject

class AuthenticationViewModel(
	private val authenticationRepository: AuthenticationRepository,
	private val priceRepository: PriceRepository,
	private val tokenManager: TokenManager,
	private val cropTypeManager: CropTypeManager,
	private val coordinateManager: BuyerCoordinateManager,
	private val mixpanel: MixpanelAPI,
): ViewModel() {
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
	
	private val _isOtpLoading = MutableStateFlow(false)
	val isOtpLoading = _isOtpLoading.asStateFlow()
	
	fun setLoaderVisibility(isVisible: Boolean) {
		_isOtpLoading.update { isVisible }
	}
	
	private val _sendOtpState = MutableStateFlow(SendOtpState())
	val sendOtpState = _sendOtpState.asStateFlow()
	fun sendOtp(
		mobileNumber: String
	){
		viewModelScope.launch(Dispatchers.IO) {
			_sendOtpState.update {  it.copy(loading = true) }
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
				}
				.onError {
					_sendOtpState.update {
						it.copy(
							loading = false,
							success = false,
							data = SendOtp()
						)
					}
					_events.send(ErrorEvent.Error(it))
				}
		}
	}
	
	fun clearOTPState(){
		_sendOtpState.update {
			it.copy(
				loading = false,
				success = false
			)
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
				}
				.onError {
					_authenticationState.update {
						it.copy(
							loading = false,
							success = false
						)
					}
					_events.send(ErrorEvent.Error(it))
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
		val locationDetails: PincodeInfo = _pincodeInfoList.value.findLast {
			it.village == village
		} ?: _pincodeInfoList.value[0]
		
		_onBoardingUserState.update {
			it.copy(
				user = it.user.copy(
					name = name,
					pincode = pincode,
					village = village,
					district = locationDetails.district,
					taluk = locationDetails.taluk,
					crops = listOf(selectedCrop)
				)
			)
		}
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
			
			_onBoardingUserState.value.user.let { loginUser ->
				authenticationRepository
					.loginUser(
						mobileNumber = loginUser.mobileNumber,
						otp = otp,
						deviceId = deviceId
					)
					.onSuccess { auth ->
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
							getCoordinates("${auth.buyer.village!!}, ${auth.buyer.pincode}")
							priceRepository.getDailyPrice()
							_authenticationState.update {
								it.copy(
									auth = auth,
								)
							}
							updateFcmToken(buyerId = auth.buyer.id!!, fcmToken = fcmToken)
							saveUser()
							mixpanel.identify(auth.buyer.id, true)
							mixpanel.people.set("name", auth.buyer.name)
							mixpanel.people.set("mobileNumber", auth.buyer.mobileNumber)
							mixpanel.people.set("village", auth.buyer.village)
							mixpanel.people.set("language", auth.buyer.language)
							_authenticationState.update {
								it.copy(
									loading = false,
									success = true,
									state = auth.status
								)
							}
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
					}
			}
		}
	}
	
	fun signUpUser() {
		viewModelScope.launch(Dispatchers.IO) {
			_authenticationState.update { it.copy(loading = true) }
			val fcmToken = ChatHelper.getFcmToken()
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
						getCoordinates("${auth.buyer.village!!}, ${auth.buyer.pincode}")
						_authenticationState.update {
							it.copy(
								auth = auth,
							)
						}
						saveUser()
						mixpanel.identify(auth.buyer.id, true)
						mixpanel.people.set("name", auth.buyer.name)
						mixpanel.people.set("mobileNumber", auth.buyer.mobileNumber)
						mixpanel.people.set("village", auth.buyer.village)
						mixpanel.people.set("language", auth.buyer.language)
						mixpanel.track("Page", JSONObject().apply {
							put("name", "Registration")
							put("success", true)
						})
						_authenticationState.update {
							it.copy(
								loading = false,
								success = true
							)
						}
					}
					.onError {
						_authenticationState.update {
							it.copy(
								loading = false,
								success = false
							)
						}
						mixpanel.track("Page", JSONObject().apply {
							put("name", "Registration")
							put("success", false)
							put("message", it.message)
						})
						_events.send(ErrorEvent.Error(it))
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
				}
				.onError {
					_events.send(ErrorEvent.Error(it))
					mixpanel.track("Page", JSONObject().apply {
						put("name", "Registration")
						put("success", false)
						put("message", it.message)
					})
				}
		}
	}
	
	private suspend fun updateFcmToken(buyerId: String, fcmToken: String){
		authenticationRepository
			.updateFcmToken(
				buyerId = buyerId,
				fcmToken = fcmToken
			)
	}
	
	private fun saveUser(){
		viewModelScope.launch(Dispatchers.IO) {
			authenticationRepository.saveUser(
				buyer = _authenticationState.value.auth.buyer
			)
		}
	}
}