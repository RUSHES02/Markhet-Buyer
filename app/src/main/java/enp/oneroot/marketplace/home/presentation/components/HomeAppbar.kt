package enp.oneroot.marketplace.home.presentation.components

import android.content.Intent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.KeyboardArrowDown
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.net.toUri
import com.clevertap.android.sdk.CleverTapAPI
import com.mixpanel.android.mpmetrics.MixpanelAPI
import enp.oneroot.marketplace.BuildConfig
import enp.oneroot.marketplace.R
import enp.oneroot.marketplace.core.domain.CropTypes
import enp.oneroot.marketplace.core.presentation.components.shimmerEffect
import enp.oneroot.marketplace.core.presentation.utils.getCropsPic
import enp.oneroot.marketplace.home.presentation.state.FiltersState
import enp.oneroot.marketplace.home.presentation.state.GetDailyPriceState
import enp.oneroot.marketplace.home.presentation.state.TenderCoconutFilterState
import enp.oneroot.marketplace.ui.theme.greyPrimary2
import enp.oneroot.marketplace.ui.theme.greyPrimary3
import enp.oneroot.marketplace.ui.theme.greySecondary2
import enp.oneroot.marketplace.ui.theme.greySecondary3
import enp.oneroot.marketplace.ui.theme.infoColor
import enp.oneroot.marketplace.ui.theme.secondaryColor1
import enp.oneroot.marketplace.ui.theme.secondaryColor2Trans1
import enp.oneroot.marketplace.ui.theme.surfaceColor
import org.json.JSONObject
import org.koin.compose.koinInject

/**
 * Custom app bar for the home tab screen.
 *
 * @param modifier Modifier to be applied to the layout.
 * @param dailyPriceState State object containing the daily price information.
 * @param cropType Type of crop being displayed.
 * @param priceChange Callback to be invoked when the price changes.
 * @param onHarvestFilter Callback to be invoked when the harvest filter changes.
 * @param onVerifiedFilter Callback to be invoked when the verified filter changes.
 * @param toFilterPage Callback to be invoked when the filter page is to be displayed.
 * @param filterState State object containing the filter information.
 */
