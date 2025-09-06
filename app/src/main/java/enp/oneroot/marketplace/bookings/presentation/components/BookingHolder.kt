package enp.oneroot.marketplace.bookings.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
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
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import enp.oneroot.marketplace.R
import enp.oneroot.marketplace.bookings.domain.modal.BookingStatus
import enp.oneroot.marketplace.bookings.presentation.modals.BookingUi
import enp.oneroot.marketplace.core.domain.CropTypes
import enp.oneroot.marketplace.core.presentation.modal.CropOverviewUi
import enp.oneroot.marketplace.ui.theme.greySecondary4
import enp.oneroot.marketplace.ui.theme.primaryColor1
import enp.oneroot.marketplace.ui.theme.secondaryColor1
import enp.oneroot.marketplace.ui.theme.secondaryColor2Trans1

@Composable
fun BookingHolder(
	modifier: Modifier = Modifier,
	bookingUi : BookingUi,
	callButton: Boolean = true,
	onClick: (String) -> Unit,
	createCall: (String, String) -> Unit,
) {
	Column(
		modifier = modifier
			.clickable {
				onClick(bookingUi.reservationId)
			}
			.padding(
			),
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
				text = "Booking ID: ${bookingUi.reservationId.slice(0..5)}",
				style = MaterialTheme.typography.bodySmall,
				color = greySecondary4
			)
		}
		
		Row(
			modifier = Modifier
				.fillMaxWidth()
				.height(IntrinsicSize.Min)
				.clip(RoundedCornerShape(20f))
				.background(primaryColor1)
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
			
			if (callButton) {
				Column(
					modifier = Modifier
						.fillMaxHeight(),
					verticalArrangement = Arrangement.Center,
					horizontalAlignment = Alignment.End
				) {
					IconButton(
						modifier = Modifier
							.clip(CircleShape)
							.background(secondaryColor2Trans1),
						onClick = {
							createCall(
								bookingUi.farmerId,
								bookingUi.crop?.cropId ?: ""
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
}

@Preview
@Composable
private fun BookingHolderPreview() {
	BookingHolder(
		bookingUi = BookingUi(
			createdAt = "TODO()",
			reservationId = "TODO()",
			price = "@ 26.23",
			reservationDate = "TODO()",
			status = BookingStatus.BOOKED,
			updatedAt = "TODO()",
			crop = CropOverviewUi(
				name = "TODO()",
				qty = "TODO()",
				cropId = "TODO()",
				cropType = CropTypes.TENDER_COCONUT
				),
			farmerId = "TODO()",
		),
		onClick = { },
		modifier = TODO(),
		createCall = { a, b-> },
	)
}