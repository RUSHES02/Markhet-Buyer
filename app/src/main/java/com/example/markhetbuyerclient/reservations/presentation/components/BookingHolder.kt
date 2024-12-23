package com.example.markhetbuyerclient.reservations.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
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
import com.example.markhetbuyerclient.core.presentation.modal.CropOverviewUi
import com.example.markhetbuyerclient.home.domain.modal.Coordinates
import com.example.markhetbuyerclient.home.domain.modal.Farmer
import com.example.markhetbuyerclient.home.domain.modal.TenderCoconut
import com.example.markhetbuyerclient.reservations.domain.modal.ReservationStatus
import com.example.markhetbuyerclient.reservations.presentation.modals.ReservationUi
import com.example.markhetbuyerclient.ui.theme.backgroundDefault
import com.example.markhetbuyerclient.ui.theme.neutral5

@Composable
fun BookingHolder(
	bookingUi : ReservationUi,
) {
	
	Column(
		verticalArrangement = Arrangement.spacedBy(8.dp)
	) {
		Row(
			modifier = Modifier
				.fillMaxWidth(),
			horizontalArrangement = Arrangement.SpaceBetween,
			verticalAlignment = Alignment.CenterVertically
		) {
			StatusTag(status = bookingUi.status)
			
			Text(
				text = "Booking ID: ${bookingUi.reservationId}",
				color = neutral5,
				fontSize = 12.sp,
			)
		}
		
		Row(
			modifier = Modifier
				.fillMaxWidth()
				.height(IntrinsicSize.Min)
				.padding(
					vertical = 16.dp,
					horizontal = 8.dp
				),
		) {
			BookingsOverview(
				modifier = Modifier
					.weight(1f),
				bookingUi = bookingUi,
			)
			
			Column(
				modifier = Modifier
					.fillMaxHeight(),
				verticalArrangement = Arrangement.Center,
				horizontalAlignment = Alignment.End
			) {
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
private fun BookingHolderPreview() {
	BookingHolder(
		bookingUi = ReservationUi(
			createdAt = "TODO()",
			reservationId = "TODO()",
			price = "@ 26.23",
			reservationDate = "TODO()",
			status = ReservationStatus.BOOKED,
			updatedAt = "TODO()",
			crop = CropOverviewUi(
				name = "TODO()",
				qty = "TODO()",
				cropId = "TODO()"
			)
		)
	)
}