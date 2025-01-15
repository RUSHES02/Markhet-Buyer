package com.example.markhetbuyerclient.home.presentation

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.LocationSearching
import androidx.compose.material.icons.outlined.MyLocation
import androidx.compose.material3.BottomSheetDefaults
import androidx.compose.material3.BottomSheetScaffold
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.SheetValue
import androidx.compose.material3.rememberBottomSheetScaffoldState
import androidx.compose.material3.rememberStandardBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.example.markhetbuyerclient.calls.presentation.state.ServiceNumState
import com.example.markhetbuyerclient.core.domain.CropTypes
import com.example.markhetbuyerclient.core.presentation.components.LoadingOverlay
import com.example.markhetbuyerclient.home.domain.modal.Crop
import com.example.markhetbuyerclient.home.presentation.components.HomeAppbar
import com.example.markhetbuyerclient.home.presentation.state.BottomSheetType
import com.example.markhetbuyerclient.home.presentation.state.FiltersState
import com.example.markhetbuyerclient.home.presentation.state.GetCropListState
import com.example.markhetbuyerclient.home.presentation.state.GetCropState
import com.example.markhetbuyerclient.home.presentation.state.GetDailyPriceState
import com.example.markhetbuyerclient.priceControl.presentation.components.PriceChangeDialog
import com.example.markhetbuyerclient.profile.presentation.state.UpdateDetailState
import com.example.markhetbuyerclient.ui.theme.greySecondary3
import com.example.markhetbuyerclient.ui.theme.secondaryColor1
import com.example.markhetbuyerclient.ui.theme.secondaryColor2
import com.example.markhetbuyerclient.ui.theme.surfaceColor
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.rememberMultiplePermissionsState
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.rememberCameraPositionState
import com.mixpanel.android.mpmetrics.MixpanelAPI
import kotlinx.coroutines.launch
import org.json.JSONObject
import org.koin.compose.koinInject
import org.slf4j.MDC.put
import kotlin.math.abs

