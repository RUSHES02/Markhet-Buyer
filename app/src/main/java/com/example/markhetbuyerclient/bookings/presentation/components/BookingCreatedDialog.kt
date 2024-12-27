package com.example.markhetbuyerclient.bookings.presentation.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.example.markhetbuyerclient.R
import com.example.markhetbuyerclient.core.presentation.components.ButtonType
import com.example.markhetbuyerclient.core.presentation.components.CustomButton
import com.example.markhetbuyerclient.ui.theme.greyPrimary3
import com.example.markhetbuyerclient.ui.theme.surfaceColor

@Composable
fun BookingCreatedDialog(
	onDismiss: () -> Unit,
	onCall: () -> Unit,
	onTrackOrder: () -> Unit,
	onFindMoreFarms: () -> Unit
) {
	
	Dialog (
		onDismissRequest = {
			onDismiss()
		}
	){
		Column(
			modifier = Modifier
				.fillMaxWidth()
				.clip(RoundedCornerShape(40f))
				.background(surfaceColor)
				.padding(
					horizontal = 16.dp,
					vertical = 8.dp
				),
			verticalArrangement = Arrangement.spacedBy(10.dp),
		) {
			Image(
				modifier = Modifier
					.width(220.dp),
				painter = painterResource(R.drawable.img_booking_created),
				contentDescription = "No Farms",
				contentScale = ContentScale.Crop
			)
			
			Text(
				text = "We couldn’t find any farms matching your request. Stay tuned for updates",
				style = MaterialTheme.typography.bodyMedium,
				textAlign = TextAlign.Center,
				color = greyPrimary3
			)
			
			Row(
				horizontalArrangement = Arrangement.spacedBy(16.dp)
			) {
				CustomButton(
					text = "Call Us",
					icon = R.drawable.ic_outline_call,
					onClick = {
						onCall()
						onDismiss()
					},
					buttonType = ButtonType.SECONDARY,
					modifier = Modifier
						.weight(1f)
				)
				
				CustomButton(
					text = "Track Order Details",
					onClick = {
						onTrackOrder()
						onDismiss()
				    },
					modifier = Modifier
						.weight(1f)
				)
			}
			
			CustomButton(
				text = "Find More Farms",
				onClick = {
					onFindMoreFarms()
					onDismiss()
				},
				modifier = Modifier
					.fillMaxWidth()
			)
		}
	}
}