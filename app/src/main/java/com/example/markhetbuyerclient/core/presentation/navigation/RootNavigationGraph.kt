package com.example.markhetbuyerclient.core.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import com.example.markhetbuyerclient.authentication.presentation.navigation.authenticationGraph
import kotlinx.serialization.Serializable

@Composable
fun RootNavigationGraph(
	navController: NavHostController,
	modifier: Modifier = Modifier
) {
	NavHost(
		modifier = modifier,
		navController = navController,
		startDestination = AuthenticationGraph
	){
		authenticationGraph(navController)
	}
}

@Serializable
object AuthenticationGraph