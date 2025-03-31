package enp.oneroot.marketplace.home.presentation.navigation

import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import androidx.navigation.toRoute
import enp.oneroot.marketplace.bookings.presentation.CreateBookingScreen
import enp.oneroot.marketplace.bookings.presentation.viewModel.CreateBookingViewModel
import enp.oneroot.marketplace.calls.presentation.navigation.CallLog
import enp.oneroot.marketplace.core.data.fcm.NotificationRoutes
import enp.oneroot.marketplace.core.presentation.navigation.sharedViewModel
import enp.oneroot.marketplace.home.presentation.CropDetailsScreen
import enp.oneroot.marketplace.home.presentation.FiltersScreen
import enp.oneroot.marketplace.home.presentation.HomeScreen
import enp.oneroot.marketplace.home.presentation.viewModel.HomeViewModel
import enp.oneroot.marketplace.mainContainer.presentation.navigation.HomeNavGraph
import enp.oneroot.marketplace.marketPrices.presentation.MarketPriceScreen
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Nav graph for the home tab of the app.
 */
@RequiresApi(Build.VERSION_CODES.TIRAMISU)
fun NavGraphBuilder.homeNavGraph(
	navController: NavHostController,
	cropId: String? = null,
	notificationRoute: NotificationRoutes? = null,
	showBottomBar: (Boolean) -> Unit
)  {
	navigation<HomeNavGraph>(
		startDestination = Home(),
	){
		// Navigation routes for the home tab of the app.
		composable<Home>{ entry ->
			val homeViewModel: HomeViewModel = entry.sharedViewModel<HomeViewModel>(navController)
			// State variables for the home tab of the app.
			val buyerDetails = homeViewModel.buyerFlow.value
			val filteredCropsState = homeViewModel.filterCrops.collectAsState().value
			val isFirstSession = homeViewModel.isFirstSession.collectAsState().value
			val cropsState = homeViewModel.cropState.collectAsState().value
			val filtersState = homeViewModel.filtersState.collectAsState().value
			val cropState = homeViewModel.getCropState.collectAsState().value
			val buyerPrice = homeViewModel.getDailyPrice.collectAsState().value
			val callState = homeViewModel.serviceCallState.collectAsState().value
			val coordinates = homeViewModel.coordinates.value
			
			LaunchedEffect(Unit) {
				// enable the bottom bar for this screen
				showBottomBar(true)
				// if the view model is initialized and a deep link is present, navigate to the farm details screen
				if (homeViewModel.initialize.value) {
					cropId?.let {
						navController.navigate(CropDetails(cropId = it))
						homeViewModel.initialize.value = false
					}
					notificationRoute?.let {
						if (it == NotificationRoutes.PRICE) navController.navigate(PriceScreen)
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
				toPriceScreen = { navController.navigate(PriceScreen)},
				setCurrentCoordinates = { coordinates ->
					homeViewModel.setCurrentLocation(coordinates)
				},
				getFarms = homeViewModel::getCrops,
				cropsState = cropsState,
				setHarvestedFilter = { selected ->
					homeViewModel.setFilters(
						harvest = selected,
					)
				},
				setVerifiedFilter = { selected ->
					homeViewModel.setFilters(
						verified = selected
					)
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
					navController.navigate(CropDetails(cropId = cropId))
				},
				goToReservation = { cropId ->
					navController
						.navigate(
							CreateReservationScreen(
								cropId = cropId,
								initialPrice = buyerPrice.priceList
									.firstOrNull { it.cropVariety == cropState.crop?.variety }?.price ?: 0.0
							)
						)
				},
				serviceNumberState = callState,
				createCall = { toId, cropId ->
					homeViewModel.createCall(
						toId = toId,
						cropId = cropId
					)
				},
				clearCallState = homeViewModel::clearServiceState,
				coordinates = coordinates,
			)
		}

		composable<PriceScreen> { entry ->
			val homeViewModel: HomeViewModel = entry.sharedViewModel<HomeViewModel>(navController)
			val dailyPriceState = homeViewModel.getDailyPrice.collectAsState().value
			val updateDetailState = homeViewModel.updatePrice.collectAsState().value
			val marketPriceState = homeViewModel.marketPriceState.collectAsState().value
			val buyerDetails = homeViewModel.buyerFlow.value
			LaunchedEffect(Unit) {
				showBottomBar(false)
				homeViewModel.loadMarketPrice()
			}
			MarketPriceScreen(
                marketPriceState = marketPriceState,
                onBackClick = {
					navController.popBackStack()
				},
                cropType = homeViewModel.cropType,
				updatePrice = { variety, price ->
					homeViewModel.updatePrice(price = price, variety = variety)
				},
				updatedPriceState = updateDetailState,
                dailyPriceState = dailyPriceState,
                buyerId = buyerDetails.id
            )
		}

		// Navigation route for the filters screen.
		composable<FilterScreen>{entry ->
			val homeViewModel: HomeViewModel = entry.sharedViewModel<HomeViewModel>(navController)
			val filtersState = homeViewModel.filtersState.collectAsState().value
			LaunchedEffect(Unit) {
				showBottomBar(false)
			}
			FiltersScreen(
				navController = navController,
				cropType = homeViewModel.cropType,
				filtersState = filtersState,
				setFilters = { harvest, verified, districts, taluks, varieties, polished, turmeric ->
					homeViewModel.setFilters(
						harvest = harvest,
						verified = verified,
						districts = districts,
						taluks = taluks,
						varieties = varieties,
						polishType = polished,
						turmericType = turmeric
					)
				},
			)
		}

		// Navigation route for the farm details screen.
		composable<CropDetails>{ entry ->
			val homeViewModel: HomeViewModel = entry.sharedViewModel<HomeViewModel>(navController)
			// State variables for the farm details screen.
			val cropState = homeViewModel.getCropState.collectAsState().value
			val buyerPrice = homeViewModel.getDailyPrice.collectAsState().value
			val callState = homeViewModel.serviceCallState.collectAsState().value
			// fetch the arguments of the navigation route.
			val args = entry.toRoute<CropDetails>()
			LaunchedEffect(Unit) {
				// Disable the bottom bar for this screen
				showBottomBar(false)
			}
			CropDetailsScreen(
				cropId = args.cropId,
				getCropById = { id ->
					homeViewModel.getCropById(id)
				},
				cropState = cropState,
				navController = navController,
				callState = callState,
				createCall = { toId, cropId ->
					homeViewModel.createCall(
						toId = toId,
						cropId = cropId
					)
				},
				clearCallState = homeViewModel::clearServiceState,
				buyerPrice = buyerPrice.priceList
					.firstOrNull { it.cropVariety == cropState.crop?.variety }?.price ?: 0.0
			)
		}
		
		composable<CreateReservationScreen> {
			val createReservationViewModel: CreateBookingViewModel = it.sharedViewModel<CreateBookingViewModel>(navController)
			// State variables for the create reservation screen.
			val createReservationState by createReservationViewModel.createReservationState.collectAsState()
			LaunchedEffect(Unit) {
				// Disable the bottom bar for this screen
				showBottomBar(false)
			}
			// fetch the arguments of the navigation route.
			val args = it.toRoute<CreateReservationScreen>()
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

// Serialization classes for the navigation routes.
@Serializable
data class Home(
	@SerialName("crop_id")
	var cropId: String? = null,
)

@Serializable
object FilterScreen

@Serializable
data class CropDetails(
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

@Serializable
object PriceScreen