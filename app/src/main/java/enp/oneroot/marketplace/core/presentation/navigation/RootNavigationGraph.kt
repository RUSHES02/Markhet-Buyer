package enp.oneroot.marketplace.core.presentation.navigation

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import enp.oneroot.marketplace.authentication.presentation.navigation.authenticationGraph
import enp.oneroot.marketplace.mainContainer.presentation.navigation.appNavGraph
import enp.oneroot.marketplace.spalsh.presentation.SplashScreen
import enp.oneroot.marketplace.spalsh.presentation.viewModel.SplashViewModel
import kotlinx.serialization.Serializable

@RequiresApi(Build.VERSION_CODES.TIRAMISU)
@Composable
fun RootNavigationGraph(
	navController: NavHostController,
	modifier: Modifier = Modifier
) {
	NavHost(
		modifier = modifier,
		navController = navController,
		startDestination = SplashScreen
	){
		composable<SplashScreen>{
			val splashViewModel: SplashViewModel = it.sharedViewModel<SplashViewModel>(navController)
			val verifyTokenState = splashViewModel.verifyTokenState.collectAsState().value
			LaunchedEffect(Unit) {
				splashViewModel.verifyToken()
			}
			SplashScreen(
				verifyTokenState = verifyTokenState,
				navController = navController,
				clearStorage = {
					splashViewModel.clearStorage()
				}
			)
		}
		
		authenticationGraph(navController)
		appNavGraph(navController)
	}
}

@Serializable
object AuthenticationGraph

@Serializable
object AppNavGraph

@Serializable
object SplashScreen