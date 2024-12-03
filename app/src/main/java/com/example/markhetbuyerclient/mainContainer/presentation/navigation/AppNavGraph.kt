package com.example.markhetbuyerclient.mainContainer.presentation.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.example.markhetbuyerclient.core.presentation.navigation.AppNavGraph
import com.example.markhetbuyerclient.mainContainer.BottomNavContainer
import kotlinx.serialization.Serializable

fun NavGraphBuilder.appNavGraph(
	navHostController: NavHostController,
){
	navigation<AppNavGraph>(
		startDestination = MainContainer
	){
		
		composable<MainContainer> {
			BottomNavContainer(it = navHostController)
		}
	}
}


@Serializable
object BottomNavGraph

@Serializable
object MainContainer