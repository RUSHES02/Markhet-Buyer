package enp.oneroot.marketplace.priceControl.presentation.components

import android.widget.Toast
import androidx.appcompat.app.AppCompatDelegate
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import enp.oneroot.marketplace.R
import enp.oneroot.marketplace.analytics.Analytics
import enp.oneroot.marketplace.core.domain.CropTypes
import enp.oneroot.marketplace.core.presentation.components.CustomButton
import enp.oneroot.marketplace.home.domain.BananaFilters
import enp.oneroot.marketplace.home.domain.DryCoconutFilters
import enp.oneroot.marketplace.home.domain.MaizeFilters
import enp.oneroot.marketplace.home.domain.SunflowerFilters
import enp.oneroot.marketplace.home.domain.TenderCocFilters
import enp.oneroot.marketplace.home.domain.TurmericFilters
import enp.oneroot.marketplace.home.presentation.utils.getEnglishTranslation
import enp.oneroot.marketplace.priceControl.domain.modal.Price
import enp.oneroot.marketplace.profile.presentation.state.UpdateDetailState
import enp.oneroot.marketplace.ui.theme.greyPrimary1
import enp.oneroot.marketplace.ui.theme.greyPrimary3
import enp.oneroot.marketplace.ui.theme.greySecondary4
import enp.oneroot.marketplace.ui.theme.secondaryColor2Trans2
import org.json.JSONObject
import org.koin.compose.koinInject

@Composable
fun PriceChangeDialog(
	updatePrice: (String, Double) -> Unit,
	priceState: UpdateDetailState,
	priceObjectList: List<Price>,
	cropType: CropTypes,
	buyerId: String,
	clearPriceUpdateState: ()-> Unit
) {
	val lngTag = AppCompatDelegate.getApplicationLocales().toLanguageTags()
	val analytics: Analytics = koinInject()
	val context = LocalContext.current
	var selectedCrop by remember {
		mutableStateOf(cropType)
	}
	LaunchedEffect(cropType) {
		selectedCrop = cropType
	}
	LaunchedEffect(priceState.success) {
		if (priceState.success){
			Toast.makeText(/* context = */ context, /* text = */
				context.getString(R.string.price_updated_successfully), /* duration = */
				Toast.LENGTH_SHORT).show()

			clearPriceUpdateState()
		}
	}
	val varietyList = when (selectedCrop) {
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

        CropTypes.SUNFLOWER -> {
			SunflowerFilters.varietyMap[lngTag]
		}
        CropTypes.MAIZE -> {
			MaizeFilters.varietyMap[lngTag]
		}
        CropTypes.OTHER -> {
			emptyList()
		}
    }
	val originalPriceMap = remember(priceObjectList) {
		priceObjectList.associateBy({ it.cropVariety }, { it.price })
	}
	
	var priceObjectList by remember { mutableStateOf(priceObjectList) }

	LaunchedEffect(varietyList, selectedCrop) {
		priceObjectList = varietyList
			?.map { variety ->
				priceObjectList.find { it.cropVariety == variety }
					?: Price(cropType = selectedCrop, cropVariety = variety)
			}
			?.sortedByDescending { it.price } ?: emptyList()
	}

	var expandedList by remember { mutableStateOf(false) }

	Column(
		modifier = Modifier
			.fillMaxWidth()
			.clip(RoundedCornerShape(40f))
			.background(secondaryColor2Trans2)
			.padding(
				horizontal = 16.dp,
				vertical = 8.dp
			),
		horizontalAlignment = Alignment.CenterHorizontally,
		verticalArrangement = Arrangement.spacedBy(8.dp)
	){
		Row(
			modifier = Modifier
				.fillMaxWidth(),
			horizontalArrangement = Arrangement.Start,
		) {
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
			if (expandedList) {
				PriceController(
					modifier = Modifier
						.fillMaxWidth(),
					priceObject = price,
//					focusRequester = focusRequester,
					onPriceChange = { priceValue ->
						priceValue.also { priceObjectList[i].price = it }
					},
				)
			}else if(i == 0){
				PriceController(
					modifier = Modifier
						.fillMaxWidth(),
					priceObject = price,
//					focusRequester = focusRequester,
					onPriceChange = { priceValue ->
						priceValue.also { priceObjectList[i].price = it }
					},
				)
			}
		}

		if (priceObjectList.size > 1) {
			Row(
				modifier = Modifier
					.fillMaxWidth()
					.clickable {
						expandedList = !expandedList
					}
					.padding(vertical = 4.dp)
				,
				horizontalArrangement = Arrangement.spacedBy(
					space = 4.dp,
					alignment = Alignment.CenterHorizontally
				),
				verticalAlignment = Alignment.CenterVertically
			) {
				val text = if (expandedList) stringResource(R.string.collapse) else stringResource(R.string.enter_more_price)
				Text(
					text = text,
					color = greyPrimary3,
					style = MaterialTheme.typography.headlineSmall
				)
				val icon = if (expandedList) R.drawable.ic_arrow_up else R.drawable.ic_arrow_down
				Icon(
					modifier = Modifier
						.size(16.dp),
					imageVector = ImageVector.vectorResource(id = icon),
					contentDescription = null,
					tint = greyPrimary3,
				)
			}
		}

		CustomButton(
			modifier = Modifier
				.fillMaxWidth(),
			text = stringResource(R.string.done),
			onClick = {
				priceObjectList.forEach { price ->
					val originalPrice = originalPriceMap[price.cropVariety] ?: 0.0
					if (price.price != originalPrice) {
						val map = when(selectedCrop){
							CropTypes.TENDER_COCONUT -> TenderCocFilters.varietyMap
							CropTypes.DRY_COCONUT -> DryCoconutFilters.varietyMap
							CropTypes.TURMERIC -> TurmericFilters.varietyMap
							CropTypes.BANANA -> BananaFilters.varietyMap
							CropTypes.SUNFLOWER -> MaizeFilters.varietyMap
							CropTypes.MAIZE -> SunflowerFilters.varietyMap
							CropTypes.OTHER -> emptyMap()
						}
						updatePrice(getEnglishTranslation(map, price.cropVariety), price.price)
						analytics.profile.trackDailyPriceChange(
							variety = getEnglishTranslation(map, price.cropVariety),
							price = price.price.toInt(),
							buyerId = buyerId
						)
					}
				}
			}
		)
	}
}

@Preview
@Composable
private fun PriceChangeDialogPreview() {
	PriceChangeDialog(
		updatePrice = { _, _ -> },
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
		buyerId = "",
		clearPriceUpdateState = {}
	)
}