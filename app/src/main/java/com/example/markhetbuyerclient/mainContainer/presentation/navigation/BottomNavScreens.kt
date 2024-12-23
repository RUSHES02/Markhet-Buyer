package com.example.markhetbuyerclient.mainContainer.presentation.navigation

import kotlinx.serialization.Serializable
import com.example.markhetbuyerclient.R

@Serializable
sealed class BottomNavScreens<T>(
	val name: String,
	val icon: Int,
	val route: T
) {
	@Serializable
	data object Home: BottomNavScreens<HomeNavGraph>(name = "Home", icon = R.drawable.ic_home, route = HomeNavGraph)
	
	@Serializable
	data object Calls: BottomNavScreens<CallLogScreen>(name = "Calls", icon = R.drawable.ic_call, route = CallLogScreen)
	
	@Serializable
	data object Bookings: BottomNavScreens<BookingsNavGraph>(name = "Bookings", icon = R.drawable.ic_bookings, route = BookingsNavGraph)
	
	@Serializable
	data object Profile: BottomNavScreens<ProfileScreen>(name = "Me", icon = R.drawable.ic_profile, route = ProfileScreen)
}