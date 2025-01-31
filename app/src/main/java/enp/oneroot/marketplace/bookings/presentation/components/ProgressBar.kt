package enp.oneroot.marketplace.bookings.presentation.components

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import enp.oneroot.marketplace.R
import enp.oneroot.marketplace.bookings.domain.modal.BookingStatus
import enp.oneroot.marketplace.bookings.presentation.modals.BookingStatusUi
import enp.oneroot.marketplace.ui.theme.dangerColor
import enp.oneroot.marketplace.ui.theme.greyPrimary2
import enp.oneroot.marketplace.ui.theme.greyPrimary3
import enp.oneroot.marketplace.ui.theme.greyTertiary1
import enp.oneroot.marketplace.ui.theme.secondaryColor1

@Composable
fun BookingStatusBar(bookingStatus: BookingStatus) {
	var statusList = mutableListOf(
		listOf(
			BookingStatusUi(
				status = BookingStatus.INITIATED,
				heading = stringResource(R.string.booking_initiated),
				subheading = stringResource(R.string.bookinh_init_sub),
				barType = StatusBarType.COMPLETED
			),
		),
		listOf(
			BookingStatusUi(
				status = BookingStatus.PENDING,
				heading = stringResource(R.string.pending_head),
				subheading = stringResource(R.string.pending_sub),
				barType = StatusBarType.COMPLETED
			),
		),
		mutableListOf(
			BookingStatusUi(
				status = BookingStatus.BOOKED,
				heading = stringResource(R.string.booked_head),
				subheading = stringResource(R.string.booked_sub),
				barType = StatusBarType.COMPLETED
			),
			BookingStatusUi(
				status = BookingStatus.REJECTED,
				heading = stringResource(R.string.booked_head),
				subheading = stringResource(R.string.rejected_sub),
				barType = StatusBarType.FAILED
			),
		),
		mutableListOf(
			BookingStatusUi(
				status = BookingStatus.COMPLETED,
				heading = stringResource(R.string.completd_head),
				subheading = stringResource(R.string.completed_sub),
				barType = StatusBarType.COMPLETED
			),
			BookingStatusUi(
				status = BookingStatus.CANCELLED,
				heading =  stringResource(R.string.completd_head),
				subheading = stringResource(R.string.canceled_sub),
				barType = StatusBarType.FAILED
			),
		)
	)
	
	var found = false
	Column(
		modifier = Modifier
			.fillMaxWidth()
	) {
		statusList.forEachIndexed { index, list ->
			if (found){
				StatusTab(status = list[0].copy(barType = StatusBarType.INCOMPLETE), current = false)
			}else {
				list.forEach { status ->
					if (status.status == bookingStatus) {
						StatusTab(status = status, current = true)
						found = true
					}
				}
				if (!found) {
					StatusTab(status = list[0].copy(barType = StatusBarType.COMPLETED), current = false)
				}
			}
		}
	}
}

@Preview
@Composable
private fun BookingStatusBarPreview() {
	BookingStatusBar(
		bookingStatus = BookingStatus.COMPLETED
	)
}

@Composable
private fun StatusTab(status: BookingStatusUi, current: Boolean){
	Column (
		horizontalAlignment = Alignment.Start,
		verticalArrangement = Arrangement.spacedBy(2.dp)
	) {
		if (status.status != BookingStatus.INITIATED) {
			StatusLine(type = status.barType)
		}
		Row(
			horizontalArrangement = Arrangement.spacedBy(8.dp),
			verticalAlignment = Alignment.CenterVertically
		) {
			StatusStop(type = status.barType, current = current)
			Column(
				horizontalAlignment = Alignment.Start,
			) {
				Text(
					text = status.heading,
					style = MaterialTheme.typography.labelMedium,
					color = greyPrimary3
				)
				Text(
					text = if (status.barType != StatusBarType.INCOMPLETE) status.subheading else "",
					style = MaterialTheme.typography.bodySmall,
					color = greyPrimary2
				)
			}
		}
	}
}

@Composable
private fun StatusLine(type: StatusBarType){
	Box(
		modifier = Modifier
			.width(10.dp),
		contentAlignment = Alignment.Center
	) {
		Icon(
			imageVector = ImageVector.vectorResource(R.drawable.status_line),
			contentDescription = "",
			tint = if (type == StatusBarType.COMPLETED) secondaryColor1
			else if (type == StatusBarType.FAILED) dangerColor
			else greyTertiary1
		)
	}
}

@Composable
private fun StatusStop(type: StatusBarType, current: Boolean){
	Box(
		modifier = Modifier
			.size(10.dp)
			.border(
				width = 1.dp,
				shape = CircleShape,
				color = if (current && type == StatusBarType.COMPLETED) secondaryColor1
				else if (current && type == StatusBarType.FAILED) dangerColor
				else Color.Transparent
			)
			.padding(1.dp),
		contentAlignment = Alignment.Center
	) {
		Icon(
			imageVector = ImageVector.vectorResource(R.drawable.status_stop),
			contentDescription = "",
			tint = if (type == StatusBarType.COMPLETED) secondaryColor1
			else if (type == StatusBarType.FAILED) dangerColor
			else greyTertiary1
		)
	}
}

enum class StatusBarType {
	COMPLETED,
	INCOMPLETE,
	FAILED
}