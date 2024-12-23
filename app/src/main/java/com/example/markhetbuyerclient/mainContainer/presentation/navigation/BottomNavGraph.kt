package com.example.markhetbuyerclient.mainContainer.presentation.navigation

import androidx.compose.material3.Text
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import kotlinx.serialization.Serializable

fun NavGraphBuilder.bottomNavGraph(
	navHostController: NavHostController,
){
	navigation<BottomNavGraph>(
		startDestination = HomeNavGraph,
	) {
	}
	
	composable<HomeNavGraph> {
		Text(text = "Home")
	}
	
	composable<CallLogScreen> {
		Text(text = "Call Log")
	}
	
	composable<BookingsNavGraph> {
		Text(text = "Bookings")
	}
	
	composable<ProfileScreen> {
		Text(text = "Profile")
	}
}

@Serializable
object HomeNavGraph

@Serializable
object CallLogScreen

@Serializable
object BookingsNavGraph

@Serializable
object ProfileScreen