package enp.oneroot.marketplace.orders.presentation.navigation

import androidx.compose.runtime.LaunchedEffect
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import enp.oneroot.marketplace.bookings.presentation.navigation.BookingsListScreen
import enp.oneroot.marketplace.core.data.fcm.NotificationRoutes
import enp.oneroot.marketplace.core.presentation.navigation.sharedViewModel
import enp.oneroot.marketplace.mainContainer.presentation.navigation.OrdersNavGraph
import enp.oneroot.marketplace.orders.presentation.OrdersListScreen
import enp.oneroot.marketplace.orders.presentation.viewmodel.OrdersViewModel
import kotlinx.serialization.Serializable

fun NavGraphBuilder.ordersNavGraph(
    navController: NavHostController,
    notificationRoute: NotificationRoutes? = null,
    showBottomBar: (Boolean) -> Unit
){
    navigation<OrdersNavGraph>(
        startDestination = OrdersList
    ) {
        composable<OrdersList> { entry ->
            val ordersViewModel: OrdersViewModel = entry.sharedViewModel<OrdersViewModel>(navController)
            val buyerDetails = ordersViewModel.buyerFlow.value
            val orderListState = ordersViewModel.ordersList.value
            LaunchedEffect(Unit) {
                // enable the bottom bar for this screen
                showBottomBar(true)
                ordersViewModel.getBuyerDetails()
                ordersViewModel.getPurchaseOrderList()
            }

            OrdersListScreen(
                cropList = buyerDetails.crops,
                cropType = ordersViewModel.cropType,
                getOrderList = { cropType ->},
                orderListState = orderListState,
                getOrderDetails = { id ->
                    navController.navigate(OrdersDetails(id))
                }
            )
        }

        composable<OrdersDetails> {

        }
    }
}

@Serializable
object OrdersList

@Serializable
data class OrdersDetails(
    val ordersId: String
)