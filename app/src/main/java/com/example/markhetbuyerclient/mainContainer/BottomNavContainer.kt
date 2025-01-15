package com.example.markhetbuyerclient.mainContainer

import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.markhetbuyerclient.R
import com.example.markhetbuyerclient.bookings.presentation.navigation.bookingsNavGraph
import com.example.markhetbuyerclient.calls.presentation.CallLogScreen
import com.example.markhetbuyerclient.calls.presentation.navigation.callNavGraph
import com.example.markhetbuyerclient.core.presentation.navigation.AuthenticationGraph
import com.example.markhetbuyerclient.core.presentation.navigation.sharedViewModel
import com.example.markhetbuyerclient.home.presentation.navigation.homeNavGraph
import com.example.markhetbuyerclient.mainContainer.presentation.navigation.BottomNavScreens
import com.example.markhetbuyerclient.mainContainer.presentation.navigation.CallLogScreen
import com.example.markhetbuyerclient.mainContainer.presentation.navigation.HomeNavGraph
import com.example.markhetbuyerclient.mainContainer.presentation.navigation.MainContainer
import com.example.markhetbuyerclient.mainContainer.presentation.navigation.ProfileScreen
import com.example.markhetbuyerclient.profile.presentation.ProfileScreen
import com.example.markhetbuyerclient.profile.presentation.viewModel.ProfileViewModel
import com.example.markhetbuyerclient.ui.theme.greyPrimary1
import com.example.markhetbuyerclient.ui.theme.greySecondary2
import com.example.markhetbuyerclient.ui.theme.secondaryColor1
import com.example.markhetbuyerclient.ui.theme.surfaceColor

@RequiresApi(Build.VERSION_CODES.TIRAMISU)
@Composable
fun BottomNavContainer(parentNavHost: NavHostController){
	val context = LocalContext.current
	
	fun getTabName(name: String): String{
		return when (name){
			"Home" -> context.getString(R.string.home)
			"Calls" -> context.getString(R.string.calls)
			"Bookings" -> context.getString(R.string.bookings)
			"Me" -> context.getString(R.string.me)
			else -> ""
		}
	}
	
	val TAG = "BottomNavContainer"
	val bottomNavScreenList = listOf(
		BottomNavScreens.Home,
		BottomNavScreens.Calls,
		BottomNavScreens.Bookings,
		BottomNavScreens.Profile
	)
	val navController = rememberNavController()
	Scaffold(
		bottomBar = {
			NavigationBar(
				modifier = Modifier
					.fillMaxWidth()
					.shadow(
						elevation = 10.dp,
						clip = true,
						ambientColor = greyPrimary1
					),
				containerColor = surfaceColor,
			) {
				val entry by navController.currentBackStackEntryAsState()
				val currentDestination = entry?.destination
				bottomNavScreenList.forEachIndexed { index, screen ->
					val isSelected = currentDestination?.hierarchy?.any { it.route == screen.route::class.qualifiedName } == true
					NavigationBarItem(
						selected = isSelected,
						onClick = {
							navController.navigate(screen.route) {
								popUpTo(navController.graph.findStartDestination().id) {
									saveState = true
								}
								launchSingleTop = true
								restoreState = true
							}
						},
						icon = {
							Icon(
								imageVector = ImageVector.vectorResource(if (isSelected) screen.selectedIcon else screen.unselectedIcon),
								contentDescription = screen.name
							)
						},
						label = {
							Text(
								text = getTabName(screen.name),
								style = MaterialTheme.typography.titleSmall,
								fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
							)
						},
						colors = NavigationBarItemDefaults.colors(
							selectedIconColor = secondaryColor1,
							unselectedIconColor = greySecondary2,
							selectedTextColor = secondaryColor1,
							unselectedTextColor = greySecondary2,
							indicatorColor = surfaceColor
						)
					)
				}
			}
		}
	){ innerPadding ->
		Box (
			modifier = Modifier
				.padding(bottom = innerPadding.calculateBottomPadding())
		){
			NavHost(
				modifier = Modifier,
				navController = navController,
				startDestination = HomeNavGraph
			) {
				homeNavGraph(navController)
				
				callNavGraph(navController)
			
				bookingsNavGraph(navController)
				
				composable<ProfileScreen> { entry ->
					val profileViewModel: ProfileViewModel =
						entry.sharedViewModel<ProfileViewModel>(navController)
					val languageState = profileViewModel.updateLanguage.collectAsState()
					val buyerDetails = profileViewModel.buyerFlow.value
					val logoutState = profileViewModel.logoutState.collectAsState().value
					val dailyPriceState = profileViewModel.getDailyPrice.collectAsState().value
					val updateDetailState = profileViewModel.updatePrice.collectAsState().value
					LaunchedEffect(logoutState) {
						if (logoutState.success){
							Log.d(TAG, "logout: success")
							parentNavHost.navigate(AuthenticationGraph){
								popUpTo(MainContainer){
									inclusive = true
								}
							}
						}
					}
					
					ProfileScreen(
						toBookings = {
							navController.navigate(bottomNavScreenList[2].route) {
								popUpTo(navController.graph.findStartDestination().id) {
									saveState = true
								}
								launchSingleTop = true
								restoreState = true
							}
						},
						cropType = profileViewModel.cropType,
						dailyPriceState = dailyPriceState,
						updatePrice = { variety, price ->
							profileViewModel.updatePrice(price = price, variety = variety)
						},
						updatedPriceState = updateDetailState,
						updateLanguage = profileViewModel::updateLanguage,
						languageState = languageState.value,
						buyerDetails = buyerDetails,
						logout = {
							profileViewModel.logout(context)
						 },
						getBuyerDetails = profileViewModel::getBuyerDetails
					)
				}
			}
		}
	}
}