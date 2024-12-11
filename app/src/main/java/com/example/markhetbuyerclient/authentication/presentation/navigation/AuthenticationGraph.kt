package com.example.markhetbuyerclient.authentication.presentation.navigation

import android.util.Log
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.example.markhetbuyerclient.authentication.presentation.AuthDetailsScreen
import com.example.markhetbuyerclient.authentication.presentation.LanguageScreen
import com.example.markhetbuyerclient.authentication.presentation.MobileNumScreen
import com.example.markhetbuyerclient.authentication.presentation.OtpScreen
import com.example.markhetbuyerclient.authentication.presentation.viewModel.AuthenticationViewModel
import com.example.markhetbuyerclient.core.presentation.navigation.AuthenticationGraph
import com.example.markhetbuyerclient.core.presentation.navigation.AppNavGraph
import com.example.markhetbuyerclient.core.presentation.navigation.sharedViewModel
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
				sendOtpState = sendOtpState
			)
		}
		
		composable<OtpScreen> {entry ->
			val authenticationViewModel: AuthenticationViewModel = entry.sharedViewModel<AuthenticationViewModel>(navController)
			val authenticationState by authenticationViewModel.authenticationState.collectAsState()
			val sendOtpState by authenticationViewModel.sendOtpState.collectAsState()
			OtpScreen(
				onVerifyClick = { context, otpCode ->
					authenticationViewModel.checkUser(
						context = context,
						otp = otpCode
					)
				},
				onLoginSuccess = {
					Log.d(TAG, "login process")
					navController.navigate(AppNavGraph)
				},
				onVerifyOtpSuccess = {
					Log.d(TAG, "signup process")
					navController.navigate(AuthDetailsScreen)
				},
				sendOtpState = sendOtpState,
				authenticationState = authenticationState,
			)
		}
		
		composable<AuthDetailsScreen> { entry ->
			val authenticationViewModel: AuthenticationViewModel = entry.sharedViewModel<AuthenticationViewModel>(navController)
			val authState by authenticationViewModel.authenticationState.collectAsState()
			val getStreamTokenState by authenticationViewModel.getStreamTokenState.collectAsState()
			AuthDetailsScreen(
				onNextClick = { name, pincode, selectedCrop ->
					authenticationViewModel.saveAuthDetails(
						name = name,
						selectedCrop = selectedCrop,
						pincode = pincode,
					)
//					when (authActionType) {
//						AuthActionType.LOGIN -> {
//							authenticationViewModel.onAction(AuthenticationAction.Login)
//						}
//						AuthActionType.SIGN_UP -> {
//							authenticationViewModel.onAction(AuthenticationAction.SignUp)
//						}
//					}
					authenticationViewModel.signUpUser()
				},
				onSuccess = {
					navController.navigate(AppNavGraph)
				},
				authState = authState,
				getStreamTokenState = getStreamTokenState
			)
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

enum class AuthActionType{
	LOGIN,
	SIGN_UP
}