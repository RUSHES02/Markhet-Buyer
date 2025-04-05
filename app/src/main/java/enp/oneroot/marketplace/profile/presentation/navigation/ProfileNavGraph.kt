package enp.oneroot.marketplace.profile.presentation.navigation

import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import enp.oneroot.marketplace.core.data.fcm.NotificationRoutes
import enp.oneroot.marketplace.core.presentation.navigation.sharedViewModel
import enp.oneroot.marketplace.home.presentation.navigation.PriceScreen
import enp.oneroot.marketplace.mainContainer.presentation.navigation.ProfileNavGraph
import enp.oneroot.marketplace.marketPrices.presentation.MarketPriceScreen
import enp.oneroot.marketplace.profile.presentation.ProfileScreen
import enp.oneroot.marketplace.profile.presentation.viewModel.ProfileViewModel
import kotlinx.serialization.Serializable

fun NavGraphBuilder.profileNavGraph(
	navController: NavHostController,
	toBookings: () -> Unit,
	notificationRoute: NotificationRoutes? = null,
	parentNavHost: NavHostController,
	showBottomBar: (Boolean) -> Unit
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
			LaunchedEffect(Unit) {
				showBottomBar(true)
			}
			ProfileScreen(
				toBookings = {
					toBookings()
				},
				cropType = profileViewModel.cropType,
				toPriceScreen = {
					navController.navigate(PriceScreen)
				},
				updateLanguage = {language ->
					profileViewModel.updateLanguage(language)
				},
				languageState = languageState.value,
				clearLanguageState = profileViewModel::clearLanguageState,
				buyerDetails = buyerDetails,
				logout = {
					profileViewModel.logout(context)
				},
				logoutState = logoutState,
				getBuyerDetails = profileViewModel::getBuyerDetails
			)
		}

		composable<PriceScreen> { entry ->
			val profileViewModel: ProfileViewModel = entry.sharedViewModel<ProfileViewModel>(navController)
			val dailyPriceState = profileViewModel.getDailyPrice.collectAsState().value
			val updateDetailState = profileViewModel.updatePrice.collectAsState().value
			val marketPriceState = profileViewModel.marketPriceState.collectAsState().value
			val buyerDetails = profileViewModel.buyerFlow.value
			LaunchedEffect(Unit) {
				showBottomBar(false)
				profileViewModel.loadMarketPrice()
			}
			MarketPriceScreen(
				marketPriceState = marketPriceState,
				onBackClick = {
					navController.popBackStack()
				},
				cropType = profileViewModel.cropType,
				updatePrice = { variety, price ->
					profileViewModel.updatePrice(price = price, variety = variety)
				},
				updatedPriceState = updateDetailState,
				dailyPriceState = dailyPriceState,
				buyerId = buyerDetails.id
			)
		}
	}
}

@Serializable
object ProfileScreen