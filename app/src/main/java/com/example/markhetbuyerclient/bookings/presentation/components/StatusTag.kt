package com.example.markhetbuyerclient.bookings.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.markhetbuyerclient.bookings.domain.modal.BookingStatus
import com.example.markhetbuyerclient.ui.theme.bookedColor
import com.example.markhetbuyerclient.ui.theme.cancelledColor
import com.example.markhetbuyerclient.ui.theme.dangerColor
import com.example.markhetbuyerclient.ui.theme.greyPrimary3
import com.example.markhetbuyerclient.ui.theme.pendingColor
import com.example.markhetbuyerclient.ui.theme.primaryColor3
import com.example.markhetbuyerclient.ui.theme.secondaryColor2Trans1
import com.example.markhetbuyerclient.ui.theme.secondaryColor2Trans2

@Composable
fun StatusTag(status: BookingStatus) {
	val bgColor = when(status){
		BookingStatus.PENDING -> pendingColor
		BookingStatus.BOOKED -> bookedColor
		BookingStatus.REJECTED -> dangerColor
		BookingStatus.COMPLETED -> secondaryColor2Trans1
		BookingStatus.CANCELLED -> cancelledColor
		BookingStatus.INITIATED -> pendingColor
	}
	val textColor = when(status){
		BookingStatus.PENDING -> greyPrimary3
		BookingStatus.BOOKED -> greyPrimary3
		BookingStatus.REJECTED -> primaryColor3
		BookingStatus.COMPLETED -> primaryColor3
		BookingStatus.CANCELLED -> primaryColor3
		BookingStatus.INITIATED -> pendingColor
	}
	Box(
		modifier = Modifier
			.clip(RoundedCornerShape(50f))
			.background(bgColor)
			.padding(
				horizontal = 8.dp,
				vertical = 4.dp
			),
		contentAlignment = Alignment.Center,
	){
		Text(
			text = getStatusTag(status),
			color = textColor,
			style = MaterialTheme.typography.labelMedium,
		)
	}
}

fun getStatusTag(status: BookingStatus): String {
	return when(status){
		BookingStatus.PENDING -> "Pending"
		BookingStatus.BOOKED -> "Booked"
		BookingStatus.REJECTED -> "Rejected"
		BookingStatus.COMPLETED -> "Completed"
		BookingStatus.CANCELLED -> "Canceled"
		BookingStatus.INITIATED -> "Initiated"
	}
}

@Preview(backgroundColor = 0xffffffff)
@Composable
private fun StatusTagPreview() {
	StatusTag(
		status = BookingStatus.COMPLETED
	)
}