package enp.oneroot.marketplace.core.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.FlowRowOverflow
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import enp.oneroot.marketplace.R
import enp.oneroot.marketplace.core.presentation.modal.CropOverviewUi
import enp.oneroot.marketplace.ui.theme.greyPrimary3
import enp.oneroot.marketplace.ui.theme.greySecondary2
import enp.oneroot.marketplace.ui.theme.greySecondary4

/**
 * Composable to show crop overview details.
 *
 * This contains the name of the farmer, the verification tag of the farmer,
 * quantity of the crop, the list of sub-headings, village, the distance from the user,
 * and some info tags for additional information.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun CropOverview(
	modifier: Modifier = Modifier,
	cropOverviewUi: CropOverviewUi
) {
	Column (
		modifier = modifier,
	){
		Row(
			modifier = Modifier,
			horizontalArrangement = Arrangement.spacedBy(4.dp),
			verticalAlignment = Alignment.CenterVertically
		) {
			// Name of the farmer
			Text(
				text = cropOverviewUi.name,
				style = MaterialTheme.typography.titleMedium,
				color = greySecondary2
			)
			if (cropOverviewUi.isFarmVerified) { // if the farmer is verified
				Icon(
					imageVector = ImageVector.vectorResource(id = R.drawable.ic_verify),
					contentDescription = "Verified Farmer",
					tint = greySecondary2
				)
			}
		}
		
		FlowRow  (
			modifier = Modifier
				.height(IntrinsicSize.Min),
			horizontalArrangement = Arrangement.spacedBy(4.dp),
			verticalArrangement = Arrangement.spacedBy(4.dp),
			overflow = FlowRowOverflow.Clip
		) {
			// quantity of the crop that the farmer has. The unit varies with crop type
			Row(
				modifier = Modifier
					.height(IntrinsicSize.Min),
				verticalAlignment = Alignment.CenterVertically,
				horizontalArrangement = Arrangement.spacedBy(4.dp)
			) {
				Text(
					text = cropOverviewUi.qty,
					style = MaterialTheme.typography.labelLarge,
					color = greyPrimary3
				)
				// display the divider if there are any sub-heading
				if (cropOverviewUi.subHeading.isNotEmpty()) {
					VerticalDivider(
						thickness = 2.dp,
						color = greyPrimary3,
					)
				}
			}
			// if the sub-heading is not empty display the list. The content varies with crop type
			cropOverviewUi.subHeading.forEachIndexed { i, subHeading ->
				Row(
					modifier = Modifier
						.height(IntrinsicSize.Min),
					verticalAlignment = Alignment.CenterVertically,
					horizontalArrangement = Arrangement.spacedBy(4.dp)
				) {
					Text(
						text = subHeading,
						style = MaterialTheme.typography.titleMedium,
						color = greyPrimary3
					)
					// display the divider after each sub-heading except the last one
					if (i != cropOverviewUi.subHeading.lastIndex) {
						VerticalDivider(
							thickness = 2.dp,
							color = greyPrimary3,
						)
					}
				}
			}
		}
		
		Row(
			modifier = Modifier
				.height(IntrinsicSize.Min),
			horizontalArrangement = Arrangement.spacedBy(4.dp),
			verticalAlignment = Alignment.CenterVertically
		) {
			// village text
			Text(
				text = cropOverviewUi.village,
				style = MaterialTheme.typography.titleMedium,
				color = greySecondary2
			)
			// dot divider
			Box(
				modifier = Modifier
					.padding(horizontal = 2.dp)
					.size(3.dp)
					.background(color = greySecondary2, shape = CircleShape)
			)
			// distance text
			Text(
				text = cropOverviewUi.distance,
				style = MaterialTheme.typography.titleMedium,
				color = greySecondary2
			)
		}
		
		// list of extra info tags
		FlowRow(
			modifier = Modifier
				.padding(vertical = 2.dp)
				.height(IntrinsicSize.Min),
			verticalArrangement = Arrangement.spacedBy(2.dp),
			horizontalArrangement = Arrangement.spacedBy(4.dp)
		) {
			cropOverviewUi.info?.forEachIndexed { i, info ->
				Row(
					modifier = Modifier
						.height(IntrinsicSize.Min),
					verticalAlignment = Alignment.CenterVertically,
					horizontalArrangement = Arrangement.spacedBy(4.dp)
				) {
					Text(
						text = info,
						style = MaterialTheme.typography.bodySmall,
						color = greySecondary4
					)
					if (i != cropOverviewUi.subHeading.lastIndex) {
						VerticalDivider(color = greySecondary2)
					}
				}
			}
		}
	}
}

@Preview
@Composable
private fun CropOverviewPreview() {
	CropOverview(
		cropOverviewUi = CropOverviewUi(
			name = "Abhijaan",
			qty = "5000 Nuts",
			subHeading = listOf(
				"Info1",
				"Info2",
				"Info3",
			),
			cropId = "",
			distance = "0.3",
			village = "Allahabad",
			info = listOf(
				"Info1",
				"Info2",
				"Info3"
			),
		)
	)
}