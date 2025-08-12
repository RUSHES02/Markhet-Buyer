package enp.oneroot.marketplace.authentication.presentation.navigation

import android.widget.Toast
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import enp.oneroot.marketplace.R
import enp.oneroot.marketplace.authentication.presentation.AuthDetailsScreen
import enp.oneroot.marketplace.authentication.presentation.LanguageScreen
import enp.oneroot.marketplace.authentication.presentation.MobileNumScreen
import enp.oneroot.marketplace.authentication.presentation.OtpScreen
import enp.oneroot.marketplace.authentication.presentation.WrongUser
import enp.oneroot.marketplace.authentication.presentation.viewModel.AuthenticationViewModel
import enp.oneroot.marketplace.authentication.presentation.viewModel.OtpAction
import enp.oneroot.marketplace.core.domain.util.ErrorEvent
import enp.oneroot.marketplace.core.presentation.navigation.AuthenticationGraph
import enp.oneroot.marketplace.core.presentation.navigation.AppNavGraph
import enp.oneroot.marketplace.core.presentation.navigation.sharedViewModel
import enp.oneroot.marketplace.core.presentation.utils.ObserveAsEvents
import kotlinx.serialization.Serializable

/**
 * @author Abhijaan Ganguly
 * Nav graph to navigate between the authentication screens
 */
