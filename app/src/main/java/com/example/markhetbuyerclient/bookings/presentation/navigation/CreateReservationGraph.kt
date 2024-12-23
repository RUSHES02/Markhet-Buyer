package com.example.markhetbuyerclient.bookings.presentation.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import androidx.navigation.toRoute
import com.example.markhetbuyerclient.bookings.presentation.CreateReservationScreen
import com.example.markhetbuyerclient.home.presentation.navigation.CreateReservationGraph
import kotlinx.serialization.Serializable

fun NavGraphBuilder.createReservationGraph(
	navController: NavHostController
){
	navigation<CreateReservationGraph>(
		startDestination = CreateReservationScreen
	) {
		composable<CreateReservationScreen> {
			val args = it.toRoute<CreateReservationGraph>()
			CreateReservationScreen(
				navController = navController,
				cropId = args.cropId,
				initialPrice = args.initialPrice,
			)
		}
	}
	
	composable<OrderDetailsScreen> {
	
	}
}

@Serializable
object CreateReservationScreen

@Serializable
object  OrderDetailsScreen