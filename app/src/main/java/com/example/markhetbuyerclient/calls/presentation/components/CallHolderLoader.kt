package com.example.markhetbuyerclient.calls.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.example.markhetbuyerclient.core.presentation.components.ShimmerEffect
import com.example.markhetbuyerclient.ui.theme.primaryColor1

@Composable
fun CallHolderLoader(
	modifier: Modifier = Modifier
) {
	Row(
		modifier = modifier
			.height(IntrinsicSize.Min)
			.padding(8.dp),
		verticalAlignment = Alignment.CenterVertically,
		horizontalArrangement = Arrangement.spacedBy(8.dp)
	) {
		// Placeholder for the circular icon
		Box(
			modifier = Modifier
				.clip(CircleShape)
				.aspectRatio(1f)
				.background(primaryColor1)
				.size(50.dp)
		)
		
		// Placeholder for the text and tags
		Column(
			modifier = Modifier
				.weight(1f),
			verticalArrangement = Arrangement.spacedBy(4.dp)
		) {
			// Name and Quantity row
			Row(
				modifier = Modifier
					.fillMaxWidth()
					.height(12.dp),
				horizontalArrangement = Arrangement.spacedBy(4.dp),
				verticalAlignment = Alignment.CenterVertically
			) {
				// Name placeholder
				Box(
					modifier = Modifier
						.height(12.dp)
						.width(100.dp)
						.clip(RoundedCornerShape(4.dp))
						.then(ShimmerEffect())
				)
				// Divider placeholder
				Box(
					modifier = Modifier
						.height(12.dp)
						.width(2.dp)
						.clip(RoundedCornerShape(1.dp))
						.then(ShimmerEffect())
				)
				// Quantity placeholder
				Box(
					modifier = Modifier
						.height(12.dp)
						.width(40.dp)
						.clip(RoundedCornerShape(4.dp))
						.then(ShimmerEffect())
				)
			}
			
			// Village and Distance row
			Row(
				modifier = Modifier
					.fillMaxWidth()
					.height(12.dp),
				horizontalArrangement = Arrangement.spacedBy(4.dp),
				verticalAlignment = Alignment.CenterVertically
			) {
				// Village placeholder
				Box(
					modifier = Modifier
						.height(12.dp)
						.width(60.dp)
						.clip(RoundedCornerShape(4.dp))
						.then(ShimmerEffect())
				)
				// Dot placeholder
				Box(
					modifier = Modifier
						.size(3.dp)
						.clip(CircleShape)
						.then(ShimmerEffect())
				)
				// Distance placeholder
				Box(
					modifier = Modifier
						.height(12.dp)
						.width(40.dp)
						.clip(RoundedCornerShape(4.dp))
						.then(ShimmerEffect())
				)
			}
			
			// Call type and Timestamp row
			Row(
				modifier = Modifier
					.fillMaxWidth()
					.height(12.dp),
				horizontalArrangement = Arrangement.spacedBy(4.dp),
				verticalAlignment = Alignment.CenterVertically
			) {
				// Call type placeholder
				Box(
					modifier = Modifier
						.height(12.dp)
						.width(40.dp)
						.clip(RoundedCornerShape(4.dp))
						.then(ShimmerEffect())
				)
				// Timestamp placeholder
				Box(
					modifier = Modifier
						.height(12.dp)
						.width(60.dp)
						.clip(RoundedCornerShape(4.dp))
						.then(ShimmerEffect())
				)
			}
		}
		
		// Placeholder for the call icon
		Column(
			modifier = Modifier
				.fillMaxHeight(),
			verticalArrangement = Arrangement.Center,
			horizontalAlignment = Alignment.End
		) {
			Box(
				modifier = Modifier
					.size(40.dp)
					.clip(CircleShape)
					.then(ShimmerEffect())
			)
		}
	}
}
