package enp.oneroot.marketplace.home.presentation

import android.Manifest
import android.app.Activity
import android.content.Context
import android.content.Intent
import android.content.IntentSender
import android.content.pm.PackageManager
import android.location.LocationManager
import android.net.Uri
import android.os.Build
import android.util.Log
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.IntentSenderRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.clevertap.android.sdk.CleverTapAPI
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.rememberMultiplePermissionsState
import com.google.android.gms.common.api.ResolvableApiException
import com.google.android.gms.location.LocationRequest
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.LocationSettingsRequest
import com.google.android.gms.location.Priority
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.rememberCameraPositionState
import com.mixpanel.android.mpmetrics.MixpanelAPI
import enp.oneroot.marketplace.calls.presentation.state.ServiceNumState
import enp.oneroot.marketplace.core.domain.CropTypes
import enp.oneroot.marketplace.core.domain.modal.Buyer
import enp.oneroot.marketplace.core.presentation.components.LoadingOverlay
import enp.oneroot.marketplace.home.domain.modal.Coordinates
import enp.oneroot.marketplace.home.domain.modal.Crop
import enp.oneroot.marketplace.home.presentation.components.HomeAppbar
import enp.oneroot.marketplace.home.presentation.state.BottomSheetType
import enp.oneroot.marketplace.home.presentation.state.FiltersState
import enp.oneroot.marketplace.home.presentation.state.GetCropListState
import enp.oneroot.marketplace.home.presentation.state.GetCropState
import enp.oneroot.marketplace.home.presentation.state.GetDailyPriceState
import enp.oneroot.marketplace.priceControl.presentation.components.PriceChangeDialog
import enp.oneroot.marketplace.profile.presentation.state.UpdateDetailState
import enp.oneroot.marketplace.ui.theme.greySecondary3
import enp.oneroot.marketplace.ui.theme.secondaryColor1
import enp.oneroot.marketplace.ui.theme.secondaryColor2
import enp.oneroot.marketplace.ui.theme.surfaceColor
import kotlinx.coroutines.launch
import org.json.JSONObject
import org.koin.compose.koinInject
import kotlin.math.abs

