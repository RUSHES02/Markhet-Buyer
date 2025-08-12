package enp.oneroot.marketplace.authentication.presentation.viewModel

import android.content.Context
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import enp.oneroot.marketplace.analytics.Analytics
import enp.oneroot.marketplace.authentication.domain.AuthenticationRepository
import enp.oneroot.marketplace.authentication.domain.modal.Auth
import enp.oneroot.marketplace.authentication.domain.modal.PincodeInfo
import enp.oneroot.marketplace.authentication.domain.modal.SendOtp
import enp.oneroot.marketplace.authentication.presentation.state.AuthenticationState
import enp.oneroot.marketplace.authentication.presentation.state.LocationListState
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
import enp.oneroot.marketplace.priceControl.domain.PriceRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

/**
 * The `AuthenticationViewModel` class manages the authentication process and related user data.
 *
 * This ViewModel handles OTP verification, user registration, login, and management of user details
 * and preferences, such as language, mobile number, crop type, and location information. It interacts
 * with various repositories and managers to persist data, communicate with the server, and handle
 * user-related actions.
 *
 * @property authenticationRepository The repository for handling authentication-related network requests.
 * @property priceRepository The repository for fetching price-related data.
 * @property tokenManager The manager for storing and retrieving authentication tokens.
 * @property cropTypeManager The manager for handling the user's selected crop type.
 * @property coordinateManager The manager for storing and retrieving the user's coordinates.
 * @property mixpanel The Mixpanel API instance for tracking user events and properties.
 */
