package enp.oneroot.marketplace.authentication.presentation.navigation

import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import enp.oneroot.marketplace.authentication.presentation.AuthDetailsScreen
import enp.oneroot.marketplace.authentication.presentation.LanguageScreen
import enp.oneroot.marketplace.authentication.presentation.MobileNumScreen
import enp.oneroot.marketplace.authentication.presentation.WrongUser
import enp.oneroot.marketplace.authentication.presentation.viewModel.AuthenticationViewModel
import enp.oneroot.marketplace.core.presentation.navigation.AuthenticationGraph
import enp.oneroot.marketplace.core.presentation.navigation.AppNavGraph
import enp.oneroot.marketplace.core.presentation.navigation.sharedViewModel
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
                    navController.navigate(AppNavGraph)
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

		//Navigation route for auth details screen
        composable<AuthDetailsScreen> { entry ->
            val authenticationViewModel: AuthenticationViewModel = entry.sharedViewModel<AuthenticationViewModel>(navController)
            // Collect authentication-related state values
            val authState by authenticationViewModel.authenticationState.collectAsState()
            val filteredVillages by authenticationViewModel.pincodeInfoList.collectAsState()
            val stateListState by authenticationViewModel.statesList.collectAsState()
            val districtListState by authenticationViewModel.districtList.collectAsState()
            val talukListState by authenticationViewModel.taluksList.collectAsState()
            val villageListState by authenticationViewModel.villagesList.collectAsState()

            AuthDetailsScreen(
                saveQ1Details = { name, state, district, taluk, village, profileImage ->
                    // Save authentication details to the ViewModel
                    authenticationViewModel.saveQ1details(
                        name = name,
                        state = state,
                        district = district,
                        taluk = taluk,
                        village = village,
                        profileImage = profileImage
                    )
                },
                onRegister = { crops ->
                    authenticationViewModel.saveQ2Details(crops)
                },
                onSuccess = {
                    // Navigate to the app navigation graph
                    navController.navigate(AppNavGraph)
                },
                authState = authState,
                villageList = filteredVillages,
                getStates = {
                    authenticationViewModel.getStates()
                },
                stateListState = stateListState,
                getDistricts = { state ->
                    authenticationViewModel.getDistricts(state)
                },
                districtListState = districtListState,
                getTaluks = { state, district ->
                    authenticationViewModel.getTaluks(state, district)
                },
                talukListState = talukListState,
                getVillages = { state, district, taluk ->
                    authenticationViewModel.getVillages(state, district, taluk)
                },
                getPincode = { state, district, taluk, village ->
//                    authenticationViewModel.getPincode(state, district, taluk, village)
                },
                villageListState = villageListState,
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