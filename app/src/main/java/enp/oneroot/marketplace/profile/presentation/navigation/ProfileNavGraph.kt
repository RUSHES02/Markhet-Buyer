package enp.oneroot.marketplace.profile.presentation.navigation

import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import enp.oneroot.marketplace.core.presentation.navigation.AuthenticationGraph
import enp.oneroot.marketplace.core.presentation.navigation.sharedViewModel
import enp.oneroot.marketplace.mainContainer.presentation.navigation.MainContainer
import enp.oneroot.marketplace.mainContainer.presentation.navigation.ProfileNavGraph
import enp.oneroot.marketplace.profile.presentation.ProfileScreen
import enp.oneroot.marketplace.profile.presentation.viewModel.ProfileViewModel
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
			val cropState = profileViewModel.updateCropState.collectAsState()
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
				updateLanguage = {language ->
					profileViewModel.updateLanguage(language)
				},
				languageState = languageState.value,
				clearLanguageState = profileViewModel::clearLanguageState,
				updateCrop = { cropType ->
					profileViewModel.updateCrop(cropType)
				},
				updateCropState = cropState.value,
				clearCropState = profileViewModel::clearCropState,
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