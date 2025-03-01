package enp.oneroot.marketplace.bookings.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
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
import enp.oneroot.marketplace.core.presentation.components.shimmerEffect
import enp.oneroot.marketplace.ui.theme.primaryColor1

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun BookingHolderLoader(
	modifier: Modifier = Modifier
) {
	Column(
		modifier = modifier
			.clip(RoundedCornerShape(20f))
			.background(primaryColor1)
			.padding(
				horizontal = 16.dp,
				vertical = 8.dp
			),
		verticalArrangement = Arrangement.spacedBy(8.dp),
		horizontalAlignment = Alignment.CenterHorizontally
	) {
		// Placeholder for FlowRow (Text + Tags)
		Row(
			modifier = Modifier
				.fillMaxWidth(),
			horizontalArrangement = Arrangement.SpaceBetween,
			verticalAlignment = Alignment.CenterVertically
		) {
			Box(
				modifier = Modifier
					.height(16.dp)
					.width(60.dp)
					.clip(RoundedCornerShape(4.dp))
					.then(shimmerEffect())
			)
			
			Box(
				modifier = Modifier
					.height(12.dp)
					.width(120.dp)
					.clip(RoundedCornerShape(4.dp))
					.then(shimmerEffect())
			)
		}
		FlowRow(
			modifier = Modifier
				.fillMaxWidth(),
			verticalArrangement = Arrangement.spacedBy(4.dp),
			horizontalArrangement = Arrangement.spacedBy(4.dp)
		) {
			// Placeholder for "Ready to Harvest on" text
			Box(
				modifier = Modifier
					.height(12.dp)
					.width(120.dp)
					.clip(RoundedCornerShape(4.dp))
					.then(shimmerEffect())
			)
			
			// Row for Tags
			Row(
				horizontalArrangement = Arrangement.spacedBy(10.dp)
			) {
				// Tag placeholder
				Box(
					modifier = Modifier
						.height(16.dp)
						.width(60.dp)
						.clip(RoundedCornerShape(4.dp))
						.then(shimmerEffect())
				)
				// Second Tag placeholder
				Box(
					modifier = Modifier
						.height(16.dp)
						.width(80.dp)
						.clip(RoundedCornerShape(4.dp))
						.then(shimmerEffect())
				)
			}
		}
		
		// Placeholder for CropOverview Row
		Row(
			modifier = Modifier
				.fillMaxWidth()
				.height(IntrinsicSize.Min),
			horizontalArrangement = Arrangement.spacedBy(16.dp),
		) {
			// Placeholder for CropOverview section
			Box(
				modifier = Modifier
					.weight(1f)
					.height(60.dp)
					.clip(RoundedCornerShape(8.dp))
					.then(shimmerEffect())
			)
			
			// Placeholder for Call Icon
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
						.then(shimmerEffect())
				)
			}
		}
	}

}