@RequiresApi(Build.VERSION_CODES.TIRAMISU)
@OptIn(ExperimentalMaterial3Api::class, ExperimentalPermissionsApi::class)
@Composable
fun HomeScreen(
	modifier: Modifier = Modifier,
	cropType: CropTypes,
	checkFirstSession:() -> Unit,
	isFirstSession: Boolean,
	getDailyPrice: () -> Unit,
	dailyPriceState: GetDailyPriceState,
	updatePrice: (String, Double) -> Unit,
	updatedPriceState: UpdateDetailState,
	getFarms: () -> Unit,
	cropsState: GetCropListState<Crop>,
	filteredCropsState: GetCropListState<Crop>,
	setHarvestedFilter: (Boolean) -> Unit,
	setVerifiedFilter: (Boolean) -> Unit,
	applyFilters: () -> Unit,
	filtersState: FiltersState,
	toFilterPage: () -> Unit,
	getCropById: (String) -> Unit,
	selectedCropState: GetCropState<Crop>,
	onCropClick: (String) -> Unit,
	goToReservation: (String) -> Unit,
	serviceNumberState: ServiceNumState,
	createCall: (String, String) -> Unit,
	clearServiceNumState: () -> Unit
) {
	val TAG = "HomeScreen"
	val context = LocalContext.current
	val mixPanel: MixpanelAPI = koinInject()

	val sheetState = rememberStandardBottomSheetState(
		initialValue = SheetValue.Expanded,
		skipHiddenState = false,
		confirmValueChange = { newState ->
			newState != SheetValue.Hidden
		}
	)
	val scaffoldState = rememberBottomSheetScaffoldState(
		bottomSheetState = sheetState
	)
	var bottomSheetOffset by remember { mutableFloatStateOf(0f) }
	val bottomSheetHeight = with(LocalDensity.current) { bottomSheetOffset.toDp() }
	
	LaunchedEffect(scaffoldState.bottomSheetState) {
		snapshotFlow { scaffoldState.bottomSheetState.requireOffset() }
			.collect { offset ->
				bottomSheetOffset = offset
				
			}
//		Log.d(TAG, "sheetOffset: ${scaffoldState.bottomSheetState.currentValue}")
		snapshotFlow { scaffoldState.bottomSheetState }
			.collect{ value ->
				Log.d(TAG, "sheetOffset: $value")
			}
	}
	
	val screenHeight = LocalConfiguration.current.screenHeightDp.dp
	
	var priceEditDialog by remember {
		mutableStateOf(false)
	}
	val focusRequester = remember { FocusRequester() }
	
	if(priceEditDialog){
		PriceChangeDialog(
			onDismiss = {
				priceEditDialog = false
				checkFirstSession()
			},
			updatePrice = { variety, price ->
				updatePrice(variety, price)
			},
			priceState = updatedPriceState,
			priceObjectList = dailyPriceState.priceList,
//			focusRequester = focusRequester,
			cropType = cropType
		)
//		LaunchedEffect(Unit) {
//			focusRequester.requestFocus()
//		}
	}
	LaunchedEffect(dailyPriceState) {
		if (dailyPriceState.success){
//			getDailyPrice()
			Log.d(TAG, "updatedDailyPrice: ${dailyPriceState.priceList}")
		}
	}
	
	val permissionFineLocation = Manifest.permission.ACCESS_FINE_LOCATION
	val permissionCoarseLocation = Manifest.permission.ACCESS_FINE_LOCATION
	val permissionNotification = Manifest.permission.POST_NOTIFICATIONS
	
	var isFineLocationGranted by remember {
		mutableStateOf(
			ContextCompat.checkSelfPermission(context, permissionFineLocation) == PackageManager.PERMISSION_GRANTED
		)
	}
	var isCoarseLocationGranted by remember {
		mutableStateOf(
			ContextCompat.checkSelfPermission(context, permissionCoarseLocation) == PackageManager.PERMISSION_GRANTED
		)
	}
	var isPostNotificationGranted by remember {
		mutableStateOf(
			ContextCompat.checkSelfPermission(context, permissionNotification) == PackageManager.PERMISSION_GRANTED
		)
	}
	val locationPermission = rememberMultiplePermissionsState(
		listOf(
			Manifest.permission.ACCESS_FINE_LOCATION,
			Manifest.permission.ACCESS_COARSE_LOCATION
		)
	)
	val notificationPermission = rememberMultiplePermissionsState(
		listOf(
			Manifest.permission.POST_NOTIFICATIONS
		)
	)
	val fusedLocationClient = LocationServices.getFusedLocationProviderClient(context)
	var currentLocation by remember { mutableStateOf<LatLng?>(null) }
	val cameraPositionState = rememberCameraPositionState()
	var isCameraAtCurrentLocation by remember { mutableStateOf(true) }
	val coroutineScope = rememberCoroutineScope()
	
	LaunchedEffect(locationPermission.allPermissionsGranted) {
		if (locationPermission.allPermissionsGranted) {
			fusedLocationClient.getCurrentLocation(
				Priority.PRIORITY_HIGH_ACCURACY,
				null
			).addOnSuccessListener { location ->
				if (location != null) {
					currentLocation = LatLng(location.latitude, location.longitude)
					cameraPositionState.position = CameraPosition.fromLatLngZoom(
						currentLocation ?: LatLng(0.0, 0.0), // Default to (0.0, 0.0) temporarily
						12f
					)
					coroutineScope.launch {
						cameraPositionState.animate(
							CameraUpdateFactory.newLatLngZoom(currentLocation!!, 12f),
							durationMs = 1000
						)
					}
					isCameraAtCurrentLocation = true
				}
			}
		}
	}
	
	LaunchedEffect(cameraPositionState.isMoving) {
		currentLocation?.let { userLocation ->
			val cameraTarget = cameraPositionState.position.target
			isCameraAtCurrentLocation = isLocationClose(userLocation, cameraTarget)
		}
	}
	
	LaunchedEffect(Unit) {
		if (notificationPermission.allPermissionsGranted) {
			if (!isPostNotificationGranted){
				notificationPermission.launchMultiplePermissionRequest()
			}
		}
		
		if (locationPermission.allPermissionsGranted) {
			if (isFineLocationGranted && isCoarseLocationGranted){
				fusedLocationClient.getCurrentLocation(
					Priority.PRIORITY_HIGH_ACCURACY,
					null
				).addOnSuccessListener{ location ->
					if (location != null) {
						val newLatLng = LatLng(location.latitude, location.longitude)
						coroutineScope.launch {
							cameraPositionState.animate(
								CameraUpdateFactory.newLatLngZoom(newLatLng, 12f),
								durationMs = 1000
							)
						}
						isCameraAtCurrentLocation = true
					}
				}
			}
		}else{
			locationPermission.launchMultiplePermissionRequest()
		}
	}
	
	LaunchedEffect(isFirstSession, dailyPriceState) {
		if (isFirstSession && dailyPriceState.success) {
			priceEditDialog = true
			mixPanel.track("Page", JSONObject().apply {
				put("name", "Home")
				put("firstSession", true)
			})
		}
	}
	LaunchedEffect(isFirstSession) {
		if (isFirstSession){
			mixPanel.track("Page", JSONObject().apply {
				put("name", "Home")
				put("firstSession", true)
			})
		}else {
			mixPanel.track("Page", JSONObject().apply {
				put("name", "Home")
				put("firstSession", false)
			})
		}
	}
	
	var bottomSheetType by remember {
		mutableStateOf(BottomSheetType.FARM_LIST)
	}
	var selectedCropId by remember {
		mutableStateOf("")
	}
	LaunchedEffect(selectedCropId) {
		bottomSheetType = if (selectedCropId == ""){
			BottomSheetType.FARM_LIST
		}else{
			BottomSheetType.FARM_DETAILS
		}
	}
	LaunchedEffect(Unit) {
		snapshotFlow { scaffoldState.bottomSheetState.currentValue }
			.collect{ value ->
				Log.d(TAG, "sheetOffset: $value")
				if (value == SheetValue.PartiallyExpanded){
					selectedCropId = ""
					mixPanel.track("Page", JSONObject().apply {
						put("name", "MapView")
					})
				}else {
					mixPanel.track("Page", JSONObject().apply {
						put("name", "FarmList")
					})
				}
//				if (value == SheetValue.Hidden){
//					sheetState.partialExpand()
//				}
			}
	}
	
	var loadingIndicator by remember {
		mutableStateOf(false)
	}
	var serviceNumber by remember(serviceNumberState) {
		mutableStateOf(serviceNumberState.data)
	}
	LaunchedEffect(serviceNumberState) {
		if (serviceNumberState.success) {
			serviceNumber = serviceNumberState.data
			val dialIntent = Intent(Intent.ACTION_DIAL).apply {
				data = Uri.parse("tel:$serviceNumber")
			}
			context.startActivity(dialIntent)
			clearServiceNumState()
		}
	}
	LaunchedEffect(serviceNumberState.loading) {
		loadingIndicator = serviceNumberState.loading
	}
	
	Box {
		BottomSheetScaffold(
			modifier = Modifier
				.fillMaxSize()
				.background(secondaryColor2),
			scaffoldState = scaffoldState,
			sheetPeekHeight = screenHeight * 0.20f,
			sheetContainerColor = surfaceColor,
			sheetContent = {
				Box(
					modifier = Modifier
						.fillMaxWidth()
						.fillMaxHeight(0.70f)
						.clip(RoundedCornerShape(20f)),
					contentAlignment = Alignment.TopEnd
				) {
					if (cropsState != null) {
						if (bottomSheetType == BottomSheetType.FARM_LIST) {
							FarmsList(
								sheetState = sheetState,
								loadNextCrops = getFarms,
								filteredCropsState = filteredCropsState,
								onFarmClick = { cropId ->
									onCropClick(cropId)
									mixPanel.track("Page", JSONObject().apply {
										put("name", "FarmDetails")
										put("source", "FarmHolder")
									})
								},
								loading = cropsState.isLoading,
								createCall = { farmerId, cropId ->
									createCall(farmerId, cropId)
									mixPanel.track("Call", JSONObject().apply {
										put("source", "FarmHolder")
									})
								},
							)
						} else {
							mixPanel.track("Page", JSONObject().apply {
								put("name", "FarmDetails")
								put("source", "MapMarker")
							})
							FarmPage(
								modifier = Modifier,
								id = selectedCropId,
								getCropById = { id ->
									getCropById(id)
								},
								cropState = selectedCropState,
								goToReservation = {
									goToReservation(selectedCropId)
								},
								serviceNumberState = serviceNumberState,
								createCall = { toId, cropId ->
									createCall(toId, cropId)
								},
								clearServiceNumState = clearServiceNumState,
							)
						}
					}
				}
			},
			sheetDragHandle = {
				BottomSheetDefaults.DragHandle(
					color = secondaryColor2
				)
			},
			topBar = {
				HomeAppbar(
					modifier = Modifier
						.fillMaxWidth(),
					dailyPriceState = dailyPriceState,
					priceChange = {
						priceEditDialog = true
					},
					onHarvestFilter = { selected ->
						setHarvestedFilter(selected)
						applyFilters()
					},
					onVerifiedFilter = { selected ->
						setVerifiedFilter(selected)
						applyFilters()
					},
					toFilterPage = {
						toFilterPage()
					},
					filterState = filtersState,
					cropType = cropType
				)
			}
		) { innerPadding ->
			Box(
				modifier = Modifier
					.fillMaxSize()
			) {
				MapsScreen(
					modifier = Modifier,
					cameraPositionState = cameraPositionState,
					isPermissionGranted = locationPermission.allPermissionsGranted,
					filteredCropsState = filteredCropsState,
					onMarkerSelected = { selectedCrop ->
						Log.d(
							TAG,
							"onMarkerSelected: ${scaffoldState.bottomSheetState.currentValue}"
						)
						selectedCropId = selectedCrop
						coroutineScope.launch {
							sheetState.expand()
							Log.d(
								TAG,
								"onMarkerSelected: ${scaffoldState.bottomSheetState.currentValue}"
							)
						}
						Log.d(TAG, "onMarkerSelected: $selectedCrop")
					},
					cropType = cropType
				)
				
				Row(
					modifier = Modifier
						.fillMaxWidth()
						.offset(y = (bottomSheetHeight - 170.dp))
						.padding(horizontal = 16.dp),
					horizontalArrangement = Arrangement.End,
					verticalAlignment = Alignment.Bottom
				) {
					FloatingActionButton(
						onClick = {
							coroutineScope.launch {
								sheetState.partialExpand()
							}
							if (locationPermission.allPermissionsGranted) {
								if (isFineLocationGranted && isCoarseLocationGranted) {
									fusedLocationClient.getCurrentLocation(
										Priority.PRIORITY_HIGH_ACCURACY,
										null
									).addOnSuccessListener { location ->
										if (location != null) {
											val newLatLng =
												LatLng(location.latitude, location.longitude)
											coroutineScope.launch {
												cameraPositionState.animate(
													CameraUpdateFactory.newLatLngZoom(
														newLatLng,
														12f
													),
													durationMs = 1000
												)
											}
											isCameraAtCurrentLocation = true
										}
									}
								}
							} else {
								locationPermission.launchMultiplePermissionRequest()
							}
						},
						shape = CircleShape,
						containerColor = Color.White,
						contentColor = if (locationPermission.allPermissionsGranted) Color.Black else greySecondary3,
						content = {
							Icon(
								imageVector = if (isCameraAtCurrentLocation) Icons.Outlined.MyLocation
								else Icons.Outlined.LocationSearching,
								tint = if (isCameraAtCurrentLocation) secondaryColor1
								else Color.Black,
								contentDescription = ""
							)
						}
					)
				}
			}
		}
		LoadingOverlay(isLoading = loadingIndicator)
	}
}

private fun isLocationClose(loc1: LatLng, loc2: LatLng, tolerance: Double = 0.0001): Boolean {
	return abs(loc1.latitude - loc2.latitude) < tolerance &&
		abs(loc1.longitude - loc2.longitude) < tolerance
}

@Preview
@Composable
private fun HomeScreenPreview() {
	HomeScreen(
		getFarms = {},
		modifier = TODO(),
		isFirstSession = TODO(),
		updatePrice = TODO(),
		updatedPriceState = TODO(),
		cropType = TODO(),
		setHarvestedFilter = { },
		setVerifiedFilter = { },
		filtersState = TODO(),
		applyFilters = { },
		toFilterPage = { },
		cropsState = TODO(),
		filteredCropsState = TODO(),
		getCropById = TODO(),
		selectedCropState = TODO(),
		onCropClick = { },
		goToReservation = TODO(),
		dailyPriceState = TODO(),
		getDailyPrice = TODO(),
		checkFirstSession = TODO(),
		serviceNumberState = TODO(),
		createCall = TODO(),
		clearServiceNumState = TODO(),
	)
}