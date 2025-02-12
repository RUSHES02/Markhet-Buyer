package enp.oneroot.marketplace.home.presentation.navigation

import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import androidx.navigation.toRoute
import enp.oneroot.marketplace.bookings.presentation.CreateBookingScreen
import enp.oneroot.marketplace.bookings.presentation.viewModel.CreateBookingViewModel
import enp.oneroot.marketplace.core.presentation.navigation.sharedViewModel
import enp.oneroot.marketplace.home.presentation.FarmDetailsScreen
import enp.oneroot.marketplace.home.presentation.FiltersScreen
import enp.oneroot.marketplace.home.presentation.HomeScreen
import enp.oneroot.marketplace.home.presentation.viewModel.HomeViewModel
import enp.oneroot.marketplace.mainContainer.presentation.navigation.HomeNavGraph
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@RequiresApi(Build.VERSION_CODES.TIRAMISU)
fun NavGraphBuilder.homeNavGraph(
	navController: NavHostController,
	cropId: String? = null
)  {
	navigation<HomeNavGraph>(
		startDestination = Home(),
	){
		composable<Home>{ entry ->
			val homeViewModel: HomeViewModel = entry.sharedViewModel<HomeViewModel>(navController)
			val buyerDetails = homeViewModel.buyerFlow.value
			val filteredCropsState = homeViewModel.filterCrops.collectAsState().value
			val dailyPriceState = homeViewModel.getDailyPrice.collectAsState().value
			val updateDetailState = homeViewModel.updatePrice.collectAsState().value
			val isFirstSession = homeViewModel.isFirstSession.collectAsState().value
			val cropsState = homeViewModel.cropState.collectAsState().value
			val filtersState = homeViewModel.filtersState.collectAsState().value
			val cropState = homeViewModel.getCropState.collectAsState().value
			val buyerPrice = homeViewModel.getDailyPrice.collectAsState().value
			val serviceNumberState = homeViewModel.serviceCallState.collectAsState().value
			val coordinates = homeViewModel.coordinates.value
			
			LaunchedEffect(Unit) {
				if (homeViewModel.initialize.value) {
					cropId?.let {
						navController.navigate(FarmDetails(cropId = it))
						Log.d("HomeNavGraph", "DeepLink(home): $it || ${homeViewModel.initialize.value}")
						homeViewModel.initialize.value = false
					}
				}
			}
			HomeScreen(
				modifier = Modifier
					.padding(),
				cropType = homeViewModel.cropType,
				buyer = buyerDetails,
				checkFirstSession = homeViewModel::isFirstSession,
				isFirstSession = isFirstSession,
				getDailyPrice = homeViewModel::getDailyPrice,
				dailyPriceState = dailyPriceState,
				updatePrice = { variety, price ->
					homeViewModel.updatePrice(price = price, variety = variety)
				},
				updatedPriceState = updateDetailState,
				getFarms = homeViewModel::getCrops,
				cropsState = cropsState,
				setHarvestedFilter = { selected ->
					homeViewModel.setHarvestedFilter(selected)
				},
				setVerifiedFilter = { selected ->
					homeViewModel.setVerifiedFarmFilter(selected)
				},
				applyFilters = homeViewModel::applyFilters,
				filtersState = filtersState,
				toFilterPage = {
					navController.navigate(FilterScreen)
				},
				filteredCropsState = filteredCropsState,
				getCropById = { id ->
					homeViewModel.getCropById(id)
				},
				selectedCropState = cropState,
				onCropClick = { cropId ->
					navController.navigate(FarmDetails(cropId = cropId))
				},
				goToReservation = { cropId ->
					navController
						.navigate(
							CreateReservationScreen(
								cropId = cropId,
								initialPrice = buyerPrice.priceList
									.filter { it.cropVariety == cropState.crop?.variety }
									.firstOrNull()?.price ?: 0.0
							)
						)
				},
				serviceNumberState = serviceNumberState,
				createCall = { toId, cropId ->
					homeViewModel.createCall(
						toId = toId,
						cropId = cropId
					)
				},
				clearServiceNumState = homeViewModel::clearServiceState,
				coordinates = coordinates,
			)
		}
		
		composable<FilterScreen>{entry ->
			val homeViewModel: HomeViewModel = entry.sharedViewModel<HomeViewModel>(navController)
			val filtersState = homeViewModel.filtersState.collectAsState().value
			FiltersScreen(
				navController = navController,
				cropType = homeViewModel.cropType,
				setHarvestedFilter = { selected ->
					homeViewModel.setHarvestedFilter(selected)
				},
				setVerifiedFilter = { selected ->
					homeViewModel.setVerifiedFarmFilter(selected)
				},
				setLocationFilter = { districtList, talukList ->
					homeViewModel.setLocationsFilter(districtList, talukList)
				},
				setVarietyFilter = {varietyList ->
					homeViewModel.setVarietyFilter(varietyList)
				},
				setTurmericFilter = { polishedType, turmericType ->
					homeViewModel.setTurmericFilters(polishedType, turmericType)
				},
				applyFilters = homeViewModel::applyFilters,
				filtersState = filtersState,
			)
		}

		composable<FarmDetails>{ entry ->
			Log.d("HomeNavGraph", "DeepLink(Detail): ${cropId}")
			val homeViewModel: HomeViewModel = entry.sharedViewModel<HomeViewModel>(navController)
			val cropState = homeViewModel.getCropState.collectAsState().value
			val buyerPrice = homeViewModel.getDailyPrice.collectAsState().value
			val serviceNumberState = homeViewModel.serviceCallState.collectAsState().value
			val args = entry.toRoute<FarmDetails>().cropId
			FarmDetailsScreen(
				cropId = args,
				getCropById = { id ->
					homeViewModel.getCropById(id)
				},
				cropState = cropState,
				navController = navController,
				serviceNumberState = serviceNumberState,
				createCall = { toId, cropId ->
					homeViewModel.createCall(
						toId = toId,
						cropId = cropId
					)
				},
				clearServiceNumState = homeViewModel::clearServiceState,
				buyerPrice = buyerPrice.priceList
					.filter { it.cropVariety == cropState.crop?.variety }
					.firstOrNull()?.price ?: 0.0
			)
		}
		
		composable<CreateReservationScreen> {
			val args = it.toRoute<CreateReservationScreen>()
			val createReservationViewModel: CreateBookingViewModel = it.sharedViewModel<CreateBookingViewModel>(navController)
			val createReservationState by createReservationViewModel.createReservationState.collectAsState()
			CreateBookingScreen(
				navController = navController,
				cropId = args.cropId,
				initialPrice = args.initialPrice,
				createReservation = { cropId, price, reservationDate ->
					createReservationViewModel.createReservation(
						cropId = cropId,
						price = price,
						reservationDate = reservationDate
					)
				},
				createReservationState = createReservationState,
			)
		}
	}
}

@Serializable
data class Home(
	@SerialName("crop_id")
	var cropId: String? = null,
)

@Serializable
object FilterScreen

@Serializable
data class FarmDetails(
//	@SerialName("crop_id")
	val cropId: String,
//	@SerialName("crop_name")
//	val cropName: String? = null
)

@Serializable
data class CreateReservationScreen(
	val cropId: String,
	val initialPrice: Double
)