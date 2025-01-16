package com.example.markhetbuyerclient.bookings.presentation

import android.content.Intent
import android.net.Uri
import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.markhetbuyerclient.R
import com.example.markhetbuyerclient.bookings.presentation.components.BookingHolder
import com.example.markhetbuyerclient.bookings.presentation.components.BookingStatusBar
import com.example.markhetbuyerclient.bookings.presentation.modals.toBookingUi
import com.example.markhetbuyerclient.bookings.presentation.state.BookingState
import com.example.markhetbuyerclient.core.presentation.components.ButtonType
import com.example.markhetbuyerclient.core.presentation.components.CustomAppBar
import com.example.markhetbuyerclient.core.presentation.components.CustomButton
import com.example.markhetbuyerclient.ui.theme.dangerColor
import com.example.markhetbuyerclient.ui.theme.surfaceColor
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import com.example.markhetbuyerclient.calls.presentation.state.ServiceNumState
import com.mixpanel.android.mpmetrics.MixpanelAPI
import org.json.JSONObject
import org.koin.compose.koinInject

@Composable
fun BookingDetailsScreen(
	navController: NavController,
	modifier: Modifier = Modifier,
	reservationId: String,
	getReservationById: (String) -> Unit,
	reservationState: BookingState,
	serviceNumberState: ServiceNumState,
	createCall: (String, String) -> Unit,
	clearServiceNumState: () -> Unit,
	cancelBookings: (String) -> Unit,
	updateReservationState: BookingState
) {
	val TAG = "BookingDetailsScreen"
	
	val context = LocalContext.current
	val mixPanel: MixpanelAPI = koinInject()
	LaunchedEffect(Unit) {
		getReservationById(reservationId)
//		mixPanel.track("Page", JSONObject().apply {
//			put("name", "BookingDetails")
//		})
		Log.d(TAG, "Triggered")
	}
	val booking by remember(reservationState.data) {
		mutableStateOf(reservationState.data?.toBookingUi(context))
	}
	
	var loadingIndicator by remember {
		mutableStateOf(false)
	}
	var serviceNumber by remember(serviceNumberState) {
		mutableStateOf(serviceNumberState.data)
	}
	
	LaunchedEffect(serviceNumberState) {
		if (serviceNumberState.success) {
			serviceNumber = serviceNumberState.data
			val dialIntent = Intent(Intent.ACTION_DIAL).apply {
				data = Uri.parse("tel:$serviceNumber")
			}
			context.startActivity(dialIntent)
			clearServiceNumState()
		}
	}
	LaunchedEffect(serviceNumberState.loading) {
		loadingIndicator = serviceNumberState.loading
	}
	LaunchedEffect(updateReservationState.loading) {
		loadingIndicator = updateReservationState.loading
	}
	LaunchedEffect(updateReservationState.success) {
		if (updateReservationState.success){
			navController.popBackStack()
		}
	}
	Scaffold(
		topBar = {
			CustomAppBar(
				title = stringResource(R.string.booking_details),
				onBackClick = {
					navController.popBackStack()
				}
			)
		}
	) { innerPadding ->
		Box(
			modifier = modifier
				.fillMaxSize()
				.background(surfaceColor)
				.padding(innerPadding)
		){
			Column(
				modifier = Modifier
					.fillMaxSize()
					.padding(16.dp)
					.verticalScroll(rememberScrollState()),
				verticalArrangement = Arrangement.spacedBy(16.dp)
			) {
				Log.d(TAG, "Column")
				if (booking != null) {
					BookingHolder(
						bookingUi = booking!!,
						callButton = false,
						onClick = {},
						createCall = { toId, cropId ->
						
						},
					)
					
					BookingStatusBar(
						bookingStatus = booking!!.status
					)
					
					Column(
						verticalArrangement = Arrangement.spacedBy(8.dp)
					) {
						Row(
							horizontalArrangement = Arrangement.spacedBy(16.dp)
						) {
							CustomButton(
								text = stringResource(R.string.call_farmer),
								icon = R.drawable.ic_outline_call,
								onClick = {
									createCall(booking!!.farmerId, booking!!.crop.cropId)
									mixPanel.track("Call", JSONObject().apply {
										put("source", "BookingDetails")
									})
								},
								buttonType = ButtonType.SECONDARY,
								modifier = Modifier
									.weight(1f)
							)
							
//							CustomButton(
//								text = "Farm Location",
//								icon = R.drawable.ic_location,
//								onClick = {
//
//								},
//								modifier = Modifier
//									.weight(1f)
//							)
						}
						
						Button(
							onClick = {
								cancelBookings(booking!!.reservationId)
								mixPanel.track("Reservation", JSONObject().apply {
									put("action", "Cancel")
								})
							},
							modifier = modifier
								.fillMaxWidth()
								.padding(vertical = 8.dp),
							shape = RoundedCornerShape(20f),
							colors = ButtonDefaults.buttonColors(
								containerColor = (dangerColor.copy(alpha = 0.1f)),
								contentColor = dangerColor,
							),
						) {
							Row (
								horizontalArrangement = Arrangement.spacedBy(8.dp),
								verticalAlignment = Alignment.CenterVertically
							) {
								Text(
									text = stringResource(R.string.cancel_booking),
									color = dangerColor,
									style = MaterialTheme.typography.labelMedium
								)
							}
						}
					}
				}
			}
		}
	}
}