fun NavGraphBuilder.authenticationGraph(
	navController: NavHostController,
)  {
	navigation<AuthenticationGraph>(
		startDestination = LanguageScreen,
	){
		
		//Navigation route for language selection screen
		composable<LanguageScreen> { entry ->
			val authenticationViewModel: AuthenticationViewModel = entry.sharedViewModel<AuthenticationViewModel>(navController)
			LanguageScreen(
				onNextClick = { language ->
					// Save the selected language to the ViewModel
					authenticationViewModel.saveLanguage(
						lang = language
					)
					// Navigate to the mobile number screen
					navController.navigate(MobileNumScreen)
				},
			)
		}
		
		//Navigation route for mobile number screen
		composable<MobileNumScreen> { entry ->
			val authenticationViewModel: AuthenticationViewModel = entry.sharedViewModel<AuthenticationViewModel>(navController)
			// Collect authentication-related state values
			val sendOtpState by authenticationViewModel.sendOtpState.collectAsState()
			// Collect authentication-related state values
			val authenticationState by authenticationViewModel.authenticationState.collectAsState()
//			val state by authenticationViewModel.state.collectAsStateWithLifecycle()
			val otpLoading = authenticationViewModel.isOtpLoading.collectAsState().value
			val mobileNumber = authenticationViewModel.onBoardingUserState.collectAsState().value.user.mobileNumber
			//list of 4 focus requester for 4 digits of the otp
			MobileNumScreen(
                onSendOtp = { mobileNumber ->
                    // Send OTP to the provided mobile number
                    authenticationViewModel.sendOtp(mobileNumber)
                    // Save the mobile number to the ViewModel
                    authenticationViewModel.saveMobileNumber(mobileNumber)
                },
                onSuccess = {
                    // Navigate to the OTP screen
                    navController.navigate(OtpScreen)
                },
                onBackClick = {
                    // Navigate back to the previous screen
                    navController.popBackStack()
                },
				onVerifyClick = { context, otpCode ->
					// Verify the OTP code using the AuthenticationViewModel
					authenticationViewModel.checkUser(
						context = context,
						otp = otpCode
					)
				},
                sendOtpState = sendOtpState,
                onResendOtp = { ->
                    // Resend OTP if needed
                    authenticationViewModel.sendOtp(mobileNumber)
                    // Save the mobile number to the ViewModel
                    authenticationViewModel.saveMobileNumber(mobileNumber)
                },
                onLoginSuccess = {
                    // Navigate to the app navigation graph if the user already exists
                    navController.navigate(AppNavGraph)
                },
                onVerifyOtpSuccess = {
                    // Navigate to the authentication details screen for new users
                    navController.navigate(AuthDetailsScreen)
                },
                onWrongUser = {
                    // Navigate to the wrong user screen for farmers
                    navController.navigate(WrongUser)
                },
                authenticationState = authenticationState,
                clearOtpState = authenticationViewModel::clearOTPState,
                otpLoadingState = otpLoading,
            )
		}
		
		// Navigation route for OTP screen
		composable<OtpScreen> {entry ->
			val context = LocalContext.current
			val authenticationViewModel: AuthenticationViewModel = entry.sharedViewModel<AuthenticationViewModel>(navController)
			// Collect authentication-related state values
			val authenticationState by authenticationViewModel.authenticationState.collectAsState()
			val sendOtpState by authenticationViewModel.sendOtpState.collectAsState()
			val state by authenticationViewModel.state.collectAsStateWithLifecycle()
			val otpLoading = authenticationViewModel.isOtpLoading.collectAsState().value
			//list of 4 focus requester for 4 digits of the otp
			val focusRequesters = remember { List(4) { FocusRequester() } }
			val focusManager = LocalFocusManager.current
			val keyboardManager = LocalSoftwareKeyboardController.current
			// Retrieve mobile number from ViewModel's state
			val mobileNumber = authenticationViewModel.onBoardingUserState.collectAsState().value.user.mobileNumber
			// display error toast if the otp is invalid
			ObserveAsEvents(events = authenticationViewModel.events) {event ->
				when (event) {
					is ErrorEvent.Error -> {
						Toast.makeText(
							context,
							context.getString(R.string.invalid_otp),
							Toast.LENGTH_LONG
						).show()
					}
				}
			}
			// Automatically move focus to the next OTP input field
			LaunchedEffect(state.focusedIndex) {
				state.focusedIndex?.let { index ->
					focusRequesters.getOrNull(index)?.requestFocus()
				}
			}
			// Check if all OTP fields are filled, then hide the keyboard and remove focus
			LaunchedEffect(state.code, keyboardManager) {
				val allNumbersEntered = state.code.none { it == null }
				if(allNumbersEntered) {
					focusRequesters.forEach {
						it.freeFocus()
					}
					focusManager.clearFocus()
					keyboardManager?.hide()
				}
			}
			// Call the composable function to render the OTP screen UI
			OtpScreen(
				onVerifyClick = { context, otpCode ->
					// Verify the OTP code using the AuthenticationViewModel
					authenticationViewModel.checkUser(
						context = context,
						otp = otpCode
					)
				},
				mobileNumber = mobileNumber,
				onResendOtp = {  ->
					// Resend OTP if needed
					authenticationViewModel.sendOtp(mobileNumber)
					// Save the mobile number to the ViewModel
					authenticationViewModel.saveMobileNumber(mobileNumber)
				},
				onLoginSuccess = {
					// Navigate to the app navigation graph if the user already exists
					navController.navigate(AppNavGraph)
				},
				onVerifyOtpSuccess = {
					// Navigate to the authentication details screen for new users
					navController.navigate(AuthDetailsScreen)
				},
				onWrongUser = {
					// Navigate to the wrong user screen for farmers
					navController.navigate(WrongUser)
				},
				sendOtpState = sendOtpState,
				authenticationState = authenticationState,
				state = state,
				focusRequesters = focusRequesters,
				onBack = {
					// Navigate back to the previous screen
					navController.popBackStack()
				},
				onAction = { action ->
					// Handle OTP actions
					when(action) {
						is OtpAction.OnEnterNumber -> {
							if(action.number != null) {
								focusRequesters[action.index].freeFocus()
							}
						}
						else -> Unit
					}
					authenticationViewModel.onAction(action)
				},
				clearOtpState = authenticationViewModel::clearOTPState,
				otpLoadingState = otpLoading,
			)
		}
		
		//Navigation route for auth details screen
		composable<AuthDetailsScreen> { entry ->
			val authenticationViewModel: AuthenticationViewModel = entry.sharedViewModel<AuthenticationViewModel>(navController)
			// Collect authentication-related state values
			val authState by authenticationViewModel.authenticationState.collectAsState()
			val filteredVillages by authenticationViewModel.pincodeInfoList.collectAsState()
			AuthDetailsScreen(
				onNextClick = { name, pincode, selectedCrop, village ->
					// Save authentication details to the ViewModel
					authenticationViewModel.saveAuthDetails(
						name = name,
						selectedCrop = selectedCrop,
						pincode = pincode,
						village = village
					)
					// Sign up the new user
					authenticationViewModel.signUpUser()
				},
				onSuccess = {
					// Navigate to the app navigation graph
					navController.navigate(AppNavGraph)
				},
				authState = authState,
				getPincodeInfo = {
					// Fetch pincode information using the AuthenticationViewModel
					authenticationViewModel.getPincodeInfoList(it)
				},
				villageList = filteredVillages,
			)
		}
		
		//Navigation route for wrong user screen
		composable<WrongUser>{
			WrongUser()
		}
	}
}

// Serializable routes for navigation
@Serializable
object MobileNumScreen

@Serializable
object AuthDetailsScreen

@Serializable
object OtpScreen

@Serializable
object LanguageScreen

@Serializable
object WrongUser