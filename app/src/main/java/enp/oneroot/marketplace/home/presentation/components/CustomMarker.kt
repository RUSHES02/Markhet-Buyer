package enp.oneroot.marketplace.home.presentation.components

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
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.GoogleMapComposable
import com.google.maps.android.compose.MarkerComposable
import com.google.maps.android.compose.MarkerState
import enp.oneroot.marketplace.core.domain.CropTypes
import enp.oneroot.marketplace.core.presentation.utils.getCropsPic
import enp.oneroot.marketplace.home.presentation.modals.MapMarkerUi
import enp.oneroot.marketplace.home.presentation.utils.offsetLatLngRandom
import enp.oneroot.marketplace.ui.theme.accentColor1
import enp.oneroot.marketplace.ui.theme.greyPrimary3
import enp.oneroot.marketplace.ui.theme.primaryColor3

/**
 * A custom composable function to display a marker on the Google Map.
 *
 * This function creates a customized marker with a text bubble showing distance and quantity,
 * and an image representing the crop type.
 *
 * @param mapMarker Data class containing information about the marker, including its location (latitude, longitude),
 *                  crop ID, distance, and quantity.
 * @param onMarkerClick Lambda function to be invoked when the marker is clicked. It receives the `cropId` of the
 *                      clicked marker as a parameter.
 * @param cropType The type of crop associated with this marker. Used to determine the image to display.
 *
 * Example usage:
 * ```
 * CustomMarker(
 *     mapMarker = MapMarkerUi(
 *         cropId = "crop123",
 *         latitude = 12.82880670120039,
 *         longitude = 77.70202420234358,
 *         distance = "10 km",
 *         qty = "50 kg"
 *     ), */
@Composable
@GoogleMapComposable
fun CustomMarker(
	mapMarker: MapMarkerUi,
	onMarkerClick: (String) -> Unit,
	cropType: CropTypes
){
//	val markerState = remember { MarkerState(position = LatLng(12.82880670120039, 77.70202420234358)) }
	
	// Create a MarkerState with the provided latitude and longitude
    Log.d("CustomMarker", "CustomMarker: $mapMarker")
    val offsetCord = offsetLatLngRandom(LatLng(mapMarker.latitude, mapMarker.longitude))
	val markerState = remember { MarkerState(position = LatLng(offsetCord.latitude, offsetCord.longitude)) }
	//
	val cropImage = getCropsPic(cropType)
	
	// Create a custom marker with a text bubble and an image
	MarkerComposable(
		state = markerState,
		onClick = {
			onMarkerClick(mapMarker.cropId)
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
				// Display distance and quantity in a text bubble
				Text(
					modifier = Modifier
						.background(accentColor1)
						.padding(
							horizontal = 4.dp,
							vertical = 8.dp
						),
					text = mapMarker.qty,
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
					text = mapMarker.distance,
					color = greyPrimary3,
					style = MaterialTheme.typography.labelMedium,
				)
			}
			
			Spacer(modifier = Modifier.size(5.dp))
			
			// Display the crop image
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
			cropId = "0010100000030303",
			farmerId = ""
		),
		onMarkerClick = { },
		cropType = CropTypes.BANANA,
	)
}