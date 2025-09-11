package enp.oneroot.marketplace.mainContainer.presentation.navigation

import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navDeepLink
import androidx.navigation.navigation
import androidx.navigation.toRoute
import enp.oneroot.marketplace.core.data.fcm.NotificationRoutes
import enp.oneroot.marketplace.core.presentation.components.LoadingOverlay
import enp.oneroot.marketplace.core.presentation.navigation.AppNavGraph
import enp.oneroot.marketplace.core.presentation.navigation.AuthenticationGraph
import enp.oneroot.marketplace.core.presentation.navigation.SplashScreen
import enp.oneroot.marketplace.core.presentation.navigation.sharedViewModel
import enp.oneroot.marketplace.mainContainer.BottomNavContainer
import enp.oneroot.marketplace.spalsh.presentation.viewModel.SplashViewModel
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@RequiresApi(Build.VERSION_CODES.TIRAMISU)
fun NavGraphBuilder.appNavGraph(
	navHostController: NavHostController,
){
	navigation<AppNavGraph>(
		startDestination = MainContainer(),
	){
		composable<MainContainer>(
			deepLinks = listOf(
				navDeepLink<MainContainer>(
					basePath = "https://oneroot.farm/buyer/{crop_name}/{crop_id}",
				),
				navDeepLink<MainContainer>(
					basePath = "https://oneroot.farm/buyer/{page}"
				)
			),
		){backStackEntry ->
			val splashViewModel: SplashViewModel =
				backStackEntry.sharedViewModel(navHostController)

			// Collect session state
			val verifyTokenState = splashViewModel.verifyTokenState.collectAsState().value

			// Extract args (if any deep link triggered this route)
			val args = backStackEntry.toRoute<MainContainer>()
			val hasDeepLink = args.cropId != null || args.cropName != null || args.notificationRoute != null

			// Trigger verification only for deep links
			LaunchedEffect(hasDeepLink) {
				if (hasDeepLink) {
					splashViewModel.verifyToken()
				}
			}

			when {
				// If deep link → wait until verification completes
				hasDeepLink && verifyTokenState.loading -> {
					// Show loader
					LoadingOverlay(true)
				}

				hasDeepLink && !verifyTokenState.success -> {
					// Session invalid → redirect to Auth
					LaunchedEffect(Unit) {
						navHostController.navigate(AuthenticationGraph) {
							popUpTo(SplashScreen) { inclusive = true }
						}
					}
				}

				// Either no deep link OR session valid → proceed
				else -> {
					BottomNavContainer(
						parentNavHost = navHostController,
						cropId = args.cropId,
						cropName = args.cropName,
						notificationRoute = args.notificationRoute
					)
				}
			}
		}
	}
}


@Serializable
object BottomNavGraph

@Serializable
data class MainContainer(
	@SerialName("crop_id")
	val cropId: String? = null,
	@SerialName("crop_name")
	val cropName: String? = null,
	@SerialName("page")
	val notificationRoute: NotificationRoutes? = null,
)