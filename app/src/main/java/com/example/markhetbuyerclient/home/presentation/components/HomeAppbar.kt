package com.example.markhetbuyerclient.home.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.KeyboardArrowDown
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.markhetbuyerclient.R
import com.example.markhetbuyerclient.home.presentation.state.FiltersState
import com.example.markhetbuyerclient.ui.theme.neutral2
import com.example.markhetbuyerclient.ui.theme.neutral3
import com.example.markhetbuyerclient.ui.theme.neutral4
import com.example.markhetbuyerclient.ui.theme.neutral5

@Composable
fun HomeAppbar(
	modifier: Modifier = Modifier,
	priceChange: () -> Unit,
	onHarvestFilter: (Boolean) -> Unit,
	onVerifiedFilter: (Boolean) -> Unit,
	toFilterPage: () -> Unit,
	filterState: FiltersState
) {
	var harvestFilter by remember {
		mutableStateOf(filterState.harvested)
	}
	LaunchedEffect(filterState.harvested) {
		harvestFilter = filterState.harvested
	}
	
	var verifiedFilter by remember {
		mutableStateOf(filterState.verified)
	}
	LaunchedEffect(filterState.verified) {
		verifiedFilter = filterState.verified
	}
	
	Column(
		modifier = modifier
			.fillMaxWidth()
			.padding(
				horizontal = 16.dp,
				vertical = 8.dp
			),
		
		verticalArrangement = Arrangement.spacedBy(16.dp)
	) {
		Row(
			modifier = Modifier
				.fillMaxWidth(),
			horizontalArrangement = Arrangement.SpaceBetween,
			verticalAlignment = Alignment.CenterVertically
		) {
			Row(
				modifier = Modifier
					.wrapContentHeight()
					.clickable {
						priceChange()
					},
				verticalAlignment = Alignment.CenterVertically,
				horizontalArrangement = Arrangement.spacedBy(2.dp)
			) {
				Text(
					text = "₹",
					color = neutral4,
					fontSize = 35.sp,
					fontWeight = FontWeight.Bold
				)
				
				Column(
					verticalArrangement = Arrangement.Center,
					horizontalAlignment = Alignment.CenterHorizontally
				) {
					Text(
						text = "Rs. 26",
						fontSize = 22.sp,
						color = neutral5,
						lineHeight = 24.sp
					)
					
					Text(
						text = "Your Price",
						fontSize = 13.sp,
						color = neutral3,
						lineHeight = 15.sp
					)
				}
				
				Icon(
					imageVector = Icons.Outlined.KeyboardArrowDown,
					contentDescription = "Price Change"
				)
			}
			
			Icon(
				imageVector = ImageVector.vectorResource(R.drawable.ic_customer_sup),
				contentDescription = "Customer Support"
			)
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
					contentDescription = "Filter"
				)
				
				Text(
					text = "Filter by",
					fontSize = 12.sp,
					color = neutral5,
					lineHeight = 12.sp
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
			
			VerticalDivider(color = neutral2)
			Text(
				modifier = Modifier
					.clip(RoundedCornerShape(20f))
					.background(neutral2)
					.clickable {
						toFilterPage()
					}
					.padding(8.dp),
				text = "More",
				fontSize = 16.sp,
				lineHeight = 16.sp,
				color = Color.White
			)
		}
	}
}

@Preview
@Composable
private fun HomeAppbarPreview() {
	HomeAppbar(
		priceChange = { },
		onHarvestFilter = { },
		onVerifiedFilter = { },
		toFilterPage = { },
		modifier = Modifier,
		filterState = FiltersState(),
	)
}