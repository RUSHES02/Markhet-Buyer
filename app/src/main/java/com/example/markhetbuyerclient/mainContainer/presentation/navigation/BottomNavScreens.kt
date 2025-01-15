package com.example.markhetbuyerclient.mainContainer.presentation.navigation

import kotlinx.serialization.Serializable
import com.example.markhetbuyerclient.R

@Serializable
sealed class BottomNavScreens<T>(
	val name: String,
	val selectedIcon: Int,
	val unselectedIcon: Int,
	val route: T
) {
	@Serializable
	data object Home: BottomNavScreens<HomeNavGraph>(
		name = "Home",
		unselectedIcon = R.drawable.ic_outline_home,
		selectedIcon = R.drawable.ic_filled_home,
		route = HomeNavGraph,
	)
	
	@Serializable
	data object Calls: BottomNavScreens<CallNavGraph>(
		name = "Calls",
		unselectedIcon = R.drawable.ic_outline_call,
		selectedIcon = R.drawable.ic_filled_call,
		route = CallNavGraph
	)
	
	@Serializable
	data object Bookings: BottomNavScreens<BookingsNavGraph>(
		name = "Bookings",
		unselectedIcon = R.drawable.ic_outline_booking,
		selectedIcon = R.drawable.ic_filled_booking,
		route = BookingsNavGraph
	)
	
	@Serializable
	data object Profile: BottomNavScreens<ProfileNavGraph>(
		name = "Me",
		unselectedIcon = R.drawable.ic_outline_me,
		selectedIcon = R.drawable.ic_filled_me,
		route = ProfileNavGraph
	)
}