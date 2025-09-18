package enp.oneroot.marketplace.mainContainer.presentation.navigation

import androidx.compose.material3.Text
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import kotlinx.serialization.Serializable

fun NavGraphBuilder.bottomNavGraph(
	navHostController: NavHostController,
){
	navigation<BottomNavGraph>(
		startDestination = HomeNavGraph,
	) {
	}
	
	composable<HomeNavGraph> {
		Text(text = "Home")
	}
	
	composable<CallNavGraph> {
		Text(text = "Call Log")
	}
	
//	composable<BookingsNavGraph> {
//		Text(text = "Bookings")
//	}

	composable<RatesNavGraph> {
		Text(text = "Rates")
	}
	
	composable<ProfileNavGraph> {
		Text(text = "Profile")
	}
}

@Serializable
object HomeNavGraph

@Serializable
object CallNavGraph

@Serializable
object RatesNavGraph

@Serializable
object BookingsNavGraph

@Serializable
object ProfileNavGraph

@Serializable
object OrdersNavGraph