package enp.oneroot.marketplace.bookings.presentation.navigation

import androidx.compose.runtime.collectAsState
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import androidx.navigation.toRoute
import enp.oneroot.marketplace.bookings.presentation.BookingDetailsScreen
import enp.oneroot.marketplace.bookings.presentation.BookingsScreen
import enp.oneroot.marketplace.bookings.presentation.viewModel.BookingsViewModel
import enp.oneroot.marketplace.core.presentation.navigation.sharedViewModel
import enp.oneroot.marketplace.home.presentation.navigation.CreateReservationScreen
import enp.oneroot.marketplace.mainContainer.presentation.navigation.BookingsNavGraph
import kotlinx.serialization.Serializable

fun NavGraphBuilder.bookingsNavGraph(
	navController: NavHostController
){
	navigation<BookingsNavGraph>(
		startDestination = BookingsListScreen
	){
		composable<BookingsListScreen> {
			val bookingsViewModel: BookingsViewModel = it.sharedViewModel<BookingsViewModel>(navController)
			val bookingListState = bookingsViewModel.bookingsListState.collectAsState().value
			val serviceNumberState = bookingsViewModel.serviceCallState.collectAsState().value
			BookingsScreen(
				bookingsListState = bookingListState,
				selectBooking = { reservationId ->
					navController.navigate(BookingsDetails(reservationId))
				},
				serviceNumberState = serviceNumberState,
				createCall = { toId, cropId ->
					bookingsViewModel.createCall(toId = toId, cropId = cropId)
				},
				clearServiceNumState = bookingsViewModel::clearServiceState,
			)
		}
		
		composable<BookingsDetails> {
			val bookingsViewModel: BookingsViewModel = it.sharedViewModel<BookingsViewModel>(navController)
			val bookingState = bookingsViewModel.getReservationByIdState.collectAsState().value
			val serviceNumberState = bookingsViewModel.serviceCallState.collectAsState().value
			val updateReservationState = bookingsViewModel.updateReservationState.collectAsState().value
			val args = it.toRoute<BookingsDetails>()
			BookingDetailsScreen(
				navController = navController,
				reservationId = args.reservationId,
				getReservationById = { reservationId ->
					bookingsViewModel.getReservationById(reservationId)
				},
				reservationState = bookingState,
				serviceNumberState = serviceNumberState,
				createCall = { toId, cropId ->
					bookingsViewModel.createCall(toId = toId, cropId = cropId)
				},
				clearServiceNumState = bookingsViewModel::clearServiceState,
				cancelBookings = { reservationId ->
					bookingsViewModel.cancelReservation(reservationId)
				},
				updateReservationState = updateReservationState
			)
		}
	}
}

@Serializable
object BookingsListScreen

@Serializable
data class BookingsDetails(
	val reservationId: String
)