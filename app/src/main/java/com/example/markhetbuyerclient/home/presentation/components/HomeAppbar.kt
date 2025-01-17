package com.example.markhetbuyerclient.home.presentation.components

import android.content.Intent
import android.net.Uri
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
import androidx.compose.material3.VerticalDivider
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
import com.example.markhetbuyerclient.BuildConfig
import com.example.markhetbuyerclient.R
import com.example.markhetbuyerclient.core.domain.CropTypes
import com.example.markhetbuyerclient.core.presentation.components.ShimmerEffect
import com.example.markhetbuyerclient.core.presentation.utils.getCropsPic
import com.example.markhetbuyerclient.home.presentation.state.FiltersState
import com.example.markhetbuyerclient.home.presentation.state.GetDailyPriceState
import com.example.markhetbuyerclient.home.presentation.state.TenderCoconutFilterState
import com.example.markhetbuyerclient.ui.theme.greyPrimary2
import com.example.markhetbuyerclient.ui.theme.greyPrimary3
import com.example.markhetbuyerclient.ui.theme.greySecondary2
import com.example.markhetbuyerclient.ui.theme.greySecondary3
import com.example.markhetbuyerclient.ui.theme.greyTertiary2
import com.example.markhetbuyerclient.ui.theme.infoColor
import com.example.markhetbuyerclient.ui.theme.secondaryColor1
import com.example.markhetbuyerclient.ui.theme.secondaryColor2Trans1
import com.example.markhetbuyerclient.ui.theme.surfaceColor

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
	var harvestFilter by remember {
		mutableStateOf(filterState.harvested)
	}
	LaunchedEffect(filterState.harvested) {
		harvestFilter = filterState.harvested
		harvestFilter = if (cropType == CropTypes.DRY_COCONUT) harvestFilter.copy(name = context.getString(R.string.harvested))
		else harvestFilter.copy(name = context.getString(R.string.ready_to_harvest))
	}
	
	var verifiedFilter by remember {
		mutableStateOf(filterState.verified.copy(name = context.getString(R.string.verified_farmer)))
	}
	LaunchedEffect(filterState.verified) {
		verifiedFilter = filterState.verified
		verifiedFilter = verifiedFilter.copy(name = context.getString(R.string.verified_farmer))
	}
	val price by remember(dailyPriceState.priceList) {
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
			if (dailyPriceState.loading){
				Box(
					modifier = Modifier
						.width(80.dp)
						.height(35.dp)
						.then(ShimmerEffect())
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
							Text(
								text = "₹ $price", color = greyPrimary3,
								style = MaterialTheme.typography.titleLarge
							)
							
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
			IconButton(
				onClick = {
					val dialIntent = Intent(Intent.ACTION_DIAL).apply {
						data = Uri.parse("tel:${BuildConfig.CUS_SER}")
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
		}
		
		Row(
			modifier = Modifier
				.height(IntrinsicSize.Max),
			verticalAlignment = Alignment.CenterVertically,
			horizontalArrangement = Arrangement.spacedBy(8.dp)
		) {
			Row(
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
			
			Row(
				modifier = Modifier
					.weight(1f)
					.horizontalScroll(rememberScrollState()),
				horizontalArrangement = Arrangement.spacedBy(8.dp),
			) {
				FilterTag(
					filterTag = harvestFilter,
					onClick = { applied ->
						onHarvestFilter(applied)
					},
				)
				
				FilterTag(
					filterTag = verifiedFilter,
					onClick = { applied ->
						onVerifiedFilter(applied)
					},
				)
			}
			
			VerticalDivider(color = greySecondary2)
			Text(
				modifier = Modifier
					.clip(RoundedCornerShape(20f))
					.background(greyTertiary2)
					.clickable {
						toFilterPage()
					}
					.padding(8.dp),
				text = stringResource(R.string.more),
				style = MaterialTheme.typography.labelMedium,
				color = greySecondary3
			)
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