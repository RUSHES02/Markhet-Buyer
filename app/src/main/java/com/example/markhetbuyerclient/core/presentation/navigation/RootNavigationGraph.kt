package com.example.markhetbuyerclient.core.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.markhetbuyerclient.authentication.presentation.navigation.authenticationGraph
import com.example.markhetbuyerclient.mainContainer.presentation.navigation.appNavGraph
import com.example.markhetbuyerclient.spalsh.presentation.SplashScreen
import kotlinx.serialization.Serializable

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
			SplashScreen(navController = navController)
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