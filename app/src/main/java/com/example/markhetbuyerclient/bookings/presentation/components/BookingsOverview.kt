package com.example.markhetbuyerclient.bookings.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.markhetbuyerclient.core.presentation.components.CropOverview
import com.example.markhetbuyerclient.core.presentation.components.Tag
import com.example.markhetbuyerclient.core.presentation.modal.CropOverviewUi
import com.example.markhetbuyerclient.ui.theme.greyDark

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun BookingsOverview(
	modifier: Modifier = Modifier
) {
	
	Column (
		modifier = modifier
			.clip(RoundedCornerShape(20f))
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
			Text(
				text = "Booking for ",
				lineHeight = 20.sp,
				fontSize = 12.sp,
				color = greyDark
			)
			
			Row (
				horizontalArrangement = Arrangement.spacedBy(8.dp)
			) {
				Tag(
					text = "This Week"
				)
				
				Tag(
 					text = "@ 26"
				)
			}
		}
		
		CropOverview(
			cropOverviewUi = CropOverviewUi(
				name = "",
				qty = "",
				subHeading = emptyList(),
				cropId = ""
			)
		)
	}
}

@Preview
@Composable
private fun BookingsHolderPreview() {
	BookingsOverview()
}