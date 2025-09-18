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
import enp.oneroot.marketplace.core.domain.CropTypes
import enp.oneroot.marketplace.core.domain.util.ErrorEvent
import enp.oneroot.marketplace.core.domain.util.onError
import enp.oneroot.marketplace.core.domain.util.onSuccess
import enp.oneroot.marketplace.core.presentation.utils.ChatHelper
import enp.oneroot.marketplace.core.presentation.utils.getCropName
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
import java.io.File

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
        profileImage: File? = null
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
                    profileImage = profileImage
                )
            )
        }
        Log.d("AuthenticationViewModel", "saveQ1details: ${pincodeState.value.data[0]}")
    }

    fun saveQ2Details(
        cropList: List<CropTypes>
    ){
        // Update the onboarding user state with the new details
        _onBoardingUserState.update {
            it.copy(
                user = it.user.copy(
                    crops = cropList
                )
            )
        }
        signUpUser()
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
                        Log.d("checkUser", "vm success: $auth")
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
                    .onError { error ->
                        Log.d("checkUser", "vm error: $error")
//						_events.send(ErrorEvent.Error(error))
                        // If there's an error, reset data and indicate failure
                        _authenticationState.update {
                            it.copy(
                                loading = false,
                                success = false,
                                error = error.message
                            )
                        }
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
            cropTypeManager.saveCropType(auth.buyer.crops[0])
            //
            getCoordinates("${auth.buyer.taluk!!}, ${auth.buyer.village}, ${auth.buyer.pincode}")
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
                getCoordinates("${onBoardingUser.taluk}, ${onBoardingUser.village}, ${onBoardingUser.pincode}")
                authenticationRepository
                    .signUpUser(
//						deviceId = onBoardingUser.deviceId,
                        deviceId = "redmi_6Pro",
                        fcmToken = fcmToken,
                        mobileNumber = onBoardingUser.mobileNumber,
                        name = onBoardingUser.name,
                        language = onBoardingUser.language,
                        identity = "BUYER",
                        village = onBoardingUser.village,
                        district = onBoardingUser.district,
                        taluk = onBoardingUser.taluk,
                        pincode = onBoardingUser.pincode,
                        crops = onBoardingUser.crops.map { it -> getCropName(it) },
                        coordinates = _onBoardingUserState.value.user.coordinates,
                        state = onBoardingUser.state,
                        profileImage = null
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
                        cropTypeManager.saveCropType(auth.buyer.crops[0])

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