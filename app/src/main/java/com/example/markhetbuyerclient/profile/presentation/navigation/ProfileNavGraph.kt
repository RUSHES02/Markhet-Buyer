package com.example.markhetbuyerclient.profile.presentation.navigation

import android.util.Log
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.example.markhetbuyerclient.core.presentation.navigation.AuthenticationGraph
import com.example.markhetbuyerclient.core.presentation.navigation.sharedViewModel
import com.example.markhetbuyerclient.mainContainer.presentation.navigation.MainContainer
import com.example.markhetbuyerclient.mainContainer.presentation.navigation.ProfileNavGraph
import com.example.markhetbuyerclient.profile.presentation.ProfileScreen
import com.example.markhetbuyerclient.profile.presentation.viewModel.ProfileViewModel
import kotlinx.serialization.Serializable

fun NavGraphBuilder.profileNavGraph(
	navController: NavHostController,
	toBookings: () -> Unit,
	parentNavHost: NavHostController,
){
	navigation<ProfileNavGraph>(
		startDestination = ProfileScreen
	){
		composable<ProfileScreen> { entry ->
			val context = LocalContext.current
			val profileViewModel: ProfileViewModel = entry.sharedViewModel<ProfileViewModel>(navController)
			val languageState = profileViewModel.updateLanguage.collectAsState()
			val buyerDetails = profileViewModel.buyerFlow.collectAsState().value
			val logoutState = profileViewModel.logoutState.collectAsState().value
			val dailyPriceState = profileViewModel.getDailyPrice.collectAsState().value
			val updateDetailState = profileViewModel.updatePrice.collectAsState().value
			LaunchedEffect(logoutState) {
				if (logoutState.success){
					parentNavHost.navigate(AuthenticationGraph){
						popUpTo(MainContainer){
							inclusive = true
						}
					}
				}
			}
			
			ProfileScreen(
				toBookings = {
					toBookings()
				},
				cropType = profileViewModel.cropType,
				dailyPriceState = dailyPriceState,
				updatePrice = { variety, price ->
					profileViewModel.updatePrice(price = price, variety = variety)
				},
				updatedPriceState = updateDetailState,
				updateLanguage = profileViewModel::updateLanguage,
				languageState = languageState.value,
				buyerDetails = buyerDetails,
				logout = {
					profileViewModel.logout(context)
				},
				getBuyerDetails = profileViewModel::getBuyerDetails
			)
		}
	}
}

@Serializable
object ProfileScreen