package com.example.markhetbuyerclient.bookings.presentation

import android.content.Intent
import android.net.Uri
import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.markhetbuyerclient.R
import com.example.markhetbuyerclient.bookings.presentation.components.BookingHolder
import com.example.markhetbuyerclient.bookings.presentation.components.BookingHolderLoader
import com.example.markhetbuyerclient.bookings.presentation.modals.BookingUi
import com.example.markhetbuyerclient.bookings.presentation.modals.toBookingUi
import com.example.markhetbuyerclient.bookings.presentation.state.BookingListState
import com.example.markhetbuyerclient.calls.presentation.state.ServiceNumState
import com.example.markhetbuyerclient.core.presentation.components.CustomAppBar
import com.example.markhetbuyerclient.core.presentation.components.LoadingOverlay
import com.example.markhetbuyerclient.ui.theme.greyPrimary3
import com.example.markhetbuyerclient.ui.theme.surfaceColor
import com.mixpanel.android.mpmetrics.MixpanelAPI
import org.json.JSONObject
import org.koin.compose.koinInject

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookingsScreen(
	modifier: Modifier = Modifier,
	bookingsListState: BookingListState,
	selectBooking: (String) -> Unit,
	serviceNumberState: ServiceNumState,
	createCall: (String, String) -> Unit,
	clearServiceNumState: () -> Unit
) {
	val context = LocalContext.current
	val mixPanel: MixpanelAPI = koinInject()
	val TAG = "BookingsScreen"
	var bookingList by remember {
		mutableStateOf(emptyList<BookingUi>())
	}
	LaunchedEffect(Unit) {
		mixPanel.track("Page", JSONObject().apply {
			put("name", "Bookings")
		})
	}
	LaunchedEffect(bookingsListState) {
		if (bookingsListState.success) {
			bookingList = bookingsListState.data.map { it.toBookingUi(context) }
			Log.d(TAG, "BookingsScreen: $bookingList")
		}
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
	Scaffold(
		topBar = {
			CustomAppBar(
				title = stringResource(R.string.bookings),
			)
		}
	) { innerPadding ->
		
		Box(
			modifier = modifier
				.fillMaxSize()
				.background(surfaceColor)
				.padding(innerPadding)
		){
			if (bookingList.isEmpty()) {
				if (bookingsListState.loading) {
					BookingHolderLoader(
						modifier = Modifier
							.padding(horizontal = 16.dp),
					)
				}else{
					BookingsNotPresent(
						modifier = Modifier
							.align(Alignment.Center)
					)
				}
			}else {
				LazyColumn(
					modifier = Modifier
						.fillMaxWidth()
						.padding(horizontal = 16.dp),
					verticalArrangement = Arrangement.spacedBy(4.dp),
				) {
					items(bookingList){
						Log.d(TAG, "Bookings: $it")
						BookingHolder(
							bookingUi = it,
							onClick = { reservationId ->
								selectBooking(reservationId)
							},
							createCall = { toId, cropId ->
								createCall(toId, cropId)
								mixPanel.track("Call", JSONObject().apply {
									put("source", "BookingHolder")
								})
							},
						)
					}
				}
			}
			
			LoadingOverlay(loadingIndicator)
		}
	}
}

@Preview
@Composable
private fun BookingsScreenPreview() {
	BookingsScreen(
		modifier = Modifier,
		bookingsListState = BookingListState(),
		selectBooking = { },
		serviceNumberState = ServiceNumState(),
		createCall = { a, b -> },
		clearServiceNumState = {  },
	)
}

@Preview
@Composable
private fun BookingsNotPresent(
	modifier: Modifier = Modifier
){
	Column(
		modifier = modifier
			.width(IntrinsicSize.Min)
			.padding(horizontal = 16.dp),
		verticalArrangement = Arrangement.spacedBy(10.dp),
	) {
		Image(
			modifier = Modifier
				.width(220.dp),
			painter = painterResource(R.drawable.img_no_bookings),
			contentDescription = "No Farms",
			contentScale = ContentScale.Crop
		)
		Text(
			text = stringResource(R.string.no_bookings),
			style = MaterialTheme.typography.bodyMedium,
			textAlign = TextAlign.Center,
			color = greyPrimary3
		)
	}
}