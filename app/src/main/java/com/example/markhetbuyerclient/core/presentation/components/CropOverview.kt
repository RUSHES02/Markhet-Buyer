package com.example.markhetbuyerclient.core.presentation.components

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
import com.example.markhetbuyerclient.R
import com.example.markhetbuyerclient.core.presentation.modal.CropOverviewUi
import com.example.markhetbuyerclient.ui.theme.greyDark
import com.example.markhetbuyerclient.ui.theme.greyPrimary3
import com.example.markhetbuyerclient.ui.theme.greySecondary2
import com.example.markhetbuyerclient.ui.theme.greySecondary4
import com.example.markhetbuyerclient.ui.theme.neutral5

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
			Text(
				text = cropOverviewUi.name,
				style = MaterialTheme.typography.titleMedium,
				color = greySecondary2
			)
			if (cropOverviewUi.isFarmVerified) {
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
				if (cropOverviewUi.subHeading.isNotEmpty()) {
					VerticalDivider(
						thickness = 2.dp,
						color = greyPrimary3,
					)
				}
			}
			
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
			Text(
				text = cropOverviewUi.village,
				style = MaterialTheme.typography.titleMedium,
				color = greySecondary2
			)
			
			Box(
				modifier = Modifier
					.padding(horizontal = 2.dp)
					.size(3.dp)
					.background(color = greyDark, shape = CircleShape)
			)
			
			Text(
				text = cropOverviewUi.distance + " km Away",
				style = MaterialTheme.typography.titleMedium,
				color = greySecondary2
			)
		}
		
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
						VerticalDivider(color = neutral5)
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