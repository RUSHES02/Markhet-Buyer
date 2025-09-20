package enp.oneroot.marketplace.mainContainer

import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import enp.oneroot.marketplace.R
import enp.oneroot.marketplace.calls.presentation.navigation.callNavGraph
import enp.oneroot.marketplace.core.data.fcm.NotificationRoutes
import enp.oneroot.marketplace.core.presentation.utils.getCropName
import enp.oneroot.marketplace.core.presentation.utils.getCropType
import enp.oneroot.marketplace.home.presentation.navigation.homeNavGraph
import enp.oneroot.marketplace.mainContainer.presentation.navigation.BottomNavScreens
import enp.oneroot.marketplace.mainContainer.presentation.navigation.HomeNavGraph
import enp.oneroot.marketplace.mainContainer.presentation.navigation.OrdersNavGraph
import enp.oneroot.marketplace.marketPrices.presentation.navigation.ratesNavGraph
import enp.oneroot.marketplace.orders.presentation.navigation.ordersNavGraph
import enp.oneroot.marketplace.profile.presentation.navigation.profileNavGraph
import enp.oneroot.marketplace.ui.theme.accentColor1
import enp.oneroot.marketplace.ui.theme.greyPrimary1
import enp.oneroot.marketplace.ui.theme.greyPrimary2
import enp.oneroot.marketplace.ui.theme.greySecondary2
import enp.oneroot.marketplace.ui.theme.secondaryColor1
import enp.oneroot.marketplace.ui.theme.secondaryColor2
import enp.oneroot.marketplace.ui.theme.secondaryColor2Trans1
import enp.oneroot.marketplace.ui.theme.surfaceColor

@RequiresApi(Build.VERSION_CODES.TIRAMISU)
@Composable
fun BottomNavContainer(
	parentNavHost: NavHostController,
	cropId: String? = null,
	cropName: String? = null,
    orderId: String? = null,
	notificationRoute: NotificationRoutes? = null
){
	val context = LocalContext.current
	
	fun getTabName(name: String): String{
		return when (name){
			"Home" -> context.getString(R.string.home)
			"Calls" -> context.getString(R.string.calls)
//			"Bookings" -> context.getString(R.string.bookings)
			"Rates" -> context.getString(R.string.rates)
			"Me" -> context.getString(R.string.me)
			else -> ""
		}
	}
	
	val bottomNavScreenList = listOf(
		BottomNavScreens.Home,
		BottomNavScreens.Calls,
//		BottomNavScreens.Bookings,
		BottomNavScreens.Rates,
		BottomNavScreens.Profile
	)
	val navController = rememberNavController()
	LaunchedEffect(navController) {
		navController.addOnDestinationChangedListener { controller, destination, arguments ->
			Log.d("BottomNav", "BackStack: ${destination.route}")
		}
	}
	var navBarVisible by remember { mutableStateOf(true) }
	
	Scaffold(
		bottomBar = {
			if (navBarVisible) {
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
						val isSelected =
							currentDestination?.hierarchy?.any { it.route == screen.route::class.qualifiedName } == true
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

                    val isOrderSelected =
                        currentDestination?.hierarchy?.any { it.route == OrdersNavGraph::class.qualifiedName } == true
                    Box(
                        modifier = Modifier
                            .shadow(elevation = 5.dp)
                    ) {
                        Text(
                            modifier = Modifier
                                .clip(
                                    RoundedCornerShape(
                                        topStart = 20.0f,
                                        bottomStart = 20.0f,
                                    )
                                )
                                .background(
                                    if (isOrderSelected) secondaryColor2
                                    else accentColor1
                                )
                                .clickable{
                                    navController.navigate(OrdersNavGraph){
                                        popUpTo(navController.graph.findStartDestination().id) {
                                            saveState = true
                                        }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                }
                                .padding(8.dp),
                            text = stringResource(R.string.orders),
                            style = MaterialTheme.typography.titleSmall.copy(fontStyle = FontStyle.Italic),
                            color = greyPrimary2,
                            fontWeight = FontWeight.Bold,
                        )
                    }
				}
			}
		}
	){ innerPadding ->
		Box (
			modifier = Modifier
				.padding(innerPadding)
		){
			LaunchedEffect(navController) {
				when (notificationRoute) {
					NotificationRoutes.HOME -> {
//						navController.navigate(bottomNavScreenList[0].route) {
//							popUpTo(navController.graph.findStartDestination().id) {
//								saveState = true
//							}
//							launchSingleTop = true
//							restoreState = true
//						}
					}
					NotificationRoutes.CALLS -> {
						navController.navigate(bottomNavScreenList[1].route) {
							popUpTo(navController.graph.findStartDestination().id) {
								saveState = true
							}
							launchSingleTop = true
							restoreState = true
						}
					}

					NotificationRoutes.PRICE -> {
						navController.navigate(bottomNavScreenList[2].route) {
							popUpTo(navController.graph.findStartDestination().id) {
								saveState = true
							}
							launchSingleTop = true
							restoreState = true
						}
					}

					NotificationRoutes.BOOKINGS -> {

					}
					NotificationRoutes.PROFILE -> {
						navController.navigate(bottomNavScreenList[3].route) {
							popUpTo(navController.graph.findStartDestination().id) {
								saveState = true
							}
							launchSingleTop = true
							restoreState = true
						}
					}

                    NotificationRoutes.ORDER -> {
                        navController.navigate(OrdersNavGraph) {
                            popUpTo(navController.graph.findStartDestination().id) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
					null -> {}
				}
			}

			NavHost(
				modifier = Modifier,
				navController = navController,
				startDestination = HomeNavGraph
			) {
				Log.d("BottomNavGraph", "DeepLink: $cropId")
				homeNavGraph(
					navController = navController,
					cropId = cropId,
					cropType = if (cropName == null) null else getCropType(cropName),
					notificationRoute = notificationRoute,
					showBottomBar = {
						navBarVisible = it
					}
				)
				
				callNavGraph(
					navController = navController,
					notificationRoute = notificationRoute
				)
			
//				bookingsNavGraph(
//					navController = navController,
//					notificationRoute = notificationRoute,
//					showBottomBar = {
//						navBarVisible = it
//					}
//				)

				ratesNavGraph(
					navController = navController,
					notificationRoute = notificationRoute,
					showBottomBar = {
						navBarVisible = it
					}
				)
				
				profileNavGraph(
					navController = navController,
					parentNavHost = parentNavHost,
					notificationRoute = notificationRoute,
					toPriceScreen = {
						navController.navigate(bottomNavScreenList[2].route) {
							popUpTo(navController.graph.findStartDestination().id) {
								saveState = true
							}
							launchSingleTop = true
							restoreState = true
						}
					},
					showBottomBar = {
						navBarVisible = it
					}
				)

                ordersNavGraph(
                    navController = navController,
                    notificationRoute = notificationRoute,
                    orderIds = orderId,
                    showBottomBar = {
                        navBarVisible = it
                    }
                )
			}
		}
	}
}