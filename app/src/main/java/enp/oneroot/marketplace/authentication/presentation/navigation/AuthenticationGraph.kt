package enp.oneroot.marketplace.authentication.presentation.navigation

import android.util.Log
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
import enp.oneroot.marketplace.authentication.presentation.AuthBgScreen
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

fun NavGraphBuilder.authenticationGraph(
	navController: NavHostController,
)  {
	navigation<AuthenticationGraph>(
		startDestination = LanguageScreen,
	){
		val TAG = "AuthGraph"
		
		composable<LanguageScreen> { entry ->
			val authenticationViewModel: AuthenticationViewModel = entry.sharedViewModel<AuthenticationViewModel>(navController)
			LanguageScreen(
				onNextClick = { language ->
					authenticationViewModel.saveLanguage(
						lang = language
					)
					navController.navigate(MobileNumScreen)
				},
			)
		}
		
		composable<MobileNumScreen> { entry ->
			val authenticationViewModel: AuthenticationViewModel = entry.sharedViewModel<AuthenticationViewModel>(navController)
			val sendOtpState by authenticationViewModel.sendOtpState.collectAsState()
			MobileNumScreen(
				onSendOtp = { mobileNumber ->
					authenticationViewModel.sendOtp(mobileNumber)
					authenticationViewModel.saveMobileNumber(mobileNumber)
				},
				onSuccess = {
					navController.navigate(OtpScreen)
				},
				onBackClick = {
					navController.popBackStack()
				},
				sendOtpState = sendOtpState
			)
		}
		
		composable<OtpScreen> {entry ->
			val context = LocalContext.current
			val authenticationViewModel: AuthenticationViewModel = entry.sharedViewModel<AuthenticationViewModel>(navController)
			val authenticationState by authenticationViewModel.authenticationState.collectAsState()
			val sendOtpState by authenticationViewModel.sendOtpState.collectAsState()
			val state by authenticationViewModel.state.collectAsStateWithLifecycle()
			val focusRequesters = remember {
				List(4) { FocusRequester() }
			}
			val focusManager = LocalFocusManager.current
			val keyboardManager = LocalSoftwareKeyboardController.current
			val mobileNumber = authenticationViewModel.onBoardingUserState.collectAsState().value.user.mobileNumber
			val otpLoading = authenticationViewModel.isOtpLoading.collectAsState().value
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
			LaunchedEffect(state.focusedIndex) {
				state.focusedIndex?.let { index ->
					focusRequesters.getOrNull(index)?.requestFocus()
				}
			}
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
			OtpScreen(
				onVerifyClick = { context, otpCode ->
					authenticationViewModel.checkUser(
						context = context,
						otp = otpCode
					)
				},
				mobileNumber = mobileNumber,
				onResendOtp = {  ->
					authenticationViewModel.sendOtp(mobileNumber)
					authenticationViewModel.saveMobileNumber(mobileNumber)
				},
				onLoginSuccess = {
					Log.d(TAG, "login process")
					navController.navigate(AppNavGraph)
				},
				onVerifyOtpSuccess = {
					Log.d(TAG, "signup process")
					navController.navigate(AuthDetailsScreen)
				},
				onWrongUser = {
					Log.d(TAG, "signup process")
					navController.navigate(WrongUser)
				},
				sendOtpState = sendOtpState,
				authenticationState = authenticationState,
				state = state,
				focusRequesters = focusRequesters,
				onBack = {
					navController.popBackStack()
				},
				onAction = { action ->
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
				setLoading = {
					authenticationViewModel.setLoaderVisibility(it)
				}
			)
		}
		
		composable<AuthDetailsScreen> { entry ->
			val authenticationViewModel: AuthenticationViewModel = entry.sharedViewModel<AuthenticationViewModel>(navController)
			val authState by authenticationViewModel.authenticationState.collectAsState()
			val filteredVillages by authenticationViewModel.pincodeInfoList.collectAsState()
			AuthDetailsScreen(
				onNextClick = { name, pincode, selectedCrop, village ->
					authenticationViewModel.saveAuthDetails(
						name = name,
						selectedCrop = selectedCrop,
						pincode = pincode,
						village = village
					)
					authenticationViewModel.signUpUser()
				},
				onSuccess = {
					navController.navigate(AppNavGraph)
				},
				authState = authState,
				getPincodeInfo = {
					authenticationViewModel.getPincodeInfoList(it)
				},
				villageList = filteredVillages,
			)
		}
		
		composable<WrongUser>{
			WrongUser()
		}
	}
}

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

enum class AuthActionType{
	LOGIN,
	SIGN_UP
}