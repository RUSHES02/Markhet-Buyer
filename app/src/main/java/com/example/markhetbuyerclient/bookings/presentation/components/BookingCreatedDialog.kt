package com.example.markhetbuyerclient.bookings.presentation.components

import android.content.Intent
import android.net.Uri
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.example.markhetbuyerclient.BuildConfig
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
	val context = LocalContext.current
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
			horizontalAlignment = Alignment.CenterHorizontally
		) {
			Image(
				modifier = Modifier
					.width(220.dp),
				painter = painterResource(R.drawable.img_booking_created),
				contentDescription = "No Farms",
				contentScale = ContentScale.Crop
			)
			
			Text(
				text = stringResource(R.string.booking_initiated),
				style = MaterialTheme.typography.bodyMedium,
				textAlign = TextAlign.Center,
				color = greyPrimary3
			)
			
			Row(
				horizontalArrangement = Arrangement.spacedBy(16.dp)
			) {
				CustomButton(
					text = stringResource(R.string.call_us),
					icon = R.drawable.ic_outline_call,
					onClick = {
						val dialIntent = Intent(Intent.ACTION_DIAL).apply {
							data = Uri.parse("tel:${BuildConfig.CUS_SER}")
						}
						context.startActivity(dialIntent)
						onDismiss()
					},
					buttonType = ButtonType.SECONDARY,
					modifier = Modifier
						.weight(1f)
				)
				
				CustomButton(
					text = stringResource(R.string.track_order_details),
					onClick = {
						onTrackOrder()
						onDismiss()
				    },
					modifier = Modifier
						.weight(1f)
				)
			}
			
			CustomButton(
				text = stringResource(R.string.find_more_farms),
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

@Preview
@Composable
private fun BookingCreatedDialogPreview() {
	BookingCreatedDialog(
		onDismiss = {  },
		onCall = {  },
		onTrackOrder = {  },
		onFindMoreFarms = {  }
	)
}