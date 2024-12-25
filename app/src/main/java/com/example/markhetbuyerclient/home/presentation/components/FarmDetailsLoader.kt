package com.example.markhetbuyerclient.home.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.example.markhetbuyerclient.core.presentation.components.ShimmerEffect

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun FarmDetailsLoading(
	modifier: Modifier = Modifier
) {
	Column(
		modifier = modifier
			.verticalScroll(rememberScrollState()),
		verticalArrangement = Arrangement.spacedBy(8.dp)
	) {
		// Top Section Placeholder
		Column(
			modifier = Modifier
				.padding(vertical = 8.dp),
			verticalArrangement = Arrangement.spacedBy(8.dp)
		) {
			// Tags Section Placeholder
			FlowRow(
				modifier = Modifier.fillMaxWidth(),
				verticalArrangement = Arrangement.spacedBy(4.dp),
				horizontalArrangement = Arrangement.spacedBy(4.dp)
			) {
				Box(
					modifier = Modifier
						.height(12.dp)
						.width(120.dp)
						.clip(RoundedCornerShape(4.dp))
						.then(ShimmerEffect())
				)
				Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
					Box(
						modifier = Modifier
							.height(16.dp)
							.width(60.dp)
							.clip(RoundedCornerShape(4.dp))
							.then(ShimmerEffect())
					)
					Box(
						modifier = Modifier
							.height(16.dp)
							.width(80.dp)
							.clip(RoundedCornerShape(4.dp))
							.then(ShimmerEffect())
					)
				}
			}
			
			// CropOverview Placeholder
			Row(
				modifier = Modifier
					.fillMaxWidth()
					.height(60.dp)
			) {
				Box(
					modifier = Modifier
						.fillMaxHeight()
						.weight(1f)
						.clip(RoundedCornerShape(8.dp))
						.then(ShimmerEffect())
				)
			}
		}
		
		// Buttons Placeholder
		Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
			Box(
				modifier = Modifier
					.weight(1f)
					.height(48.dp)
					.clip(RoundedCornerShape(8.dp))
					.then(ShimmerEffect())
			)
			Box(
				modifier = Modifier
					.weight(1f)
					.height(48.dp)
					.clip(RoundedCornerShape(8.dp))
					.then(ShimmerEffect())
			)
		}
		
		HorizontalDivider(
			modifier = Modifier
				.fillMaxWidth()
				
		)
		
		// About Farm Section Placeholder
		Column {
			Box(
				modifier = Modifier
					.height(24.dp)
					.width(120.dp)
					.clip(RoundedCornerShape(4.dp))
					.then(ShimmerEffect())
			)
			Spacer(modifier = Modifier.height(8.dp))
			Box(
				modifier = Modifier
					.fillMaxWidth()
					.height(120.dp)
					.clip(RoundedCornerShape(8.dp))
					.then(ShimmerEffect())
			)
		}
	}
}