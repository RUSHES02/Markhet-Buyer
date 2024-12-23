package com.example.markhetbuyerclient.reservations.presentation.components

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
import com.example.markhetbuyerclient.reservations.domain.modal.ReservationStatus
import com.example.markhetbuyerclient.ui.theme.neutral1
import com.example.markhetbuyerclient.ui.theme.neutral2
import com.example.markhetbuyerclient.ui.theme.neutral3
import com.example.markhetbuyerclient.ui.theme.neutral4
import com.example.markhetbuyerclient.ui.theme.neutral5

@Composable
fun StatusTag(status: ReservationStatus) {
	val bgColor = when(status){
		ReservationStatus.PENDING -> neutral1
		ReservationStatus.BOOKED -> neutral5
		ReservationStatus.REJECTED -> neutral3
		ReservationStatus.COMPLETED -> neutral2
		ReservationStatus.CANCELLED -> neutral4
	}
	val textColor = when(status){
		ReservationStatus.PENDING -> Color.Black
		ReservationStatus.BOOKED -> Color.White
		ReservationStatus.REJECTED -> Color.White
		ReservationStatus.COMPLETED -> Color.Black
		ReservationStatus.CANCELLED -> Color.White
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

fun getStatusTag(status: ReservationStatus): String {
	return when(status){
		ReservationStatus.PENDING -> "Pending"
		ReservationStatus.BOOKED -> "Booked"
		ReservationStatus.REJECTED -> "Rejected"
		ReservationStatus.COMPLETED -> "Completed"
		ReservationStatus.CANCELLED -> "Canceled"
	}
}

@Preview
@Composable
private fun StatusTagPreview() {
	StatusTag(
		status = ReservationStatus.CANCELLED
	)
}