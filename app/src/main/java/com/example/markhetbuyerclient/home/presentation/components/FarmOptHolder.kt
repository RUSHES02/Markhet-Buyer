package com.example.markhetbuyerclient.home.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.markhetbuyerclient.R
import com.example.markhetbuyerclient.core.presentation.components.CropOverview
import com.example.markhetbuyerclient.core.presentation.components.Tag
import com.example.markhetbuyerclient.core.presentation.modal.CropOverviewUi
import com.example.markhetbuyerclient.home.presentation.modals.FarmOptHolderUi
import com.example.markhetbuyerclient.ui.theme.backgroundDefault
import com.example.markhetbuyerclient.ui.theme.greyDark
import com.example.markhetbuyerclient.ui.theme.neutral1
import com.example.markhetbuyerclient.ui.theme.neutral3

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun FarmOptHolder(
	modifier: Modifier = Modifier,
	farmOptHolderUi: FarmOptHolderUi,
	onClick: (String) -> Unit
) {
	Column (
		modifier = modifier
			.clip(RoundedCornerShape(20f))
			.border(1.dp, neutral3, RoundedCornerShape(20f))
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
					text = "Ready to Harvest on",
					lineHeight = 20.sp,
					fontSize = 12.sp,
					color = greyDark
				)
			}
			Row (
				horizontalArrangement = Arrangement.spacedBy(8.dp)
			) {
				if (farmOptHolderUi.readyToHarvest) {
					Tag(
						textSize = 16,
						text = "This Week"
					)
				}
				if (farmOptHolderUi.distress) {
					Tag(
						bgColor = neutral1,
						textColor = neutral3,
						textSize = 12,
						text = "Ready Now"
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
						.background(backgroundDefault),
					onClick = { }
				) {
					Icon(
						imageVector = ImageVector.vectorResource(id = R.drawable.ic_call),
						contentDescription = "Call"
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
	)
}