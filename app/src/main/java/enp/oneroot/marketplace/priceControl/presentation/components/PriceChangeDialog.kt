package enp.oneroot.marketplace.priceControl.presentation.components

import androidx.appcompat.app.AppCompatDelegate
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.clevertap.android.sdk.CleverTapAPI
import com.mixpanel.android.mpmetrics.MixpanelAPI
import enp.oneroot.marketplace.R
import enp.oneroot.marketplace.core.domain.CropTypes
import enp.oneroot.marketplace.core.presentation.components.CustomButton
import enp.oneroot.marketplace.home.domain.BananaFilters
import enp.oneroot.marketplace.home.domain.DryCoconutFilters
import enp.oneroot.marketplace.home.domain.TenderCocFilters
import enp.oneroot.marketplace.home.domain.TurmericFilters
import enp.oneroot.marketplace.home.presentation.utils.getEnglishTranslation
import enp.oneroot.marketplace.priceControl.domain.modal.Price
import enp.oneroot.marketplace.profile.presentation.state.UpdateDetailState
import enp.oneroot.marketplace.ui.theme.greyPrimary1
import enp.oneroot.marketplace.ui.theme.greyPrimary3
import enp.oneroot.marketplace.ui.theme.greySecondary4
import enp.oneroot.marketplace.ui.theme.surfaceColor
import org.json.JSONObject
import org.koin.compose.koinInject

@Composable
fun PriceChangeDialog(
	onDismiss: () -> Unit,
	updatePrice: (String, Double) -> Unit,
	priceState: UpdateDetailState,
	priceObjectList: List<Price>,
	cropType: CropTypes,
	buyerId: String
) {
	val lngTag = AppCompatDelegate.getApplicationLocales().toLanguageTags()
	val mixPanel: MixpanelAPI = koinInject()
	val cleverTap: CleverTapAPI = koinInject()
	val varietyList = when (cropType) {
		CropTypes.TENDER_COCONUT -> {
			TenderCocFilters.varietyMap[lngTag]
		}
		CropTypes.DRY_COCONUT -> {
			DryCoconutFilters.varietyMap[lngTag]
		}
		CropTypes.TURMERIC -> {
			TurmericFilters.varietyMap[lngTag]
		}
		CropTypes.BANANA -> {
			BananaFilters.varietyMap[lngTag]
		}
	}
	val originalPriceMap = remember(priceObjectList) {
		priceObjectList.associateBy({ it.cropVariety }, { it.price })
	}
	
	var priceObjectList by remember { mutableStateOf(priceObjectList) }
	LaunchedEffect(priceState) {
		if (priceState.success){
			onDismiss()
		}
	}
	LaunchedEffect(varietyList, cropType) {
		priceObjectList = varietyList!!
			.map { variety ->
				priceObjectList.find { it.cropVariety == variety }
					?: Price(cropType = cropType, cropVariety = variety)
			}
			.sortedByDescending { it.price }
	}
	
	
	Dialog(
		onDismissRequest = {
			onDismiss()
		},
	) {
		Column(
			modifier = Modifier
				.fillMaxWidth()
				.clip(RoundedCornerShape(40f))
				.background(surfaceColor)
				.padding(
					horizontal = 16.dp,
					vertical = 8.dp
				),
			horizontalAlignment = Alignment.CenterHorizontally,
			verticalArrangement = Arrangement.spacedBy(8.dp)
		){
			Row {
				Spacer(modifier = Modifier.weight(1f))
				
				Icon(
					modifier = Modifier
						.size(24.dp)
						.clickable {
							onDismiss()
						},
					imageVector = Icons.Default.Close,
					contentDescription = "Close",
					tint = greyPrimary3
				)
			}
			
			Row {
				Text(
					text = stringResource(R.string.price_control_heading),
					color = greyPrimary1,
					style = MaterialTheme.typography.headlineMedium
				)
			}
			
			Row(
				modifier = Modifier
					.fillMaxWidth()
			) {
				Text(
					text = stringResource(R.string.select_your_preferred_price_per_nut),
					color = greySecondary4,
					style = MaterialTheme.typography.headlineSmall
				)
			}
			
			priceObjectList.forEachIndexed { i, price ->
				PriceController(
					modifier = Modifier
						.fillMaxWidth(),
					priceObject = price,
//					focusRequester = focusRequester,
					onPriceChange = {priceValue ->
						priceObjectList[i].price = priceValue.toDouble()
					},
				)
			}
			
			CustomButton(
				modifier = Modifier
					.fillMaxWidth(),
				text = stringResource(R.string.done),
				onClick = {
					priceObjectList.forEach { price ->
						val originalPrice = originalPriceMap[price.cropVariety] ?: 0.0
						if (price.price != originalPrice) {
							val map = when(cropType){
								CropTypes.TENDER_COCONUT -> TenderCocFilters.varietyMap
								CropTypes.DRY_COCONUT -> DryCoconutFilters.varietyMap
								CropTypes.TURMERIC -> TurmericFilters.varietyMap
								CropTypes.BANANA -> BananaFilters.varietyMap
							}
							updatePrice(getEnglishTranslation(map, price.cropVariety), price.price)
							mixPanel.track("DailyPriceChange", JSONObject().apply {
								put("variety", getEnglishTranslation(map, price.cropVariety))
								put("price", price.price)
								put("buyerId", buyerId)
							})
							cleverTap.pushEvent("DailyPriceChange", mapOf(
								"Identity" to "BUYER",
								"variety" to getEnglishTranslation(map, price.cropVariety),
								"price" to price.price,
								"buyerId" to buyerId
							))
						}
					}
					onDismiss()
				}
			)
		}
	}
}

@Preview
@Composable
private fun PriceChangeDialogPreview() {
	PriceChangeDialog(
		onDismiss = { },
		updatePrice = { a, b -> },
		priceState = UpdateDetailState(),
		priceObjectList = listOf(
			Price(
				cropType = CropTypes.TENDER_COCONUT,
				cropVariety = "Naati",
				id = "TODO()",
				price = 23.0
			)
		),
//		focusRequester = FocusRequester(),
		cropType = CropTypes.TENDER_COCONUT,
		buyerId = ""
	)
}