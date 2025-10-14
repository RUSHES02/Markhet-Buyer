package enp.oneroot.marketplace.orders.presentation.navigation

import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import androidx.navigation.toRoute
import enp.oneroot.marketplace.bookings.presentation.navigation.BookingsListScreen
import enp.oneroot.marketplace.core.data.fcm.NotificationRoutes
import enp.oneroot.marketplace.core.presentation.navigation.sharedViewModel
import enp.oneroot.marketplace.home.presentation.navigation.CropDetails
import enp.oneroot.marketplace.mainContainer.presentation.navigation.OrdersNavGraph
import enp.oneroot.marketplace.orders.presentation.OrderDetailsScreen
import enp.oneroot.marketplace.orders.presentation.OrdersListScreen
import enp.oneroot.marketplace.orders.presentation.viewmodel.OrdersViewModel
import kotlinx.serialization.Serializable

fun NavGraphBuilder.ordersNavGraph(
    navController: NavHostController,
    notificationRoute: NotificationRoutes? = null,
    showBottomBar: (Boolean) -> Unit,
    orderIds: String? = null
){
    navigation<OrdersNavGraph>(
        startDestination = OrdersList
    ) {
        composable<OrdersList> { entry ->
            val ordersViewModel: OrdersViewModel = entry.sharedViewModel<OrdersViewModel>(navController)
            val buyerDetails = ordersViewModel.buyerFlow.collectAsState().value
            val orderListState = ordersViewModel.ordersList.collectAsState().value
            LaunchedEffect(Unit) {
                // enable the bottom bar for this screen
                showBottomBar(true)
                ordersViewModel.getBuyerDetails()
                ordersViewModel.getPurchaseOrderList()
                if (ordersViewModel.initialize.value) {
                    orderIds?.let {
                        navController.navigate(OrdersDetails(it))
                        ordersViewModel.initialize.value = false
                    }
//					notificationRoute?.let {
//						if (it == NotificationRoutes.PRICE) navController.navigate(PriceScreen)
//						homeViewModel.initialize.value = false
//					}
                }
            }

            OrdersListScreen(
                cropList = buyerDetails.crops,
                buyerId = buyerDetails.id,
                cropType = ordersViewModel.cropType,
                getOrderList = { cropType ->
                    ordersViewModel.getPurchaseOrderList(cropType)
                },
                orderListState = orderListState,
                getOrderDetails = { id ->
                    navController.navigate(OrdersDetails(id))
                }
            )
        }

        composable<OrdersDetails> { entry ->
            val ordersViewModel: OrdersViewModel = entry.sharedViewModel<OrdersViewModel>(navController)
            val orderDetailsState = ordersViewModel.orderDetailsState.collectAsState().value
            val interestedState = ordersViewModel.interestedState.collectAsState().value
            val buyerDetails = ordersViewModel.buyerFlow.collectAsState().value
            LaunchedEffect(Unit) {
                showBottomBar(false)
            }
            val args = entry.toRoute<OrdersDetails>()
            OrderDetailsScreen(
                onBack = {
                    navController.popBackStack()
                    ordersViewModel.clearOrderDetailsState()
                },
                orderId = args.ordersId,
                buyerId = buyerDetails.id,
                orderDetailState = orderDetailsState,
                getOrders = { id ->
                    ordersViewModel.getOrderDetails(id)
                },
                onInterested = { qty, days, id ->
                    ordersViewModel.addInterested(
                        qty = qty,
                        days = days,
                        orderId = id
                    )
                },
                interestedState = interestedState
            )
        }
    }
}

@Serializable
object OrdersList

@Serializable
data class OrdersDetails(
    val ordersId: String
)