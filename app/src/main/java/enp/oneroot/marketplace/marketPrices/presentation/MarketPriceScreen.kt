package enp.oneroot.marketplace.marketPrices.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.clevertap.android.sdk.CleverTapAPI
import com.mixpanel.android.mpmetrics.MixpanelAPI
import enp.oneroot.marketplace.R
import enp.oneroot.marketplace.analytics.Analytics
import enp.oneroot.marketplace.core.domain.CropTypes
import enp.oneroot.marketplace.core.presentation.components.CropsTabLayout
import enp.oneroot.marketplace.core.presentation.components.CustomAppBar
import enp.oneroot.marketplace.core.presentation.components.LoadingOverlay
import enp.oneroot.marketplace.home.domain.modal.Crop
import enp.oneroot.marketplace.home.presentation.state.GetDailyPriceState
import enp.oneroot.marketplace.marketPrices.presentation.components.MarketHolder
import enp.oneroot.marketplace.marketPrices.presentation.mapper.toMarketUi
import enp.oneroot.marketplace.marketPrices.presentation.state.MarketPriceState
import enp.oneroot.marketplace.priceControl.presentation.components.PriceChangeDialog
import enp.oneroot.marketplace.profile.presentation.state.UpdateDetailState
import enp.oneroot.marketplace.ui.theme.secondaryColor2Trans2
import enp.oneroot.marketplace.ui.theme.surfaceColor
import org.koin.compose.koinInject

@Composable
fun MarketPriceScreen(
	marketPriceState: MarketPriceState,
	onBackClick: () -> Unit,
	cropType: CropTypes,
	updatePrice: (String, Double, CropTypes) -> Unit,
	updatedPriceState: UpdateDetailState,
	dailyPriceState: GetDailyPriceState,
	buyerId: String?,
	cropList: List<CropTypes>,
	getMarketPrice: (CropTypes) -> Unit,
	clearPriceUpdateState: () -> Unit
) {
//	val mixPanel: MixpanelAPI = koinInject()
//	val cleverTap: CleverTapAPI = koinInject()
	val analytics: Analytics = koinInject()

	LaunchedEffect(Unit) {
		analytics.farm.trackMarketPricePage()
	}
	val context = LocalContext.current
	var isLoading by remember {
		mutableStateOf(true)
	}
	
	val marketList by remember(marketPriceState) {
		mutableStateOf(marketPriceState.marketList)
	}

	var selectedCropType by remember {
		mutableStateOf(cropType)
	}
	LaunchedEffect(marketPriceState) {
		isLoading = marketPriceState.loading
	}
	LaunchedEffect(updatedPriceState) {
		isLoading = updatedPriceState.loading
	}
	Scaffold(
		topBar = {
			CustomAppBar(
				title = stringResource(R.string.market_price),
			)
		}
	) { innerPadding ->
		Box(
			modifier = Modifier
				.background(surfaceColor)
				.padding(innerPadding)
				.padding(horizontal = 16.dp)
		){
			Column(
				modifier = Modifier
					.fillMaxSize(),
//					.background(surfaceColor),
				verticalArrangement = Arrangement.spacedBy(16.dp),
				horizontalAlignment = Alignment.CenterHorizontally
			){

				CropsTabLayout(
					modifier = Modifier
						.fillMaxWidth(),
					cropList = cropList,
					selectedCrop = cropType,
					onClick = { cropType ->
						selectedCropType = cropType
						getMarketPrice(cropType)
					}
				)

				if (!marketPriceState.loading) {
					LazyColumn(
						modifier = Modifier
							.fillMaxWidth(),
						verticalArrangement = Arrangement.spacedBy(16.dp),
						horizontalAlignment = Alignment.CenterHorizontally
					) {
						item {
							PriceChangeDialog(
								updatePrice = { variety, price ->
									updatePrice(variety, price, selectedCropType)
								},
								priceState = updatedPriceState,
								priceObjectList = dailyPriceState.priceList,
								cropType = selectedCropType,
								buyerId = buyerId ?: "",
								clearPriceUpdateState = {
									clearPriceUpdateState()
								}
							)
						}
						if (!marketList.isEmpty()) {
							items(marketList.size) {
								MarketHolder(
									cropType = selectedCropType,
									marketUi = marketList[it].toMarketUi(context),
								)
							}
						}
					}
				}
			}
			
			LoadingOverlay(isLoading)
		}
	}
}

//@Preview
//@Composable
//private fun MarketPriceScreenPreview(){
//	MarketPriceScreen(
//        cropType = CropTypes.TENDER_COCONUT,
//        getMarketPrice = TODO(),
//        marketPriceState = TODO(),
//        onBackClick = TODO(),
//        updatePrice = TODO(),
//        updatedPriceState = TODO(),
//        dailyPriceState = TODO(),
//        buyerDetails = TODO(),
//        getBuyerDetails = TODO(),
//    )
//}