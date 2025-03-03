package enp.oneroot.marketplace.home.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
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
import enp.oneroot.marketplace.core.presentation.components.shimmerEffect

/**
 * A composable function that displays a loading state for the Farm Details screen.
 *
 * This function uses a shimmer effect to provide a visual cue that content is being loaded.
 * It displays placeholder elements for various components of the Farm Details screen, including:
 * - Farm tags
 * - Crop overview
 * - Action buttons
 * - About farm section
 *
 * @param modifier Modifier to be applied to the outermost layout.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun CropDetailsLoading(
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
						.then(shimmerEffect())
				)
				Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
					Box(
						modifier = Modifier
							.height(16.dp)
							.width(60.dp)
							.clip(RoundedCornerShape(4.dp))
							.then(shimmerEffect())
					)
					Box(
						modifier = Modifier
							.height(16.dp)
							.width(80.dp)
							.clip(RoundedCornerShape(4.dp))
							.then(shimmerEffect())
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
						.then(shimmerEffect())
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
					.then(shimmerEffect())
			)
			Box(
				modifier = Modifier
					.weight(1f)
					.height(48.dp)
					.clip(RoundedCornerShape(8.dp))
					.then(shimmerEffect())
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
					.then(shimmerEffect())
			)
			Spacer(modifier = Modifier.height(8.dp))
			Box(
				modifier = Modifier
					.fillMaxWidth()
					.height(120.dp)
					.clip(RoundedCornerShape(8.dp))
					.then(shimmerEffect())
			)
		}
	}
}