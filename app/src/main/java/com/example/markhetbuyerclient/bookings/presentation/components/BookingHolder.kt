package com.example.markhetbuyerclient.bookings.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.markhetbuyerclient.ui.theme.neutral1
import com.example.markhetbuyerclient.ui.theme.neutral3
import com.example.markhetbuyerclient.ui.theme.neutral5

@Composable
fun BookingHolder(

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
			Box(
				modifier = Modifier
					.clip(RoundedCornerShape(50f))
					.background(neutral1)
					.padding(horizontal = 8.dp),
				contentAlignment = Alignment.Center,
			){
				Text(
					text =" Pending",
					fontSize = 14.sp,
					color = neutral5,
					fontWeight = FontWeight.SemiBold,
					lineHeight = 22.sp
				)
			}
			
			Text(
				text = "Booking ID: 12345",
				color = neutral5,
				fontSize = 12.sp,
			)
		}
		
		BookingsOverview(
			modifier = Modifier
				.border(1.dp, neutral3, RoundedCornerShape(20f))
		)
	}
}

@Preview
@Composable
private fun BookingHolderPreview() {
	BookingHolder()
}