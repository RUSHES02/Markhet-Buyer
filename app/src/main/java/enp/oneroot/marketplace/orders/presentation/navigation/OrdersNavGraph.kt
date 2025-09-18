package enp.oneroot.marketplace.orders.presentation.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import enp.oneroot.marketplace.bookings.presentation.navigation.BookingsListScreen
import enp.oneroot.marketplace.core.data.fcm.NotificationRoutes
import enp.oneroot.marketplace.mainContainer.presentation.navigation.OrdersNavGraph
import kotlinx.serialization.Serializable

fun NavGraphBuilder.ordersNavGraph(
    navController: NavHostController,
    notificationRoute: NotificationRoutes? = null,
    showBottomBar: (Boolean) -> Unit
){
    navigation<OrdersNavGraph>(
        startDestination = BookingsListScreen
    ) {
        composable<OrdersList> {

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