class AuthenticationViewModel(
	private val authenticationRepository: AuthenticationRepository,
	private val priceRepository: PriceRepository,
	private val tokenManager: TokenManager,
	private val cropTypeManager: CropTypeManager,
	private val coordinateManager: BuyerCoordinateManager,
	private val analytics: Analytics
): ViewModel() {
	//Channel to send error events
	private val _events = Channel<ErrorEvent>()
	val events = _events.receiveAsFlow()
	
	// MutableStateFlow to hold the OTP state
	private val _state = MutableStateFlow(OtpState())
	val state = _state.asStateFlow()
	
	/**
	 * Handles actions related to the OTP (One-Time Password) input.
	 *
	 * This function processes different types of [OtpAction] and updates the state of the OTP input accordingly.
	 *
	 * @param action The [OtpAction] to be performed. It can be one of the following:
	 *   - [OtpAction.OnChangeFieldFocused]: Indicates that a specific OTP input field has gained focus.
	 *   - [OtpAction.OnEnterNumber]: Indicates that a number has been entered into an OTP input field.
	 *   - [OtpAction.OnKeyboardBack]: Indicates that the backspace key has been pressed, requiring to clear the previous digit.
	 *
	 * The function updates the internal state (`_state`) based on the received action.
	 *
	 * **Functionality per action type:**
	 *
	 *   - **OtpAction.OnChangeFieldFocused:**
	 *     - Updates the `focusedIndex` in the state to reflect the newly focused field.
	 *     - This helps manage which OTP field is currently active.
	 *
	 *   - **OtpAction.OnEnterNumber:**
	 *     - Calls the `enterNumber` function (assumed to be defined elsewhere) to handle the number input.
	 *     - `enterNumber` is expected to update the OTP code with the entered number.
	 *
	 *   - **OtpAction.OnKeyboardBack:**
	 *     - Determines the index of the previously focused field using `getPreviousFocusedIndex`.
	 *     - Clears the digit in the previous field within the `code` list.
	 *     - Updates the `focusedIndex` to the index of the previous field, effectively moving the focus.
	 */
	fun onAction(action: OtpAction) {
		when (action) {
			is OtpAction.OnChangeFieldFocused -> {
				// Updates the currently focused OTP input field
				_state.update { it.copy(
					focusedIndex = action.index
				) }
			}
			is OtpAction.OnEnterNumber -> {
				// Handles number input in the OTP fields
				enterNumber(action.number, action.index)
			}
			OtpAction.OnKeyboardBack -> {
				// Moves focus to the previous field when backspace is pressed
				val previousIndex = getPreviousFocusedIndex(state.value.focusedIndex)
				_state.update { it.copy(
					code = it.code.mapIndexed { index, number ->
						if (index == previousIndex) {
							null  // Clears the previous OTP digit
						} else {
							number
						}
					},
					focusedIndex = previousIndex
				) }
			}
		}
	}
	
	/**
	 * Enters a number into the code at the specified index.
	 *
	 * This function handles updating the OTP code state with a new number or removing an existing one.
	 * It also manages the focus of the input fields and determines if the entered code is valid.
	 *
	 * @param number The number to enter. Pass `null` to remove the number at the given index.
	 * @param index The index of the digit within the code to update (0-based).
	 *
	 * Behavior:
	 * - **Number Entry:** If `number` is not null, it replaces the existing number at `index` in the code.
	 * - **Number Removal:** If `number` is null, it clears the digit at `index`, effectively removing it.
	 * - **Focus Management:**
	 *   - If a number is removed or a field was already filled, the focus remains on the current `focusedIndex`.
	 *   - Otherwise, it calculates the next suitable field to focus on using `getNextFocusedTextFieldIndex`.
	 * - **Validity Check:**
	 *   - After updating the code, it checks if all fields in the `newCode` are filled (no nulls).
	 *   - If all fields are filled, it determines the validity of the code based on the `_sendOtpState.value.success`.
	 *   - If not all fields are filled, `isValid` is set to `null`, indicating an incomplete code.
	 * - **State Update:** Updates the `_state` flow with the modified code, the new `focusedIndex`, and the `isValid` flag.
	 */
	private fun enterNumber(number: Int?, index: Int) {
		val newCode = state.value.code.mapIndexed { currentIndex, currentNumber ->
			if (currentIndex == index) {
				number  // Updates the entered digit at the given index
			} else {
				currentNumber
			}
		}
		
		val wasNumberRemoved = number == null
		_state.update { it.copy(
			code = newCode,
			
			// Determines the next field to focus on
			focusedIndex = if (wasNumberRemoved || it.code.getOrNull(index) != null) {
				it.focusedIndex
			} else {
				getNextFocusedTextFieldIndex(
					currentCode = it.code,
					currentFocusedIndex = it.focusedIndex
				)
			},
			
			// Checks if all fields are filled, then validates the OTP
			isValid = if (newCode.none { it == null }) {
				_sendOtpState.value.success  // Uses stored OTP success state
			} else null
		) }
	}
	
	
	/**
	 * Calculates the index of the previously focused item based on the current focused index.
	 *
	 * This function takes the current focused index as input and returns the index of the
	 * item that was previously focused. It ensures that the returned index is never negative
	 * by coercing it to be at least 0. If the current index is null, it implies no item is currently focused,
	 * and null is returned, signifying no previous focus. If current index is 0, it means that the first item is currently focused, so 0 will be returned as the previous index.
	 *
	 * @param currentIndex The index of the currently focused item, or null if no item is focused.
	 * @return The index of the previously focused item, or null if `currentIndex` is null (no current focus).
	 *         Returns 0 if the current index is 0 or 1, meaning it is at the beginning of the list.
	 *         Otherwise, it returns currentIndex -1.
	 *
	 * @sample
	 * // Example Usage:
	 * getPreviousFocusedIndex(null) // Returns null
	 * getPreviousFocusedIndex(0) // Returns 0
	 * getPreviousFocusedIndex(1) // Returns 0
	 * getPreviousFocusedIndex(5) // Returns 4
	 */
	private fun getPreviousFocusedIndex(currentIndex: Int?): Int? {
		return currentIndex?.minus(1)?.coerceAtLeast(0)  // Ensures index does not go negative
	}
	
	/**
	 * Determines the index of the next TextField that should receive focus in a sequence of input fields,
	 * typically used for code entry (e.g., verification codes).
	 *
	 * The function prioritizes the following logic:
	 * 1. If there's no currently focused field, it returns null.
	 * 2. If the currently focused field is the last field (index 3 in this case), it keeps the focus on that field.
	 * 3. Otherwise, it searches for the first empty field after the currently focused one and returns its index.
	 *    If no empty field is found, it will return the index of the last focused field.
	 *
	 * @param currentCode A list representing the current code entered, where each element can be a digit (Int) or null (empty).
	 * @param currentFocusedIndex The index of the currently focused TextField (0-indexed). Null if no field is focused.
	 * @return The index of the next TextField to focus, or null if no field should be focused.
	 *         Returns `currentFocusedIndex` if:
	 *          - `currentFocusedIndex` is `null`
	 *          - `currentFocusedIndex` is the last field (index 3)
	 *          - No empty field is found after the `currentFocusedIndex` and the `currentFocusedIndex` is not the last.
	 *         Return the first empty field index after the `currentFocusedIndex`
	 *
	 */
	private fun getNextFocusedTextFieldIndex(
		currentCode: List<Int?>,
		currentFocusedIndex: Int?
	): Int? {
		if (currentFocusedIndex == null) return null
		
		// If at the last digit, stay there
		if (currentFocusedIndex == 3) return currentFocusedIndex
		
		// Finds the first empty field after the current focused field
		return getFirstEmptyFieldIndexAfterFocusedIndex(
			code = currentCode,
			currentFocusedIndex = currentFocusedIndex
		)
	}
	
	/**
	 * Finds the index of the first empty field (represented by null) in a list of integers,
	 * starting the search after a specified focused index.
	 *
	 * @param code The list of integers (representing a code or sequence), where null indicates an empty field.
	 * @param currentFocusedIndex The index of the currently focused field. The search for an empty field
	 *                            begins after this index.
	 * @return The index of the first empty field found after the `currentFocusedIndex`.
	 *         If no empty field is found after the focused index, it returns the `currentFocusedIndex`,
	 *         indicating that the focus should remain on the current field.
	 *
	 *         For example:
	 *         - `getFirstEmptyFieldIndexAfterFocusedIndex(listOf(1, 2, null, 4, null), 1)` returns `2`
	 *         - `getFirstEmptyFieldIndexAfterFocusedIndex(listOf(1, 2, 3, 4), 1)` returns `1`
	 *         - `getFirstEmptyFieldIndexAfterFocusedIndex(listOf(1, null, 3, 4), 0)` returns `1`
	 *         - `getFirstEmptyFieldIndexAfterFocusedIndex(listOf(null, 2, 3, 4), 0)` returns `0` because it returns the current focused index since there is not a empty field after.
	 *         - `getFirstEmptyFieldIndexAfterFocusedIndex(listOf(1, 2, 3, null), 3)` returns `3`
	 */
	private fun getFirstEmptyFieldIndexAfterFocusedIndex(
		code: List<Int?>,
		currentFocusedIndex: Int
	): Int {
		code.forEachIndexed { index, number ->
			if (index <= currentFocusedIndex) return@forEachIndexed
			if (number == null) return index  // Returns the first empty field
		}
		return currentFocusedIndex  // If no empty field found, keep focus on the current field
	}
	
	private val _isOtpLoading = MutableStateFlow(false)
	val isOtpLoading = _isOtpLoading.asStateFlow()
	
	// MutableStateFlow to hold the OTP sending state
	private val _sendOtpState = MutableStateFlow(SendOtpState())
	val sendOtpState = _sendOtpState.asStateFlow()
	
	/**
	 * Sends a One-Time Password (OTP) to the specified mobile number.
	 *
	 * This function initiates a network request to send an OTP to the provided `mobileNumber`.
	 * It manages the state of the operation, including loading, success, and failure,
	 * and updates the `_sendOtpState` accordingly.  It also emits an error event if the
	 * OTP sending process fails.
	 *
	 * @param mobileNumber The mobile number to which the OTP should be sent. Must be a valid mobile number string.
	 * @throws IllegalArgumentException if the mobileNumber is empty or invalid (implementation specific validation).
	 * @see authenticationRepository.sendOtp for the underlying network operation details.
	 * @see _sendOtpState for the state management of this operation.
	 * @see _events for the error event emission.
	 * @see ErrorEvent for the type of error event emitted.
	 */
	fun sendOtp(mobileNumber: String) {
		viewModelScope.launch(Dispatchers.IO) { // Runs on IO thread for network call
			// Update state to indicate loading
			_sendOtpState.update { it.copy(loading = true) }
			authenticationRepository.sendOtp(mobileNumber = mobileNumber)
				.onSuccess { result ->
					// If OTP is successfully sent, update state with the result
					_sendOtpState.update {
						it.copy(
							loading = false,  // Stop loading
							data = result,    // Store received data
							success = true    // Mark as successful
						)
					}
				}
				.onError {
					// If there's an error, reset data and indicate failure
					_sendOtpState.update {
						it.copy(
							loading = false,  // Stop loading
							success = false,  // Mark as failed
							data = SendOtp()  // Reset data
						)
					}
					// Send error event for UI to handle (e.g., show a toast)
					_events.send(ErrorEvent.Error(it))
				}
		}
	}
	
	/**
	 * Clears the current state of the OTP sending process.
	 *
	 * This function resets the `loading` and `success` flags within the `_sendOtpState`
	 * to their initial states. Specifically:
	 *  - `loading` is set to `false`, indicating that no OTP sending operation is currently in progress.
	 *  - `success` is set to `false`, indicating that the previous OTP sending operation (if any) was not successful or has been reset.
	 *
	 * This function is typically called when:
	 *  - The user navigates away from the OTP sending screen.
	 *  - An error occurs during the OTP sending process and the state needs to be reset.
	 *  - The user initiates a new OTP sending process.
	 *
	 * By clearing the state, we ensure that the UI reflects the correct status of the OTP sending process and
	 * avoid potential inconsistencies or unexpected behavior.
	 */
	fun clearOTPState() {
		_sendOtpState.update {
			it.copy(
				loading = false,  // Ensure loading is false
				success = false   // Reset success flag
			)
		}
	}
	
	// MutableStateFlow to hold the pincode information
	private val _pincodeInfoList = MutableStateFlow<List<PincodeInfo>>(emptyList())
	val pincodeInfoList: StateFlow<List<PincodeInfo>> = _pincodeInfoList
	

	/**
	 * Retrieves a list of pincode information for a given pincode.
	 *
	 * This function fetches pincode-related details from the `authenticationRepository`.
	 *
	 * @param pincode The pincode (postal code) for which to retrieve information.
	 *   This is a `String` representing the pincode to search for.
	 *
	 * **Use:** Call this function to initiate a network request to get pincode information based on the provided `pincode`.
	 */
	fun getPincodeInfoList(pincode: String){
		viewModelScope.launch(Dispatchers.IO) { // Runs on IO thread for network call
			authenticationRepository
				.getPincodeInfo(
					pincode = pincode
				)
				.onSuccess { pincodeInfoList ->
					// if the info is fetched successfully, update the state with the result
					_pincodeInfoList.value = pincodeInfoList.data
				}
				.onError {
					// If there's an error, reset data and indicate failure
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
	
	// MutableStateFlow to hold the onboarding user's authentication details
	private val _onBoardingUserState = MutableStateFlow(OnBoardingUserSate())
	val onBoardingUserState = _onBoardingUserState.asStateFlow()
	
	/**
	 * Saves the user's selected language to the onboarding user state.
	 *
	 * @param lang The two-letter language code (e.g., "en", "es") to save.
	 */
	fun saveLanguage(lang: String){
		_onBoardingUserState.update {
			it.copy(
				user = it.user.copy(
					language = lang,
				)
			)
		}
	}
	
	/**
	 * Saves the provided mobile number to the onboarding user's state.
	 *
	 * Updates the `_onBoardingUserState` with the new mobile number.
	 *
	 * @param mobileNumber The mobile number to save.
	 * @throws IllegalArgumentException if the provided mobileNumber is invalid (if validation is added).
	 */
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

	private val _statesList = MutableStateFlow<LocationListState>(LocationListState())
	val statesList: StateFlow<LocationListState> = _statesList

	fun getStates(){
		viewModelScope.launch(Dispatchers.IO) { // Runs on IO thread for network call
			_statesList.update { it.copy(loading = true) }
			authenticationRepository
				.getStates()
				.onSuccess { states ->
					// if the info is fetched successfully, update the state with the result
					_statesList.update {
						it.copy(
							loading = false,
							success = true,
							data = states
						)
					}
				}
				.onError {
					// If there's an error, reset data and indicate failure
					_statesList.update {
						it.copy(
							loading = false,
							success = false,
							data = emptyList()
						)
					}
				}
		}
	}

	private val _districtList = MutableStateFlow<LocationListState>(LocationListState())
	val districtList: StateFlow<LocationListState> = _districtList

	fun getDistricts(state: String){
		viewModelScope.launch(Dispatchers.IO) { // Runs on IO thread for network call
			_districtList.update { it.copy(loading = true) }
			authenticationRepository
				.getDistricts(state = state)
				.onSuccess { districts ->
					// if the info is fetched successfully, update the state with the result
					_districtList.update {
						it.copy(
							loading = false,
							success = true,
							data = districts
						)
					}
				}
				.onError {
					// If there's an error, reset data and indicate failure
					_districtList.update {
						it.copy(
							loading = false,
							success = false,
							data = emptyList()
						)
					}
				}
		}
	}

	private val _taluksList = MutableStateFlow<LocationListState>(LocationListState())
	val taluksList: StateFlow<LocationListState> = _taluksList

	fun getTaluks(state: String, district: String){
		viewModelScope.launch(Dispatchers.IO) { // Runs on IO thread for network call
			_taluksList.update { it.copy(loading = true) }
			authenticationRepository
				.getTaluks(state = state, district = district)
				.onSuccess { taluks ->
					// if the info is fetched successfully, update the state with the result
					_taluksList.update {
						it.copy(
							loading = false,
							success = true,
							data = taluks
						)
					}
				}
				.onError {
					// If there's an error, reset data and indicate failure
					_taluksList.update {
						it.copy(
							loading = false,
							success = false,
							data = emptyList()
						)
					}
				}
		}
	}

	private val _villagesList = MutableStateFlow<LocationListState>(LocationListState())
	val villagesList: StateFlow<LocationListState> = _villagesList

	fun getVillages(state: String, district: String, taluk: String){
		viewModelScope.launch(Dispatchers.IO) { // Runs on IO thread for network call
			_villagesList.update { it.copy(loading = true) }
			authenticationRepository
				.getVillages(state = state, district = district, taluk = taluk)
				.onSuccess { villages ->
					// if the info is fetched successfully, update the state with the result
					_villagesList.update {
						it.copy(
							loading = false,
							success = true,
							data = villages
						)
					}
				}
				.onError {
					// If there's an error, reset data and indicate failure
					_villagesList.update {
						it.copy(
							loading = false,
							success = false,
							data = emptyList()
						)
					}
				}
		}
	}

	private val _pincodeState = MutableStateFlow<LocationListState>(LocationListState())
	val pincodeState: StateFlow<LocationListState> = _pincodeState

	fun getPincode(state: String, district: String, taluk: String, village: String){
		viewModelScope.launch(Dispatchers.IO) { // Runs on IO thread for network call
			authenticationRepository
				.getPincode(state = state, district = district, taluk = taluk, village = village)
				.onSuccess { pincode ->
					// if the info is fetched successfully, update the state with the result
					_pincodeState.update {
						it.copy(
							loading = false,
							success = false,
							data = listOf(pincode)
						)
					}
				}
				.onError {
					// If there's an error, reset data and indicate failure
					_pincodeState.update {
						it.copy(
							loading = false,
							success = false,
							data = emptyList()
						)
					}
				}
		}
	}

	/**
	 * Saves the user's authentication details, including name, selected crop, pincode, and village.
	 *
	 * This function updates the `_onBoardingUserState` with the provided user information. It also
	 * retrieves the district and taluk from the `_pincodeInfoList` based on the given village.
	 * If the village is not found in the `_pincodeInfoList`, it defaults to using the district and taluk
	 * information from the first entry in the list.
	 *
	 * @param name The user's name.
	 * @param selectedCrop The crop selected by the user.
	 * @param pincode The pincode associated with the user's location.
	 * @param village The village where the user is located.
	 */
	fun saveQ1details(
		name: String,
		state: String,
		district: String,
		taluk: String,
		village: String,
	) {
		// Update the onboarding user state with the new details
		_onBoardingUserState.update {
			it.copy(
				user = it.user.copy(
					name = name,
					state = state,
					taluk = taluk,
					district = district,
					village = village,
					pincode = pincodeState.value.data[0],
				)
			)
		}
	}

	fun saveQ2Details(
		cropList: List<String>
	){
		// Update the onboarding user state with the new details
		_onBoardingUserState.update {
			it.copy(
				user = it.user.copy(
					crops = cropList
				)
			)
		}
	}
	
	// MutableStateFlow to hold the authentication state
	private val _authenticationState = MutableStateFlow(AuthenticationState())
	val authenticationState = _authenticationState.asStateFlow()
	
	/**
	 * Checks if a user is an existing user by attempting to log them in with the provided OTP.
	 *
	 * This function performs the following steps:
	 * 1. Sets the authentication state to loading.
	 * 2. Retrieves the FCM token and device ID.
	 * 3. Attempts to log in the user using the provided mobile number, OTP, and device ID.
	 * 4. If the login is successful:
	 *    - Updates the on-boarding user state with the device ID.
	 *    - If the user is already registered (status != 404), it proceeds with the loginUser process.
	 *    - If the user is not registered (status == 404), it updates the authentication state to indicate
	 *      that the user is not registered, sets the state with the status from the response and loading state to false.
	 * 5. If the login fails:
	 *    - Updates the authentication state to indicate failure and sets the loading state to false.
	 *    - Sends an error event with the details of the failure.
	 *
	 * @param context The application context.
	 * @param otp The One-Time Password (OTP) entered by the user.
	 */
	fun checkUser(
		context: Context,
		otp: String
	) {
		viewModelScope.launch(Dispatchers.IO) {
			// Update the state to indicate loading
			_authenticationState.update { it.copy(loading = true) }
			// Retrieve FCM token and device ID
			val fcmToken = ChatHelper.getFcmToken()
			val deviceId = ChatHelper.getAndroidId(context)
			
			_onBoardingUserState.value.user.let { loginUser ->
				authenticationRepository
					.checkUser(
						mobileNumber = loginUser.mobileNumber,
						otp = otp.toString(),
						deviceId = deviceId
//						deviceId = "redmi_6Pro"
					)
					.onSuccess { auth ->
						// if the check is done successfully, updates the states
						//save the device id
						Log.d("checkUser", "auth: $auth")
						_onBoardingUserState.update {
							it.copy(
								user = it.user.copy(
									deviceId = deviceId,
								)
							)
						}
						
						if (auth.status != 404) { //if the user is already registered
							
							loginUser(
								auth = auth,
								fcmToken = fcmToken
							)
						}else{
							_authenticationState.update {// if the user is not registered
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
						// If there's an error, reset data and indicate failure
						_authenticationState.update {
							it.copy(
								loading = false,
								success = false
							)
						}
						_events.send(ErrorEvent.Error(it))
						Log.d("checkUser", "error: $it")
					}
			}
		}
	}
	
	/**
	 * Logs in the user by performing a series of actions after successful authentication.
	 *
	 * This function handles the post-authentication steps, including saving tokens,
	 * updating the authentication state, fetching data, and interacting with external services
	 * like Mixpanel.
	 *
	 * @param auth The `Auth` object containing authentication and user data.
	 *             It is expected that `auth.accessToken`, `auth.refreshToken`, `auth.buyer.crops`,
	 *             `auth.buyer.village`, `auth.buyer.pincode`, `auth.buyer.id`, `auth.buyer.name`,
	 *             `auth.buyer.mobileNumber`, `auth.buyer.language`, and `auth.status` are not null.
	 * @param fcmToken The FCM (Firebase Cloud Messaging) token for push notifications.
	 */
	private fun loginUser(auth: Auth, fcmToken: String) {
		viewModelScope.launch(Dispatchers.IO) {
		//save the access tokens
			withContext(Dispatchers.IO) {
				
				tokenManager.saveAccessTokens(
					accessToken = auth.accessToken!!,
					refreshToken = auth.refreshToken!!
				)
				tokenManager.saveFcmToken(fcmToken)
				}
			//save the crop selected by the buyer
			cropTypeManager.saveCropType(auth.buyer.crops)
			//
			getCoordinates("${auth.buyer.village!!}, ${auth.buyer.pincode}")
//			priceRepository.getDailyPrice()
			_authenticationState.update {
				it.copy(
					auth = auth,
				)
			}
			updateFcmToken(buyerId = auth.buyer.id!!, fcmToken = fcmToken)
			saveUser()
			auth.buyer.let { buyer ->
				analytics.auth.identifyUser(buyer)
			}
			_authenticationState.update {
				it.copy(
					loading = false,
					success = true,
					state = auth.status
				)
			}
		}
	}
	
	/**
	 * Signs up a new user.
	 *
	 * This function handles the user sign-up process, including:
	 * - Retrieving the FCM token.
	 * - Submitting user details to the repository.
	 * - Saving tokens and user data on successful sign-up.
	 * - Updating the authentication state.
	 * - Tracking events in Mixpanel.
	 * - Handling errors and sending error events.
	 *
	 * The process runs on the IO dispatcher.
	 *
	 * @see ChatHelper.getFcmToken
	 * @see authenticationRepository.signUpUser
	 * @see tokenManager.saveAccessTokens
	 * @see tokenManager.saveFcmToken
	 * @see cropTypeManager.saveCropType
	 * @see getCoordinates
	 * @see saveUser
	 * @see _authenticationState
	 * @see _onBoardingUserState
	 * @see mixpanel
	 * @see _events
	 */
	fun signUpUser() {
		viewModelScope.launch(Dispatchers.IO) {
			// Update the state to indicate loading
			_authenticationState.update { it.copy(loading = true) }
			// Retrieve FCM token and device ID
			val fcmToken = ChatHelper.getFcmToken()
			_onBoardingUserState.value.user.let { onBoardingUser ->
				// get the coordinates according to the village
				getCoordinates("${onBoardingUser.village}, ${onBoardingUser.pincode}")
				authenticationRepository
					.signUpUser(
						deviceId = onBoardingUser.deviceId,
//						deviceId = "redmi_6Pro",
						fcmToken = fcmToken,
						mobileNumber = onBoardingUser.mobileNumber,
						name = onBoardingUser.name,
						language = onBoardingUser.language,
						identity = "BUYER",
						village = onBoardingUser.village,
						district = onBoardingUser.district,
						taluk = onBoardingUser.taluk,
						pincode = onBoardingUser.pincode,
						crops = onBoardingUser.crops,
						coordinates = _onBoardingUserState.value.user.coordinates
					)
					.onSuccess { auth ->
						// if the sign up is done successfully, updates the states
						
						//save the access tokens
						tokenManager.saveAccessTokens(
							accessToken = auth.accessToken!!,
							refreshToken = auth.refreshToken!!
						)
						// save the fcm token
						tokenManager.saveFcmToken(
							fcmToken = fcmToken
						)
						//save the crop selected by the buyer
						cropTypeManager.saveCropType(auth.buyer.crops)
						
						_authenticationState.update {
							it.copy(
								auth = auth,
							)
						}
						// save the user in the local database
						saveUser()
						
						authenticationRepository
							.updateCoordinates(
								coordinates = _onBoardingUserState.value.user.coordinates,
								id = auth.buyer.id!!
							)

						auth.buyer.let { buyer ->
							analytics.auth.identifyUser(buyer)
						}
						analytics.auth.registerForNotification(fcmToken)
						/* update the loading and success state. This is updated at the last so that
						the ui changes only after the whole process is done.
						 */
						_authenticationState.update {
							it.copy(
								loading = false,
								success = true
							)
						}
					}
					.onError {
						// If there's an error, reset data and indicate failure
						_authenticationState.update {
							it.copy(
								loading = false,
								success = false
							)
						}
						analytics.auth.registrationStatus(false, it.message)
						_events.send(ErrorEvent.Error(it))
					}
			}
		}
	}
	
	/**
	 * Retrieves and saves the coordinates for a given village.
	 *
	 * This function uses the [authenticationRepository] to fetch the coordinates
	 * associated with the provided [village] name. Upon successful retrieval, it saves
	 * the latitude and longitude using the [coordinateManager]. If an error occurs
	 * during the process, it emits an error event via [_events] and tracks the error
	 * with Mixpanel for analytics.
	 *
	 * @param village The name of the village for which to retrieve coordinates.
	 *
	 * @throws Exception if there's an error during network request, coordinate saving,
	 * or any other step in the process. The exception details will be included
	 * in the [ErrorEvent] and the Mixpanel event.
	 *
	 * @see authenticationRepository.getCoordinates
	 * @see coordinateManager.saveCoordinates
	 * @see ErrorEvent.Error
	 * @see mixpan-error.track
	 */
	private fun getCoordinates(village: String) {
		viewModelScope.launch(Dispatchers.IO) {
			authenticationRepository
				.getCoordinates(village)
				.onSuccess {coordinate ->
					// if the coordinates are fetched successfully, save them
					coordinateManager.saveCoordinates(
						latitude = coordinate.latitude,
						longitude = coordinate.longitude
					)
					_onBoardingUserState.update {
						it.copy(
							user = it.user.copy(
								coordinates = coordinate,
							)
						)
					}
				}
				.onError {
					// If there's an error, reset data and indicate failure
					_events.send(ErrorEvent.Error(it))
					analytics.auth.registrationStatus(false, it.message)
				}
		}
	}
	
	/**
	 * Updates the Firebase Cloud Messaging (FCM) token associated with a specific buyer.
	 *
	 * This function sends a request to the authentication repository to update the FCM token
	 * for the given buyer ID. This is done at the time of login to update the fcm token
	 *
	 * @param buyerId The unique identifier of the buyer whose FCM token needs to be updated.
	 * @param fcmToken The new FCM token to be associated with the buyer.
	 *
	 * @throws Exception if there's any error during the update operation.  This could be due to network issues,
	 *         invalid data, or server errors. The underlying `authenticationRepository.updateFcmToken`
	 *         call will handle throwing the specific exception.
	 */
	private suspend fun updateFcmToken(buyerId: String, fcmToken: String){
		authenticationRepository
			.updateFcmToken(
				buyerId = buyerId,
				fcmToken = fcmToken
			)
		analytics.auth.registerForNotification(fcmToken)
	}
	
	/**
	 * Saves the user's information to the local database for future use.
	 * This is done for both login and sign up scenarios.
	 */
	private fun saveUser(){
		viewModelScope.launch(Dispatchers.IO) {
			authenticationRepository.saveUser(
				buyer = _authenticationState.value.auth.buyer
			)
		}
	}
}