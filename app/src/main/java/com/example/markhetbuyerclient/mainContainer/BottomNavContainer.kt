package com.example.markhetbuyerclient.mainContainer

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
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.paging.compose.collectAsLazyPagingItems
import com.example.markhetbuyerclient.bookings.presentation.BookingsScreen
import com.example.markhetbuyerclient.calls.presentation.CallLogScreen
import com.example.markhetbuyerclient.core.presentation.navigation.sharedViewModel
import com.example.markhetbuyerclient.home.presentation.HomeScreen
import com.example.markhetbuyerclient.home.presentation.viewModel.HomeViewModel
import com.example.markhetbuyerclient.mainContainer.presentation.navigation.BookingsScreen
import com.example.markhetbuyerclient.mainContainer.presentation.navigation.BottomNavScreens
import com.example.markhetbuyerclient.mainContainer.presentation.navigation.CallLogScreen
import com.example.markhetbuyerclient.mainContainer.presentation.navigation.HomeScreen
import com.example.markhetbuyerclient.mainContainer.presentation.navigation.ProfileScreen
import com.example.markhetbuyerclient.profile.presentation.ProfileScreen
import com.example.markhetbuyerclient.profile.presentation.state.UpdateDetailState
import com.example.markhetbuyerclient.profile.presentation.viewModel.ProfileViewModel

@Composable
fun BottomNavContainer(it: NavHostController){
	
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
					.fillMaxWidth(),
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
								imageVector = ImageVector.vectorResource(screen.icon),
								contentDescription = screen.name
							)
						},
						label = {
							Text(
								text = screen.name,
								style = MaterialTheme.typography.bodyMedium,
								fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
								color = if (isSelected) MaterialTheme.colorScheme.primary else Color.Gray
							)
						},
						colors = NavigationBarItemDefaults.colors(
							selectedIconColor = MaterialTheme.colorScheme.primary,
							unselectedIconColor = Color.Gray,
							selectedTextColor = MaterialTheme.colorScheme.primary,
							unselectedTextColor = Color.Gray,
							indicatorColor = Color.White
						)
					)
				}
			}
		}
	){ innerPadding ->
		NavHost(
			modifier = Modifier,
			navController = navController,
			startDestination = HomeScreen
		){
			composable<HomeScreen> {entry ->
				val homeViewModel: HomeViewModel = entry.sharedViewModel<HomeViewModel>(navController)
				val cropsFlow = homeViewModel.crops.collectAsState(initial = null).value // Observe the StateFlow
				val cropsPageList = cropsFlow?.collectAsLazyPagingItems()
				val isFirstSession = homeViewModel.isFirstSession.collectAsState().value
				HomeScreen(
					modifier = Modifier
						.padding(innerPadding),
					getFarms = homeViewModel::getCrops,
					cropState = cropsPageList,
					checkFirstSession = homeViewModel::isFirstSession,
					isFirstSession = isFirstSession,
					updatePrice = { variety, price ->
						homeViewModel.updatePrice(price = price, variety = variety)
					},
					priceState = UpdateDetailState(),
					cropType = homeViewModel.cropType,
				)
			}
			
			composable<CallLogScreen> {
				CallLogScreen()
			}
			
			composable<BookingsScreen> {
				BookingsScreen(
					modifier = Modifier
						.padding(innerPadding)
				)
			}
			
			composable<ProfileScreen> {entry ->
				val profileViewModel: ProfileViewModel = entry.sharedViewModel<ProfileViewModel>(navController)
				val mobileState = profileViewModel.updatePhoneNumber.collectAsState()
				val priceState = profileViewModel.updatePrice.collectAsState()
				val languageState = profileViewModel.updateLanguage.collectAsState()
				val buyerDetails = profileViewModel.buyerFlow.value
				ProfileScreen(
					updateMobileNumber = profileViewModel::updateMobileNumber,
					mobileState = mobileState.value,
					updatePrice = { variety, price ->
						profileViewModel.updatePrice(variety = variety, price = price)
				    },
					priceState = priceState.value,
					updateLanguage = profileViewModel::updateLanguage,
					languageState = languageState.value,
					buyerDetails = buyerDetails,
					logout = profileViewModel::logout,
					getBuyerDetails = profileViewModel::getBuyerDetails
				)
			}
		}
	}
}