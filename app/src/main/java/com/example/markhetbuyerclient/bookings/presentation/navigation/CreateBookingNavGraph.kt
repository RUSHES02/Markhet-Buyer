package com.example.markhetbuyerclient.bookings.presentation.navigation//package com.example.markhetbuyerclient.bookings.presentation.navigation
//
//import androidx.compose.runtime.collectAsState
//import androidx.navigation.NavGraphBuilder
//import androidx.navigation.NavHostController
//import androidx.navigation.compose.composable
//import androidx.navigation.navigation
//import androidx.navigation.toRoute
//import com.example.markhetbuyerclient.bookings.presentation.CreateReservationScreen
//import com.example.markhetbuyerclient.bookings.presentation.viewModel.CreateReservationViewModel
//import com.example.markhetbuyerclient.core.presentation.navigation.sharedViewModel
//import com.example.markhetbuyerclient.home.presentation.navigation.CreateReservationGraph
//import kotlinx.serialization.Serializable
//import androidx.compose.runtime.getValue
//
//fun NavGraphBuilder.createReservationGraph(
//	navController: NavHostController
//){
//	navigation<CreateReservationGraph>(
//		startDestination = CreateReservationScreen
//	) {
//		composable<CreateReservationScreen> {
//			val args = it.toRoute<CreateReservationGraph>()
//			val createReservationViewModel: CreateReservationViewModel = it.sharedViewModel<CreateReservationViewModel>(navController)
//			val createReservationState by createReservationViewModel.createReservationState.collectAsState()
//			CreateReservationScreen(
//				navController = navController,
//				cropId = args.cropId,
//				initialPrice = args.initialPrice,
//				createReservation = { cropId, price, reservationDate ->
//					createReservationViewModel.createReservation(
//						cropId = cropId,
//						price = price,
//						reservationDate = reservationDate
//					)
//				},
//				createReservationState = createReservationState,
//			)
//		}
//
//		composable<OrderDetailsScreen> {
//
//		}
//	}
//}
//
//@Serializable
//object CreateReservationScreen
//
//@Serializable
//object  OrderDetailsScreen