package enp.oneroot.marketplace.home.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import enp.oneroot.marketplace.R
import enp.oneroot.marketplace.core.presentation.components.CropOverview
import enp.oneroot.marketplace.core.presentation.components.Tag
import enp.oneroot.marketplace.home.presentation.modals.CropOptHolderUi
import enp.oneroot.marketplace.ui.theme.accentColor1
import enp.oneroot.marketplace.ui.theme.accentColor2
import enp.oneroot.marketplace.ui.theme.greySecondary2
import enp.oneroot.marketplace.ui.theme.primaryColor1
import enp.oneroot.marketplace.ui.theme.secondaryColor1
import enp.oneroot.marketplace.ui.theme.secondaryColor2
import enp.oneroot.marketplace.ui.theme.secondaryColor2Trans1

/**
 * A composable function that displays a card-like holder of the crop information.
 *
 * This function renders a visually appealing card containing information about a specific crop
 * and its optimization status, such as whether it's ready for harvest, in distress, etc.
 * It also provides an action button to initiate a call related to the farm. This is used in the home
 * tab to display the list of crops with basic info so the buyer can make a choice to proceed further.
 *
 * @param modifier Modifier to be applied to the container.
 * @param cropOptHolderUi Data class holding the information to be displayed about the farm optimization.
 * It includes details about the crop, its status,
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun CropOptHolder(
	modifier: Modifier = Modifier,
	cropOptHolderUi: CropOptHolderUi,
	onClick: (String) -> Unit,
	createCall: (String, String) -> Unit,
) {
	Column (
		modifier = modifier
			.clip(RoundedCornerShape(20f))
			.background(primaryColor1)
			.clickable {
				onClick(cropOptHolderUi.crop.cropId)
			}
			.padding(
				horizontal = 16.dp,
				vertical = 8.dp
			),
		verticalArrangement = Arrangement.spacedBy(8.dp)
	){
		FlowRow (
			modifier = Modifier
				.fillMaxWidth(),
			verticalArrangement = Arrangement.spacedBy(4.dp),
			horizontalArrangement = Arrangement.spacedBy(4.dp)
		) {
			// label to show if the crop is ready to harvest or not
	//			if (cropOptHolderUi.readyToHarvest) {
	//				Text(
//						text = if(cropOptHolderUi.crop.isVerified) stringResource(R.string.ready_to_harvest_on)
	//					else stringResource(R.string.may_be_this_week),
	//					style = MaterialTheme.typography.bodySmall,
	//					color = greySecondary2
	//				)
	//			}
			Row (
				horizontalArrangement = Arrangement.spacedBy(8.dp)
			) {
				// Tag to show verified ready to harvest
				if (cropOptHolderUi.readyToHarvest && cropOptHolderUi.crop.isVerified) {
					Tag(
						bgColor = secondaryColor2,
						text = stringResource(R.string.pakka_ready)
					)
				}else if (cropOptHolderUi.readyToHarvest){
					Tag(
						bgColor = accentColor1,
						text = stringResource(R.string.may_be_ready)
					)
				}
				
				//tag to denote if there is emergency in selling the crop
				if (cropOptHolderUi.distress) {
					Tag(
						bgColor = accentColor2,
						text = stringResource(R.string.ready_now)
					)
				}
			}
		}
		
		Row(
			modifier = Modifier
				.fillMaxWidth()
				.height(IntrinsicSize.Min),
		) {
			// basic info of the crop
			CropOverview(
				modifier = Modifier
					.weight(1f),
				cropOverviewUi = cropOptHolderUi.crop
			)
			
			Column (
				modifier = Modifier
					.fillMaxHeight(),
				verticalArrangement = Arrangement.Center,
				horizontalAlignment = Alignment.End
			){
				// call button
				IconButton(
					modifier = Modifier
						.clip(CircleShape)
						.background(secondaryColor2Trans1),
					onClick = {
						createCall(
							cropOptHolderUi.farmerId,
							cropOptHolderUi.crop.cropId
						)
					}
				) {
					Icon(
						imageVector = ImageVector.vectorResource(id = R.drawable.ic_call),
						contentDescription = "Call",
						tint = secondaryColor1
					)
				}
			}
		}
	}
}

@Preview
@Composable
private fun FarmOptHolderPreview() {
	CropOptHolder(
		modifier = Modifier
			.fillMaxWidth(),
		cropOptHolderUi = CropOptHolderUi(
			readyToHarvest = TODO(),
			distress = TODO(),
			crop = TODO(),
			farmerId = TODO()
		),
		onClick = { },
		createCall = { a, b -> },
	)
}