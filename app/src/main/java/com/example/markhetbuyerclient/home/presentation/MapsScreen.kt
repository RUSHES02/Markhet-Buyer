package com.example.markhetbuyerclient.home.presentation

import android.util.Log
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.example.markhetbuyerclient.core.domain.CropTypes
import com.example.markhetbuyerclient.home.domain.modal.Crop
import com.example.markhetbuyerclient.home.domain.modal.toMapMarkerUi
import com.example.markhetbuyerclient.home.presentation.components.CustomMarker
import com.example.markhetbuyerclient.home.presentation.state.GetCropListState
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.LatLngBounds
import com.google.android.gms.maps.model.MapStyleOptions
import com.google.maps.android.compose.CameraPositionState
import com.google.maps.android.compose.ComposeMapColorScheme
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.MapProperties
import com.google.maps.android.compose.MapType
import com.google.maps.android.compose.MapUiSettings
import com.example.markhetbuyerclient.R

@OptIn(ExperimentalPermissionsApi::class)
@Composable
fun MapsScreen(
	modifier: Modifier = Modifier,
	cameraPositionState: CameraPositionState,
	isPermissionGranted: Boolean,
	filteredCropsState: GetCropListState<Crop>?,
	onMarkerSelected: (String) -> Unit,
	cropType: CropTypes
) {
	
	val TAG = "MapsScreen"
	val context = LocalContext.current
	val mapUiSettings by remember {
		mutableStateOf(MapUiSettings(
			zoomControlsEnabled = false,
			rotationGesturesEnabled = false,
			zoomGesturesEnabled = true,
			scrollGesturesEnabled = true,
			scrollGesturesEnabledDuringRotateOrZoom = false,
			mapToolbarEnabled = false,
			myLocationButtonEnabled = false,
			tiltGesturesEnabled = false
		))
	}
	val mapProperties: MapProperties = MapProperties(
		isMyLocationEnabled = isPermissionGranted,
		mapType = MapType.NORMAL,
		mapStyleOptions = MapStyleOptions.loadRawResourceStyle(
			context,
			R.raw.map_style_json
		),
		latLngBoundsForCameraTarget = LatLngBounds(
			LatLng(8.07, 68.12),
			LatLng(37.1, 97.42)
		),
		maxZoomPreference = 21f,
		minZoomPreference = 5f
	)
	
	val cropList: List<Crop> = filteredCropsState?.crops ?: emptyList()
	val mapMarkers = cropList.map { crop ->
		crop.toMapMarkerUi(context)
	}

	Log.d(TAG, "mapMarkers: $mapMarkers")
	
	GoogleMap(
		modifier = modifier
			.fillMaxSize(),
		cameraPositionState = cameraPositionState,
		properties = mapProperties,
		uiSettings = mapUiSettings,
		mapColorScheme = ComposeMapColorScheme.LIGHT
	){
		mapMarkers.forEach { mapMarker ->
			CustomMarker(
				mapMarker = mapMarker,
				onMarkerClick = { cropId ->
					onMarkerSelected(cropId)
				},
				cropType = cropType,
			)
		}
	}
}