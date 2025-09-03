package enp.oneroot.marketplace.profile.presentation.navigation

import android.util.Log
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import enp.oneroot.marketplace.core.data.fcm.NotificationRoutes
import enp.oneroot.marketplace.core.presentation.navigation.sharedViewModel
import enp.oneroot.marketplace.home.presentation.ManageCropsScreen
import enp.oneroot.marketplace.home.presentation.navigation.ManageCrops
import enp.oneroot.marketplace.mainContainer.presentation.navigation.ProfileNavGraph
import enp.oneroot.marketplace.profile.presentation.ProfileScreen
import enp.oneroot.marketplace.profile.presentation.viewModel.ProfileViewModel
import kotlinx.serialization.Serializable

fun NavGraphBuilder.profileNavGraph(
	navController: NavHostController,
	toPriceScreen: () -> Unit,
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
				cropType = profileViewModel.cropType,
				toPriceScreen = {
//					navController.navigate(PriceScreen)
					toPriceScreen()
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
				getBuyerDetails = profileViewModel::getBuyerDetails,
				toManageCrops = {
					navController.navigate(ManageCrops)
				}
			)
		}

		composable<ManageCrops>{ entry ->
			val profileViewModel: ProfileViewModel = entry.sharedViewModel<ProfileViewModel>(navController)
			val savedCropListState = profileViewModel.buyerFlow.collectAsState().value.crops
			Log.d("ProfileNavGraph", "Saved Crop List: $savedCropListState")
			val createCropState = profileViewModel.updateCropState.collectAsState().value
			LaunchedEffect(Unit) {
				showBottomBar(false)
			}
			ManageCropsScreen(
				savedCropList = savedCropListState,
				onDelete = { cropType ->
					profileViewModel.deleteCrop(cropType)
				},
				addCrop = { newCrop ->
					profileViewModel.addCrop(newCrop)
				},
				navController = navController,
				createCropState = createCropState,
			)
		}
	}
}

@Serializable
object ProfileScreen