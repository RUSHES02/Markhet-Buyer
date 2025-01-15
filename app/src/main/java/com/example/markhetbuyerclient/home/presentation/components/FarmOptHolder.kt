package com.example.markhetbuyerclient.home.presentation.components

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
import com.example.markhetbuyerclient.R
import com.example.markhetbuyerclient.core.domain.CropTypes
import com.example.markhetbuyerclient.core.presentation.components.CropOverview
import com.example.markhetbuyerclient.core.presentation.components.Tag
import com.example.markhetbuyerclient.home.presentation.modals.FarmOptHolderUi
import com.example.markhetbuyerclient.ui.theme.accentColor2
import com.example.markhetbuyerclient.ui.theme.greySecondary2
import com.example.markhetbuyerclient.ui.theme.primaryColor1
import com.example.markhetbuyerclient.ui.theme.secondaryColor1
import com.example.markhetbuyerclient.ui.theme.secondaryColor2Trans1

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun FarmOptHolder(
	modifier: Modifier = Modifier,
	farmOptHolderUi: FarmOptHolderUi,
	onClick: (String) -> Unit,
	createCall: (String, String) -> Unit,
) {
	Column (
		modifier = modifier
			.clip(RoundedCornerShape(20f))
			.background(primaryColor1)
			.clickable {
				onClick(farmOptHolderUi.crop.cropId)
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
			if (farmOptHolderUi.readyToHarvest) {
				Text(
					text = stringResource(R.string.ready_to_harvest_on),
					style = MaterialTheme.typography.bodySmall,
					color = greySecondary2
				)
			}
			Row (
				horizontalArrangement = Arrangement.spacedBy(8.dp)
			) {
				if (farmOptHolderUi.readyToHarvest) {
					Tag(
						text = stringResource(R.string.this_week)
					)
				}
				if (farmOptHolderUi.distress) {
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
			CropOverview(
				modifier = Modifier
					.weight(1f),
				cropOverviewUi = farmOptHolderUi.crop
			)
			
			Column (
				modifier = Modifier
					.fillMaxHeight(),
				verticalArrangement = Arrangement.Center,
				horizontalAlignment = Alignment.End
			){
				IconButton(
					modifier = Modifier
						.clip(CircleShape)
						.background(secondaryColor2Trans1),
					onClick = {
						createCall(
							farmOptHolderUi.farmerId,
							farmOptHolderUi.crop.cropId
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
	FarmOptHolder(
		modifier = Modifier
			.fillMaxWidth(),
		farmOptHolderUi = FarmOptHolderUi(
			readyToHarvest = TODO(),
			distress = TODO(),
			crop = TODO(),
			farmerId = TODO()
		),
		onClick = { },
		createCall = { a, b -> },
	)
}