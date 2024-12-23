package com.example.markhetbuyerclient.bookings.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.markhetbuyerclient.bookings.domain.modal.BookingStatus
import com.example.markhetbuyerclient.ui.theme.neutral1
import com.example.markhetbuyerclient.ui.theme.neutral2
import com.example.markhetbuyerclient.ui.theme.neutral3
import com.example.markhetbuyerclient.ui.theme.neutral4
import com.example.markhetbuyerclient.ui.theme.neutral5

@Composable
fun StatusTag(status: BookingStatus) {
	val bgColor = when(status){
		BookingStatus.PENDING -> neutral1
		BookingStatus.BOOKED -> neutral5
		BookingStatus.REJECTED -> neutral3
		BookingStatus.COMPLETED -> neutral2
		BookingStatus.CANCELLED -> neutral4
	}
	val textColor = when(status){
		BookingStatus.PENDING -> Color.Black
		BookingStatus.BOOKED -> Color.White
		BookingStatus.REJECTED -> Color.White
		BookingStatus.COMPLETED -> Color.Black
		BookingStatus.CANCELLED -> Color.White
	}
	Box(
		modifier = Modifier
			.clip(RoundedCornerShape(50f))
			.background(bgColor)
			.padding(horizontal = 8.dp),
		contentAlignment = Alignment.Center,
	){
		Text(
			text = getStatusTag(status),
			fontSize = 14.sp,
			color = textColor,
			fontWeight = FontWeight.SemiBold,
			lineHeight = 22.sp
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
	}
}

@Preview
@Composable
private fun StatusTagPreview() {
	StatusTag(
		status = BookingStatus.CANCELLED
	)
}