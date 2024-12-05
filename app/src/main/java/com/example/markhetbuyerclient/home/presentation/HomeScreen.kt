package com.example.markhetbuyerclient.home.presentation

import android.content.pm.PackageManager
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.LocationSearching
import androidx.compose.material.icons.outlined.MyLocation
import androidx.compose.material3.BottomSheetScaffold
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.SheetValue
import androidx.compose.material3.Text
import androidx.compose.material3.rememberBottomSheetScaffoldState
import androidx.compose.material3.rememberStandardBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.example.markhetbuyerclient.home.presentation.components.HomeAppbar
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.rememberMultiplePermissionsState
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.rememberCameraPositionState
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class, ExperimentalPermissionsApi::class)
@Composable
fun HomeScreen(
	modifier: Modifier = Modifier
) {
	val context = LocalContext.current
	
	val sheetState = rememberStandardBottomSheetState(initialValue = SheetValue.Expanded)
	val scaffoldState = rememberBottomSheetScaffoldState(
		bottomSheetState = sheetState
	)
	val bottomSheetOffset = remember { mutableStateOf(0f) }
	val bottomSheetHeight = with(LocalDensity.current) { bottomSheetOffset.value.toDp() }
	
	LaunchedEffect(scaffoldState.bottomSheetState) {
		snapshotFlow { scaffoldState.bottomSheetState.requireOffset() }
			.collect { offset ->
				bottomSheetOffset.value = offset
			}
	}
	val screenHeight = LocalConfiguration.current.screenHeightDp.dp
	
	val permissionFineLocation = android.Manifest.permission.ACCESS_FINE_LOCATION
	val permissionCoarseLocation = android.Manifest.permission.ACCESS_FINE_LOCATION
	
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
	val locationPermission = rememberMultiplePermissionsState(
		listOf(
			android.Manifest.permission.ACCESS_FINE_LOCATION,
			android.Manifest.permission.ACCESS_COARSE_LOCATION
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
	
	BottomSheetScaffold(
		modifier = Modifier
			.fillMaxSize(),
		scaffoldState = scaffoldState,
		sheetPeekHeight = screenHeight * 0.20f,
		sheetContent = {
			Box(
				modifier = Modifier
					.fillMaxWidth()
					.fillMaxHeight(0.76f),
				contentAlignment = Alignment.Center
			) {
				Text(
					text = "bottom Sheet"
				)
			}
		},
		topBar = {
			HomeAppbar(
				modifier = Modifier
					.fillMaxWidth(),
			)
		}
	) {innerPadding ->
		Box(
			modifier = Modifier
				.fillMaxSize()
				.padding(innerPadding)
		){
			MapsScreen(
				cameraPositionState = cameraPositionState,
				isPermissionGranted = locationPermission.allPermissionsGranted,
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
						if (locationPermission.allPermissionsGranted) {
							if (isFineLocationGranted && isCoarseLocationGranted){
								fusedLocationClient.getCurrentLocation(
									Priority.PRIORITY_HIGH_ACCURACY,
									null
								).addOnSuccessListener{location ->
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
					},
					shape = CircleShape,
					containerColor = Color.White,
					contentColor = if (locationPermission.allPermissionsGranted) Color.Black else Color.LightGray,
					content = {
						Icon(
							imageVector = if (isCameraAtCurrentLocation) Icons.Outlined.MyLocation
							else Icons.Outlined.LocationSearching,
							tint = if (isCameraAtCurrentLocation) Color.Blue
							else Color.Black,
							contentDescription = ""
						)
					}
				)
			}
		}
	}
}

private fun isLocationClose(loc1: LatLng, loc2: LatLng, tolerance: Double = 0.0001): Boolean {
	return kotlin.math.abs(loc1.latitude - loc2.latitude) < tolerance &&
		kotlin.math.abs(loc1.longitude - loc2.longitude) < tolerance
}

@Preview
@Composable
private fun HomeScreenPreview() {
	HomeScreen()
}