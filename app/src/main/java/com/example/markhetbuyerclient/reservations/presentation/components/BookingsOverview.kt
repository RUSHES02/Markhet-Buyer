package com.example.markhetbuyerclient.reservations.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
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
import com.example.markhetbuyerclient.reservations.presentation.modals.ReservationUi
import com.example.markhetbuyerclient.ui.theme.greyDark

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun BookingsOverview(
	modifier: Modifier = Modifier,
	bookingUi : ReservationUi
) {
	
	Column (
		modifier = modifier
			.clip(RoundedCornerShape(20f)),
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
					text = bookingUi.reservationDate
				)
				
				Tag(
 					text = bookingUi.price
				)
			}
		}
		
		bookingUi.crop.let { crop ->
			CropOverview(
				modifier = Modifier
					.weight(1f),
				cropOverviewUi = crop
			)
		}
		
	}
}

@Preview
@Composable
private fun BookingsHolderPreview() {
	BookingsOverview(
		modifier = TODO(),
		bookingUi = TODO()
	)
}