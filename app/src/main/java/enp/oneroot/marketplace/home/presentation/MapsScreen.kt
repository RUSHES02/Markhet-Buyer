package enp.oneroot.marketplace.home.presentation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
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
import enp.oneroot.marketplace.R
import enp.oneroot.marketplace.analytics.Analytics
import enp.oneroot.marketplace.analytics.FarmAnalytics
import enp.oneroot.marketplace.core.domain.CropTypes
import enp.oneroot.marketplace.home.domain.modal.Crop
import enp.oneroot.marketplace.home.domain.modal.toMapMarkerUi
import enp.oneroot.marketplace.home.presentation.components.CustomMarker
import enp.oneroot.marketplace.home.presentation.state.GetCropListState
import org.koin.compose.koinInject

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
	val analytics: Analytics = koinInject()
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

					analytics.farm.trackFarmDetails(
						source = FarmAnalytics.FarmDetailSource.MAP_MARKER,
						cropName = cropType.name,
						farmerId = mapMarker.farmerId
					)
				},
				cropType = cropType,
			)
		}
	}
}