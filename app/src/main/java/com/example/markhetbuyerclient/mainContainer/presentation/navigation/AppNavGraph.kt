package com.example.markhetbuyerclient.mainContainer.presentation.navigation

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.example.markhetbuyerclient.core.presentation.navigation.AppNavGraph
import com.example.markhetbuyerclient.mainContainer.BottomNavContainer
import kotlinx.serialization.Serializable

@RequiresApi(Build.VERSION_CODES.TIRAMISU)
fun NavGraphBuilder.appNavGraph(
	navHostController: NavHostController,
){
	navigation<AppNavGraph>(
		startDestination = MainContainer
	){
		
		composable<MainContainer> {
			BottomNavContainer(parentNavHost = navHostController)
		}
	}
}


@Serializable
object BottomNavGraph

@Serializable
object MainContainer