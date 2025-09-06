package enp.oneroot.marketplace.core.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.FlowRowOverflow
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import enp.oneroot.marketplace.R
import enp.oneroot.marketplace.core.domain.CropTypes
import enp.oneroot.marketplace.core.presentation.modal.CropOverviewUi
import enp.oneroot.marketplace.ui.theme.greyPrimary3
import enp.oneroot.marketplace.ui.theme.greySecondary2
import enp.oneroot.marketplace.ui.theme.greySecondary4
import enp.oneroot.marketplace.ui.theme.secondaryColor1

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
		verticalArrangement = Arrangement.spacedBy(4.dp)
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
			if (cropOverviewUi.isVerified) { // if the farmer is verified
				Icon(
					imageVector = ImageVector.vectorResource(id = R.drawable.ic_verify),
					contentDescription = "Verified Farmer",
					tint = greySecondary2
				)
			}
		}

		if (cropOverviewUi.qty != null) {
			Row {
				// quantity of the crop that the farmer has. The unit varies with crop type
				Row(
					modifier = Modifier
						.height(IntrinsicSize.Min),
					verticalAlignment = Alignment.CenterVertically,
					horizontalArrangement = Arrangement.spacedBy(4.dp)
				) {
					Text(
						text = cropOverviewUi.qty,
						style = MaterialTheme.typography.labelLarge.copy(fontSize = 24.sp),
						color = greyPrimary3,
						lineHeight = 24.sp,
						overflow = TextOverflow.Ellipsis,
						maxLines = 1
					)
				}
			}
		}
		FlowRow  (
			modifier = Modifier
				.height(IntrinsicSize.Min),
			horizontalArrangement = Arrangement.spacedBy(4.dp),
			verticalArrangement = Arrangement.spacedBy(4.dp),
			overflow = FlowRowOverflow.Clip
		) {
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
			Icon(
				imageVector = ImageVector.vectorResource(id = R.drawable.ic_location),
				contentDescription = "Location",
				tint = secondaryColor1
			)
			// village text
			Text(
				text = cropOverviewUi.location,
				style = MaterialTheme.typography.titleMedium,
				color = greySecondary2,
				overflow = TextOverflow.Ellipsis,
				maxLines = 1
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

@Preview(showBackground = true)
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
			cropType = CropTypes.TENDER_COCONUT,
			location = "Allahabad",
			info = listOf(
				"Info1",
				"Info2",
				"Info3"
			),
		)
	)
}