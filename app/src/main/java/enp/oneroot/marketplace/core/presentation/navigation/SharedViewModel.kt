package enp.oneroot.marketplace.core.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.lifecycle.ViewModel
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavHostController
import org.koin.androidx.compose.navigation.koinNavViewModel

/**
 * Retrieves a shared [ViewModel] instance associated with a parent navigation graph.
 *
 * This function is designed to be used within a Compose navigation context where
 * ViewModels need to be shared between destinations within the same navigation graph.
 * It leverages Koin's navigation integration to achieve this.
 *
 * The function first determines the route of the parent navigation graph of the current destination.
 * If there is no parent route, it falls back to providing a regular ViewModel instance tied
 * to the current NavBackStackEntry using [koinNavViewModel].
 *
 * If a parent route is identified, the function then retrieves the corresponding
 * [NavBackStackEntry] for that parent graph. This parent entry is then used as the
 * [ViewModelStoreOwner] when creating the ViewModel, ensuring that the ViewModel is
 * scoped to the parent graph and can be shared across all its destinations.
 *
 * @param navController The [NavHostController] instance used for navigation.
 * @return A [ViewModel] instance of type [T] shared within the parent navigation graph.
 * @throws IllegalStateException if no parent nav graph is found and the Koin viewModel retrieval fails.
 *
 * @sample
 * ```
 *  // Example usage within a composable that is part of a navigation graph
 *  @Composable
 *  fun MyScreen(navController: NavHostController, navBackStackEntry: NavBackStackEntry) {
 *      val mySharedViewModel = navBackStackEntry.sharedViewModel<MyViewModel>(navController)
 *      // Use mySharedViewModel here
 *  }
 *
 * //Example Navigation set up
 * NavHost(navController, startDestination = "parent_route") {
 *      navigation(startDestination = "child_route1", route = "parent_route") {
 *          composable("child_route1") { entry ->
 *              MyScreen(navController = navController, navBackStackEntry = entry)
 *          }
 *          composable("child_route2"){ entry ->
 *              MyScreen(navController = navController, navBackStack */
@Composable
inline fun <reified T : ViewModel> NavBackStackEntry.sharedViewModel(
	navController: NavHostController,
): T {
	val navGraphRoute = destination.parent?.route ?: return koinNavViewModel()
	val parentEntry = remember( this) {
		navController.getBackStackEntry(navGraphRoute)
	}
	return koinNavViewModel(viewModelStoreOwner = parentEntry)
}