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

/**
 *  RootNavigationGraph
 *
 *  This Composable function defines the root navigation graph for the application. It acts as the entry point for
 *  navigation and orchestrates the transitions between different screen flows.
 *
 *  It utilizes a [NavHost] to manage the navigation graph and define the possible destinations.
 *
 *  The graph starts with the [SplashScreen] and branches into other navigation graphs like the authentication flow
 *  and the main application flow.
 *
 *  @param navController The [NavHostController] responsible for managing the navigation state and transitions.
 *  @param modifier An optional [Modifier] to apply to the root NavHost.
 *
 *  @RequiresApi(Build.VERSION_CODES.TIRAMISU) This annotation indicates that the function requires Android API level 33 (Tiramisu) or higher.
 *
 *  **Graph Structure:**
 *  - **SplashScreen:** Displays the initial splash screen and verifies the user's authentication token.
 *      - Uses [SplashViewModel] to handle token verification and data clearing.
 *      - Navigates to either the authentication flow or the main application flow based on token validity.
 *  - **authenticationGraph(navController):** A nested navigation graph managing the user authentication flow (e.g., login, registration).
 *  - **appNavGraph(navController):** A nested navigation graph managing the main application flow after successful authentication.
 */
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
//				splashViewModel.verifyToken()
			}
			SplashScreen(
				verifyTokenState = verifyTokenState,
				navController = navController,
				clearStorage = {
					splashViewModel.clearStorage()
				}
			)
		}
		
		// authentication flow
		authenticationGraph(navController)
		
		// main application flow
		appNavGraph(navController)
	}
}

@Serializable
object AuthenticationGraph

@Serializable
object AppNavGraph

@Serializable
object SplashScreen