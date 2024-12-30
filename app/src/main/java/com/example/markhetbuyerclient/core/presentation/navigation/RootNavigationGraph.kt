package com.example.markhetbuyerclient.core.presentation.navigation

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.markhetbuyerclient.authentication.presentation.navigation.authenticationGraph
import com.example.markhetbuyerclient.mainContainer.presentation.navigation.appNavGraph
import com.example.markhetbuyerclient.spalsh.presentation.SplashScreen
import com.example.markhetbuyerclient.spalsh.presentation.viewModel.SplashViewModel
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