@Composable
fun HomeAppbar(
	modifier: Modifier = Modifier,
	dailyPriceState: GetDailyPriceState,
	cropType: CropTypes,
	priceChange: () -> Unit,
	onHarvestFilter: (Boolean) -> Unit,
	onVerifiedFilter: (Boolean) -> Unit,
	toFilterPage: () -> Unit,
	filterState: FiltersState
) {
	val context = LocalContext.current
	val mixpanelAPI: MixpanelAPI = koinInject()
	val cleverTap: CleverTapAPI = koinInject()
	// Remember the harvest filter state
	var harvestFilter by remember { mutableStateOf(filterState.harvested) }
	// Update the harvest filter state when the filter state changes
	LaunchedEffect(filterState.harvested) {
		harvestFilter = filterState.harvested
		// Set the name of the filter based on the crop type. If dry coconut, set the name to "Harvested", else "Ready to Harvest"
		harvestFilter = if (cropType == CropTypes.DRY_COCONUT) harvestFilter.copy(name = context.getString(R.string.harvested))
		else harvestFilter.copy(name = context.getString(R.string.ready_to_harvest))
	}
	
	// Remember the verified filter state
	var verifiedFilter by remember { mutableStateOf(filterState.verified.copy(name = context.getString(R.string.verified_farmer))) }
	// Update the verified filter state when the filter state changes
	LaunchedEffect(filterState.verified) {
		verifiedFilter = filterState.verified
		verifiedFilter = verifiedFilter.copy(name = context.getString(R.string.verified_farmer))
	}
	// Remember the price state
	val price by remember(dailyPriceState.priceList) {
		// If there are no prices, set the price to 0.00 else set the price to the first price in the list
		mutableDoubleStateOf(if (dailyPriceState.priceList.isNotEmpty())
			dailyPriceState.priceList[0].price
		else 0.00)
	}
	
	Column(
		modifier = modifier
			.fillMaxWidth()
			.background(surfaceColor)
			.padding(
				horizontal = 16.dp,
				vertical = 8.dp
			),
		verticalArrangement = Arrangement.spacedBy(16.dp)
	) {
		Row(
			modifier = Modifier
				.fillMaxWidth(),
			horizontalArrangement = Arrangement.spacedBy(16.dp),
			verticalAlignment = Alignment.CenterVertically
		) {
			// Show the first price of the crop, for the overview of the his today's daily price
			if (dailyPriceState.loading){ // if loading, show shimmer effect
				Box(
					modifier = Modifier
						.width(80.dp)
						.height(35.dp)
						.then(shimmerEffect())
				)
			}else {
				Row(
					modifier = Modifier
						.wrapContentHeight()
						.clickable {
							priceChange()
						},
					verticalAlignment = Alignment.CenterVertically,
					horizontalArrangement = Arrangement.spacedBy(2.dp)
				) {
					// Show the crop image he is dealing with
					Image(
						modifier = Modifier
							.size(35.dp),
						contentScale = ContentScale.Fit,
						painter = painterResource(getCropsPic(cropType)),
						contentDescription = ""
					)
					
					Column(
						verticalArrangement = Arrangement.Center,
						horizontalAlignment = Alignment.Start
					) {
						Text(
							text = stringResource(R.string.today),
							color = greySecondary3,
							style = MaterialTheme.typography.bodySmall,
						)
						Row(
							verticalAlignment = Alignment.CenterVertically,
						) {
							// Show the price of the crop
							Text(
								text = "₹ $price", color = greyPrimary3,
								style = MaterialTheme.typography.titleLarge
							)
							// icon to indicate there are other prices available
							Icon(
								imageVector = Icons.Outlined.KeyboardArrowDown,
								contentDescription = "Price Change",
								tint = greySecondary2
							)
						}
					}
				}
			}
			
			Spacer(modifier = Modifier.weight(1f))
			
			// Indicator to show the user is on the free plan
			Column(
				modifier = Modifier
					.clip(RoundedCornerShape(20f))
					.background(infoColor)
					.padding(
						vertical = 4.dp,
						horizontal = 8.dp
					),
				horizontalAlignment = Alignment.CenterHorizontally
			) {
				Text(
					text = stringResource(R.string.you_re_on),
					color = greySecondary3,
					style = MaterialTheme.typography.labelSmall
				)
				Text(
					text = stringResource(R.string.free_plan),
					color = greySecondary2,
					style = MaterialTheme.typography.titleLarge
				)
			}
			
			// Call button to call customer support
			IconButton(
				onClick = {
					mixpanelAPI.track("CustomerService", JSONObject().apply {
						put("source", "Home")
					})
					cleverTap.pushEvent("CustomerService", mapOf(
						"source" to "Home",
						"Identifier" to "Buyer"
					))
					val dialIntent = Intent(Intent.ACTION_DIAL).apply {
						data = "tel:${BuildConfig.CUS_SER}".toUri()
					}
					context.startActivity(dialIntent)
				},
				colors = IconButtonDefaults.iconButtonColors(
					containerColor = secondaryColor2Trans1
				)
			) {
				Icon(
					modifier = Modifier
						.size(16.dp),
					imageVector = ImageVector.vectorResource(R.drawable.ic_customer_sup),
					contentDescription = "Customer Support",
					tint = secondaryColor1
				)
			}

			IconButton(
				onClick = {
					mixpanelAPI.track("NotificationsPage")
					cleverTap.pushEvent("NotificationsPage", mapOf(
						"Identifier" to "Buyer"
					))
					cleverTap.initializeInbox()
					cleverTap.showAppInbox()
				},
				colors = IconButtonDefaults.iconButtonColors(
					containerColor = secondaryColor2Trans1
				)
			) {
				Icon(
					modifier = Modifier
						.size(16.dp),
					imageVector = ImageVector.vectorResource(R.drawable.ic_notification),
					contentDescription = "Customer Support",
					tint = secondaryColor1
				)
			}
		}
		// Row related to filters
		Row(
			modifier = Modifier
				.height(IntrinsicSize.Max)
				// navigate to filter page
				.clickable{
					toFilterPage()
				},
			verticalAlignment = Alignment.CenterVertically,
			horizontalArrangement = Arrangement.spacedBy(8.dp)
		) {
			Row(
				modifier = Modifier
					.clickable{
						toFilterPage()
					},
				verticalAlignment = Alignment.CenterVertically,
				horizontalArrangement = Arrangement.spacedBy(4.dp)
			) {
				Icon(
					imageVector = ImageVector.vectorResource(R.drawable.ic_filter),
					contentDescription = "Filter",
					tint = greyPrimary2
				)
				
				Text(
					text = stringResource(R.string.filter_by),
					color = greyPrimary2,
					style = MaterialTheme.typography.titleSmall
				)
			}
			
			// few frequently used filters
			Row(
				modifier = Modifier
					.weight(1f)
					.horizontalScroll(rememberScrollState()),
				horizontalArrangement = Arrangement.spacedBy(8.dp),
			) {
				// harvest filter tag
				FilterTag(
					filterTag = harvestFilter,
					onClick = { applied ->
						onHarvestFilter(applied)
					},
				)
				
				// verified farmer filter tag
				FilterTag(
					filterTag = verifiedFilter,
					onClick = { applied ->
						onVerifiedFilter(applied)
					},
				)
			}
		}
	}
}

@Preview
@Composable
private fun HomeAppbarPreview() {
	HomeAppbar(
		priceChange = { },
		dailyPriceState = GetDailyPriceState(),
		onHarvestFilter = { },
		onVerifiedFilter = { },
		toFilterPage = { },
		modifier = Modifier,
		filterState = TenderCoconutFilterState(),
		cropType = CropTypes.TURMERIC,
	)
}