@RequiresApi(Build.VERSION_CODES.TIRAMISU)
@OptIn(ExperimentalMaterial3Api::class, ExperimentalPermissionsApi::class)
@Composable
fun HomeScreen(
	modifier: Modifier = Modifier,
	buyer: Buyer?,
	cropType: CropTypes,
	checkFirstSession: () -> Unit,
	isFirstSession: Boolean,
	getDailyPrice: () -> Unit,
	dailyPriceState: GetDailyPriceState,
	updatePrice: (String, Double) -> Unit,
	updatedPriceState: UpdateDetailState,
	setCurrentCoordinates: (Coordinates) -> Unit,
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
	clearCallState: () -> Unit,
	coordinates: Coordinates,
	deeplinkCropId: String? = null
) {
	val context = LocalContext.current
	val mixPanel: MixpanelAPI = koinInject()
	val cleverTap: CleverTapAPI = koinInject()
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
			}
	}
	
	val screenHeight = LocalConfiguration.current.screenHeightDp.dp
	
	var priceEditDialog by remember {
		mutableStateOf(false)
	}
	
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
			cropType = cropType,
			buyerId = buyer?.id ?: ""
		)

	}
	LaunchedEffect(dailyPriceState) {
		if (dailyPriceState.success){
//			getDailyPrice()
		}
	}
	LaunchedEffect(updatedPriceState.success) {
		if (updatedPriceState.success){
			getDailyPrice()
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
	val allPermissions = rememberMultiplePermissionsState(
		listOf(
			Manifest.permission.ACCESS_FINE_LOCATION,
			Manifest.permission.ACCESS_COARSE_LOCATION,
			Manifest.permission.POST_NOTIFICATIONS
		)
	)

	val fusedLocationClient = LocationServices.getFusedLocationProviderClient(context)
	var currentLocation by remember { mutableStateOf<LatLng?>(null) }
	val cameraPositionState = rememberCameraPositionState()
	var isCameraAtCurrentLocation by remember { mutableStateOf(true) }
	val coroutineScope = rememberCoroutineScope()
	
	val locationManager = context.getSystemService(Context.LOCATION_SERVICE) as LocationManager
	val isGpsEnabled = locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER)
	fun getLastKnownLocation() {
		fusedLocationClient.lastLocation.addOnSuccessListener { lastLocation ->
			lastLocation?.let {location ->
				val newLatLng = LatLng(location.latitude, location.longitude)
				coroutineScope.launch {
					cameraPositionState.animate(
						update = CameraUpdateFactory.newLatLngZoom(newLatLng, 12f),
						durationMs = 1000
					)
				}
			} ?: Log.e("LocationError", "Last known location is also null")
		}.addOnFailureListener { exception ->
			Log.e("LocationError", "Failed to get last known location: ${exception.message}")
		}
	}
	
	val resolutionLauncher = rememberLauncherForActivityResult(
		contract = ActivityResultContracts.StartIntentSenderForResult()
	) { result ->
		if (result.resultCode == Activity.RESULT_OK) {
			// GPS successfully enabled
			Toast.makeText(context, "GPS enabled", Toast.LENGTH_SHORT).show()
		} else {
			// User denied GPS enable request
			Toast.makeText(context, "GPS is required for this feature", Toast.LENGTH_SHORT).show()
			getLastKnownLocation()
		}
	}
	
	fun requestGPS() {
		val locationRequest = LocationRequest.Builder(Priority.PRIORITY_HIGH_ACCURACY, 1000).build()
		val builder = LocationSettingsRequest.Builder().addLocationRequest(locationRequest)
		val settingsClient = LocationServices.getSettingsClient(context)
		
		settingsClient.checkLocationSettings(builder.build())
			.addOnSuccessListener {
				Toast.makeText(context, "GPS is already enabled", Toast.LENGTH_SHORT).show()
			}
			.addOnFailureListener { exception ->
				if (exception is ResolvableApiException) {
					try {
						resolutionLauncher.launch(
							IntentSenderRequest.Builder(exception.resolution).build()
						)
					} catch (sendEx: IntentSender.SendIntentException) {
						Toast.makeText(context, "Error requesting GPS", Toast.LENGTH_SHORT).show()
					}
				}
			}
	}
	
	fun moveToCurrentLocation(){
		if (allPermissions.allPermissionsGranted) {
			if (!isGpsEnabled) {
				requestGPS()
			}
			
			try {
				fusedLocationClient.getCurrentLocation(Priority.PRIORITY_HIGH_ACCURACY, null)
					.addOnSuccessListener { location ->
						if (location != null) {
							currentLocation = LatLng(location.latitude, location.longitude)
							cameraPositionState.position = CameraPosition.fromLatLngZoom(
								currentLocation ?: LatLng(0.0, 0.0), // Default to (0.0, 0.0) temporarily
								12f
							)
							coroutineScope.launch {
								cameraPositionState.animate(
									update = CameraUpdateFactory.newLatLngZoom(currentLocation!!, 12f),
									durationMs = 1000
								)
								setCurrentCoordinates(
									Coordinates(
										latitude = currentLocation!!.latitude,
										longitude = currentLocation!!.longitude
									)
								)
							}
						} else {
							getLastKnownLocation()
						}
						isCameraAtCurrentLocation = true
					}
					.addOnFailureListener { exception ->
						getLastKnownLocation()
						isCameraAtCurrentLocation = false
					}
			} catch (e: SecurityException) {
			}
		} else {
			allPermissions.launchMultiplePermissionRequest()
		}
	}
	
	LaunchedEffect(Unit) {
		moveToCurrentLocation()
	}
	LaunchedEffect(allPermissions.allPermissionsGranted) {
		moveToCurrentLocation()
	}
	
	LaunchedEffect(cameraPositionState.isMoving) {
		currentLocation?.let { userLocation ->
			val cameraTarget = cameraPositionState.position.target
			Log.d("Location", "isMoving: ${cameraPositionState.isMoving} || ${isLocationClose(userLocation, cameraTarget)}")
			isCameraAtCurrentLocation = isLocationClose(userLocation, cameraTarget)
		}
		Log.d("Location", "isCameraAtCurrentLocation: ${cameraPositionState.position}")
	}
	
	LaunchedEffect(isFirstSession, dailyPriceState) {
		if (isFirstSession && dailyPriceState.success) {
			priceEditDialog = true
		}
	}
	LaunchedEffect(isFirstSession) {
		mixPanel.track("HomePageViewed", JSONObject().apply {
			put("firstSession", isFirstSession)
		})
		cleverTap.pushEvent("HomePage", mapOf(
			"Identity" to "BUYER",
			"firstSession" to isFirstSession
		))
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
			BottomSheetType.CROP_DETAILS
		}
	}
	LaunchedEffect(Unit) {
		snapshotFlow { scaffoldState.bottomSheetState.currentValue }
			.collect{ value ->
				if (value == SheetValue.PartiallyExpanded){
					selectedCropId = ""
					mixPanel.track("MapView")
					cleverTap.pushEvent("MapView", mapOf(
						"Identity" to "BUYER",
					))
				}else {
					mixPanel.track("FarmList")
					cleverTap.pushEvent("FarmList", mapOf(
						"Identity" to "BUYER",
					))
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
			clearCallState()
		}
	}
	LaunchedEffect(serviceNumberState.loading) {
		loadingIndicator = serviceNumberState.loading
	}
	
	LaunchedEffect(deeplinkCropId) {
		deeplinkCropId?.let {
			Log.d("HomeScreen", "DeepLink: ${deeplinkCropId}")
			onCropClick(deeplinkCropId)
		}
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
						.fillMaxHeight(0.50f)
						.clip(RoundedCornerShape(20f)),
					contentAlignment = Alignment.TopEnd
				) {
					if (cropsState != null) {
						if (bottomSheetType == BottomSheetType.FARM_LIST) {
							FarmsList(
								sheetState = sheetState,
								loadNextCrops = getFarms,
								filteredCropsState = filteredCropsState,
								currentLocation = Coordinates(
									latitude = cameraPositionState.position.target.latitude,
									longitude = cameraPositionState.position.target.longitude
								),
								onFarmClick = { cropId ->
									onCropClick(cropId)
									mixPanel.track("FarmDetails", JSONObject().apply {
										put("source", "FarmHolder")
										put("crop", cropType)
									})
									cleverTap.pushEvent("FarmDetails", mapOf(
										"Identity" to "BUYER",
										"source" to "FarmHolder",
										"crop" to cropType
									))
								},
								loading = cropsState.isLoading,
								createCall = { farmerId, cropId ->
									createCall(farmerId, cropId)
									mixPanel.track("Call", JSONObject().apply {
										put("source", "FarmHolder")
										put("crop", cropType)
									})
									cleverTap.pushEvent("Call", mapOf(
										"Identity" to "BUYER",
										"source" to "FarmHolder",
										"crop" to cropType
									))
								},
							)
						} else {
							mixPanel.track("FarmDetails", JSONObject().apply {
								put("source", "MapMarker")
								put("crop", cropType)
							})
							cleverTap.pushEvent("FarmDetails", mapOf(
								"Identity" to "BUYER",
								"source" to "MapMarker",
								"crop" to cropType
							))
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
								clearServiceNumState = clearCallState,
							)
						}
					}
				}
			},
			sheetDragHandle = {
				BottomSheetDefaults.DragHandle(
					color = secondaryColor2,
				)
			},
			topBar = {
				Log.d("HomeScreen", "Filters: $filtersState")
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
					.clickable {
						coroutineScope.launch {
							sheetState.partialExpand()
						}
					}
					.fillMaxSize()
			) {
				MapsScreen(
					modifier = Modifier,
					cameraPositionState = cameraPositionState,
					isPermissionGranted = allPermissions.allPermissionsGranted,
					filteredCropsState = filteredCropsState,
					onMarkerSelected = { selectedCrop ->
						selectedCropId = selectedCrop
						coroutineScope.launch {
							sheetState.expand()
						}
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
							moveToCurrentLocation()
						},
						shape = CircleShape,
						containerColor = Color.White,
						contentColor = greySecondary3,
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

@RequiresApi(Build.VERSION_CODES.TIRAMISU)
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
		clearCallState = TODO(),
		buyer = TODO(),
		coordinates = Coordinates(),
		setCurrentCoordinates = TODO(),
		deeplinkCropId = TODO(),
	)
}