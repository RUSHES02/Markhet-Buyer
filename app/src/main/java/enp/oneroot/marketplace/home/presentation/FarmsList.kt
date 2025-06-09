package enp.oneroot.marketplace.home.presentation

import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SheetState
import androidx.compose.material3.SheetValue
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.clevertap.android.sdk.CleverTapAPI
import com.mixpanel.android.mpmetrics.MixpanelAPI
import enp.oneroot.marketplace.R
import enp.oneroot.marketplace.home.domain.modal.Coordinates
import enp.oneroot.marketplace.home.domain.modal.Crop
import enp.oneroot.marketplace.home.domain.modal.toCropHolderUi
import enp.oneroot.marketplace.home.presentation.components.CropOptHolder
import enp.oneroot.marketplace.home.presentation.components.FarmOptHolderLoading
import enp.oneroot.marketplace.home.presentation.state.GetCropListState
import enp.oneroot.marketplace.ui.theme.greyPrimary3
import enp.oneroot.marketplace.ui.theme.surfaceColor
import kotlinx.coroutines.launch
import org.json.JSONObject
import org.koin.compose.koinInject

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FarmsList(
	loadNextCrops: () -> Unit,
	sheetState: SheetState,
	filteredCropsState: GetCropListState<Crop>,
	loading: Boolean,
	currentLocation: Coordinates,
	onFarmClick: (String) -> Unit,
	createCall: (String, String) -> Unit,
) {
	val mixPanel: MixpanelAPI = koinInject()
	val cleverTap: CleverTapAPI = koinInject()
	val lazyListState = rememberLazyListState()
	val TAG = "FarmsList"
	val coroutineScope = rememberCoroutineScope()
	val crops = remember(filteredCropsState.crops) {
		mutableStateOf(
			filteredCropsState
				.crops
				.distinctBy { it.cropId }
//				.sortedByDescending { it.score }
		)
	}
	
	val context = LocalContext.current
	LaunchedEffect(Unit) {
		snapshotFlow { lazyListState.firstVisibleItemIndex == 0 && lazyListState.firstVisibleItemScrollOffset == 0 }
			.collect { isScrolledToTop ->
				if (!isScrolledToTop && sheetState.currentValue == SheetValue.Hidden) {
					coroutineScope.launch {
						sheetState.expand() // Prevent closing if not at the top
					}
				}
			}
	}
	Box(
		modifier = Modifier
			.fillMaxWidth()
			.background(surfaceColor)
	) {
		LazyColumn(
			state = lazyListState,
			modifier = Modifier
				.fillMaxWidth()
				.padding(horizontal = 16.dp),
			verticalArrangement = Arrangement.spacedBy(10.dp),
			horizontalAlignment = Alignment.CenterHorizontally
		) {
			items(crops.value.size) { i ->
				
				val crop = crops.value[i].toCropHolderUi(context)
				if (i >= filteredCropsState.crops.size - 1 && !filteredCropsState.endReached && !filteredCropsState.isLoading) {
					loadNextCrops()
				}
				Log.d(TAG, "FarmScore: ${crops.value[i].score} || ${crops.value[i].farmer.farmerName} ||  ${crops.value[i].isReadyToHarvest} || ${crops.value[i].isVerified}")
				CropOptHolder(
					cropOptHolderUi = crop,
					modifier = Modifier
						.fillMaxWidth(),
					onClick = { cropId ->
						onFarmClick(cropId)
						mixPanel.track("FarmDetails", JSONObject().apply {
							put("source", "FarmHolder")
							put("crop", crop.crop)
						})
						cleverTap.pushEvent("FarmDetails", mapOf(
							"Identity" to "BUYER",
							"source" to "FarmHolder",
							"crop" to crop.crop,
							"FarmerId" to crop.farmerId
						))
					},
					createCall = { farmerId, cropId ->
						createCall(farmerId, cropId)
					}
				)
			}
			item{
				Spacer(modifier = Modifier.size(20.dp))
			}
			if (filteredCropsState.isLoading) {
				item {
					Row(
						modifier = Modifier
							.fillMaxWidth()
							.padding(8.dp),
						horizontalArrangement = Arrangement.Center
					) {
						FarmOptHolderLoading()
					}
				}
			}
			if (crops.value.isEmpty() && !filteredCropsState.isLoading){
				item{
					FarmsNotPresent(
						modifier = Modifier
							.align(Alignment.Center)
					)
				}
			}
		}
	}
}

@Preview
@Composable
private fun FarmsNotPresent(
	modifier: Modifier = Modifier
){
	Column(
		modifier = modifier
			.width(IntrinsicSize.Min)
			.padding(horizontal = 16.dp),
		verticalArrangement = Arrangement.spacedBy(10.dp),
		horizontalAlignment = Alignment.CenterHorizontally
	) {
		Image(
			modifier = Modifier
				.width(220.dp),
			painter = painterResource(R.drawable.img_no_farms),
			contentDescription = stringResource(R.string.no_farms_head),
			contentScale = ContentScale.Crop
		)
		Text(
			text = stringResource(R.string.no_farms_des),
			style = MaterialTheme.typography.bodyMedium,
			textAlign = TextAlign.Center,
			color = greyPrimary3
		)
	}
}