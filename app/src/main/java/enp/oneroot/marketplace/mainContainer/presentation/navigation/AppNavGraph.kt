package enp.oneroot.marketplace.mainContainer.presentation.navigation

import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navDeepLink
import androidx.navigation.navigation
import androidx.navigation.toRoute
import enp.oneroot.marketplace.core.data.fcm.NotificationRoutes
import enp.oneroot.marketplace.core.presentation.navigation.AppNavGraph
import enp.oneroot.marketplace.mainContainer.BottomNavContainer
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
		){
			Log.d("AppNavGraph", "DeepLink ${it.toRoute<MainContainer>()}")
			val args = it.toRoute<MainContainer>()
			BottomNavContainer(
				parentNavHost = navHostController,
				cropId = args.cropId,
				cropName = args.cropName,
				notificationRoute = args.notificationRoute
			)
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