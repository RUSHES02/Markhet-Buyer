package com.example.markhetbuyerclient.home.presentation.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.markhetbuyerclient.R
import com.example.markhetbuyerclient.ui.theme.greyLight
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.GoogleMapComposable
import com.google.maps.android.compose.MarkerComposable
import com.google.maps.android.compose.MarkerState
import com.google.maps.android.compose.MarkerState.Companion.invoke

@Composable
@GoogleMapComposable
fun CustomMarker(){
	val markerState = remember { MarkerState(position = LatLng(12.8303, 77.7014)) }
	MarkerComposable(
		state = markerState
	) {
		Column(
			modifier = Modifier
				.wrapContentWidth(),
			horizontalAlignment = Alignment.Companion.CenterHorizontally
		) {
			Row(
				modifier = Modifier
					.clip(RoundedCornerShape(20f))
					.wrapContentSize()
			) {
				Text(
					modifier = Modifier
						.background(greyLight),
					text = "26 km",
					color = Color.Companion.White
				)
				Text(
					modifier = Modifier
						.background(Color.Companion.White),
					text = "4000 nuts",
					color = Color.Companion.Black
				)
			}
			
			Spacer(modifier = Modifier.size(5.dp))
			
			Image(
				painter = painterResource(R.drawable.ic_coconut),
				contentDescription = ""
			)
		}
	}
}

@Preview
@Composable
private fun CustomMarkerPreview() {
	CustomMarker()
}