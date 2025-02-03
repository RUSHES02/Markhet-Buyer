package enp.oneroot.marketplace.core.presentation.navigation

import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import enp.oneroot.marketplace.BuildConfig
import enp.oneroot.marketplace.authentication.presentation.navigation.authenticationGraph
import enp.oneroot.marketplace.mainContainer.presentation.navigation.appNavGraph
import enp.oneroot.marketplace.spalsh.presentation.SplashScreen
import enp.oneroot.marketplace.spalsh.presentation.viewModel.SplashViewModel
import enp.oneroot.marketplace.ui.theme.dangerColor
import enp.oneroot.marketplace.ui.theme.surfaceColor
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
				navController = navController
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