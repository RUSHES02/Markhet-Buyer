package com.example.markhetbuyerclient.home.presentation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.google.maps.android.compose.ComposeMapColorScheme
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.MapProperties
import com.google.maps.android.compose.MapType
import com.google.maps.android.compose.MapUiSettings

@Composable
fun MapsScreen(

) {
	GoogleMap(
		modifier = Modifier
			.fillMaxSize(),
		properties = MapProperties(
			isMyLocationEnabled = true,
			mapType = MapType.NORMAL,
		),
		uiSettings = MapUiSettings(
			myLocationButtonEnabled = true,
			zoomControlsEnabled = false
		),
		mapColorScheme = ComposeMapColorScheme.LIGHT
	)
}

@Preview
@Composable
private fun MapScreenPreview() {
	MapsScreen()
}