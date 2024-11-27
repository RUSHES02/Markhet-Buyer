package com.example.markhetbuyerclient.core.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.lifecycle.ViewModel
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavHostController
import org.koin.androidx.compose.navigation.koinNavViewModel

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