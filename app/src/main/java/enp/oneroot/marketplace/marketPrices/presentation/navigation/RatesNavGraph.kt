package enp.oneroot.marketplace.marketPrices.presentation.navigation

import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import enp.oneroot.marketplace.core.data.fcm.NotificationRoutes
import enp.oneroot.marketplace.core.presentation.navigation.sharedViewModel
import enp.oneroot.marketplace.mainContainer.presentation.navigation.RatesNavGraph
import enp.oneroot.marketplace.marketPrices.presentation.MarketPriceScreen
import enp.oneroot.marketplace.marketPrices.presentation.viewModel.RatesViewModel
import kotlinx.serialization.Serializable

fun NavGraphBuilder.ratesNavGraph(
    navController: NavHostController,
    notificationRoute: NotificationRoutes? = null,
    showBottomBar: (Boolean) -> Unit
){
    navigation<RatesNavGraph>(
        startDestination = PriceScreen,
    ) {
        composable<PriceScreen> { entry ->
            val ratesViewModel: RatesViewModel =
                entry.sharedViewModel<RatesViewModel>(navController)
            val dailyPriceState = ratesViewModel.getDailyPrice.collectAsState().value
            val updateDetailState = ratesViewModel.updatePrice.collectAsState().value
            val marketPriceState = ratesViewModel.marketPriceState.collectAsState().value
            val buyerDetails = ratesViewModel.buyerFlow.value
            LaunchedEffect(Unit) {
//            showBottomBar(false)
                ratesViewModel.loadMarketPrice()
            }
            MarketPriceScreen(
                marketPriceState = marketPriceState,
                onBackClick = {
                    navController.popBackStack()
                },
                cropType = ratesViewModel.cropType,
                updatePrice = { variety, price, cropType ->
                    ratesViewModel.updatePrice(
                        price = price,
                        variety = variety,
                        selctedCropType = cropType
                    )
                },
                updatedPriceState = updateDetailState,
                dailyPriceState = dailyPriceState,
                buyerId = buyerDetails.id,
                cropList = buyerDetails.crops,
                getMarketPrice = {
                    ratesViewModel.loadMarketPrice(it)
                },
                clearPriceUpdateState = { ratesViewModel.clearPriceUpdateState() }
            )
        }
    }
}


@Serializable
object PriceScreen