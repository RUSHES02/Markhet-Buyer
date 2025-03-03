package enp.oneroot.marketplace.home.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import enp.oneroot.marketplace.home.presentation.modals.FarmDetail
import enp.oneroot.marketplace.ui.theme.greyPrimary2
import enp.oneroot.marketplace.ui.theme.greyPrimary3

/**
 * Displays a row containing a label and its corresponding subheading, representing a detail about a farm.
 *
 * This composable is used to present key-value information in a structured and visually appealing manner.
 * It is typically used within a list or detail view of crop information.
 *
 * @param farmDetail The [FarmDetail] object containing the label and subheading to be displayed.
 *                   The `label` represents the key (e.g., "Location", "Size"), and the `subHeading`
 *                   represents its value (e.g., "California", "100 acres").
 *
 * @sample
 * ```kotlin
 *  FarmDetailHolder(farmDetail = FarmDetail("Location", "California"))
 * ```
 */
@Composable
fun CropDetailHolder(
	farmDetail: FarmDetail
){
	Row(
		modifier = Modifier
			.fillMaxWidth()
			.padding(
				horizontal = 20.dp,
				vertical = 8.dp
			),
		verticalAlignment = Alignment.CenterVertically,
		horizontalArrangement = Arrangement.spacedBy(2.dp)
	) {
		
		Column {
			// Display the label that displays the value
			Text(
				text = farmDetail.label,
				style = MaterialTheme.typography.labelMedium,
				color = greyPrimary2
			)
			
			// Display the subheading that displays the value type
			Text(
				text = farmDetail.subHeading,
				style = MaterialTheme.typography.titleSmall,
				color = greyPrimary3
			)
		}
	}
}

@Preview
@Composable
private fun FarmDetailHolderPreview(){
	CropDetailHolder(
		farmDetail = FarmDetail(
			label = "label",
			subHeading = "subHeading"
		)
	)
}