package com.example.markhetbuyerclient.home.presentation.components

import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.markhetbuyerclient.core.domain.CropTypes
import com.example.markhetbuyerclient.core.presentation.utils.getCropsPic
import com.example.markhetbuyerclient.home.presentation.modals.MapMarkerUi
import com.example.markhetbuyerclient.ui.theme.accentColor1
import com.example.markhetbuyerclient.ui.theme.greyPrimary3
import com.example.markhetbuyerclient.ui.theme.primaryColor3
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.GoogleMapComposable
import com.google.maps.android.compose.MarkerComposable
import com.google.maps.android.compose.MarkerState
import com.google.maps.android.compose.MarkerState.Companion.invoke

@Composable
@GoogleMapComposable
fun CustomMarker(
	mapMarker: MapMarkerUi,
	onMarkerClick: (String) -> Unit,
	cropType: CropTypes
){
//	val markerState = remember { MarkerState(position = LatLng(12.82880670120039, 77.70202420234358)) }
	val markerState = remember { MarkerState(position = LatLng(mapMarker.latitude, mapMarker.longitude)) }
	Log.d("CustomMarker", "CustomMarker: ${mapMarker}")
	
	val cropImage = getCropsPic(cropType)
	MarkerComposable(
		state = markerState,
		onClick = {
			onMarkerClick(mapMarker.cropId)
			Log.d("CustomMarker", "isClicked: ${mapMarker.cropId}")
			true
		}
	) {
		Column(
			horizontalAlignment = Alignment.Companion.CenterHorizontally
		) {
			Row(
				modifier = Modifier
					.clip(RoundedCornerShape(20f))
					.wrapContentSize()
			) {
				Text(
					modifier = Modifier
						.background(accentColor1)
						.padding(
							horizontal = 4.dp,
							vertical = 8.dp
						),
					text = mapMarker.distance,
					color = greyPrimary3,
					style = MaterialTheme.typography.labelMedium,
				)
				Text(
					modifier = Modifier
						.background(primaryColor3)
						.padding(
							horizontal = 4.dp,
							vertical = 8.dp
						),
					text = mapMarker.qty,
					color = greyPrimary3,
					style = MaterialTheme.typography.labelMedium,
				)
			}
			
			Spacer(modifier = Modifier.size(5.dp))
			
			Image(
				modifier = Modifier
					.size(50.dp),
				contentScale = ContentScale.Fit,
				painter = painterResource(cropImage),
				contentDescription = ""
			)
		}
	}
}

@Preview
@Composable
private fun CustomMarkerPreview() {
	CustomMarker(
		mapMarker = MapMarkerUi(
			latitude = 0.0,
			longitude = 0.0,
			distance = "0.0",
			qty = "856",
			cropId = "0010100000030303"
		),
		onMarkerClick = { },
		cropType = CropTypes.BANANA,
	)
}