package enp.oneroot.marketplace.bookings.presentation

import android.content.Intent
import android.net.Uri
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
import com.clevertap.android.sdk.CleverTapAPI
import com.mixpanel.android.mpmetrics.MixpanelAPI
import enp.oneroot.marketplace.R
import enp.oneroot.marketplace.analytics.Analytics
import enp.oneroot.marketplace.analytics.CallAnalytics
import enp.oneroot.marketplace.bookings.presentation.components.BookingHolder
import enp.oneroot.marketplace.bookings.presentation.components.BookingHolderLoader
import enp.oneroot.marketplace.bookings.presentation.modals.BookingUi
import enp.oneroot.marketplace.bookings.presentation.modals.toBookingUi
import enp.oneroot.marketplace.bookings.presentation.state.BookingListState
import enp.oneroot.marketplace.calls.presentation.state.CreateCallState
import enp.oneroot.marketplace.calls.presentation.state.ServiceNumState
import enp.oneroot.marketplace.core.presentation.components.CustomAppBar
import enp.oneroot.marketplace.core.presentation.components.LoadingOverlay
import enp.oneroot.marketplace.core.presentation.utils.getCropType
import enp.oneroot.marketplace.ui.theme.greyPrimary3
import enp.oneroot.marketplace.ui.theme.surfaceColor
import org.json.JSONObject
import org.koin.compose.koinInject

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookingsScreen(
    modifier: Modifier = Modifier,
    bookingsListState: BookingListState,
    selectBooking: (String) -> Unit,
    serviceNumberState: CreateCallState,
    createCall: (String, String) -> Unit,
    clearCallState: () -> Unit
) {
	val context = LocalContext.current
//	val mixPanel: MixpanelAPI = koinInject()
//	val cleverTap: CleverTapAPI = koinInject()
	val analytics: Analytics = koinInject()
	var bookingList by remember {
		mutableStateOf(emptyList<BookingUi>())
	}
	LaunchedEffect(Unit) {
		analytics.reservation.trackBookingsPage()
	}
	LaunchedEffect(bookingsListState) {
		if (bookingsListState.success) {
			bookingList = bookingsListState.data.map { it.toBookingUi(context) }
		}
	}
	
	var loadingIndicator by remember {
		mutableStateOf(false)
	}
	var serviceNumber by remember(serviceNumberState) {
		mutableStateOf(serviceNumberState.phoneNumber)
	}
	LaunchedEffect(serviceNumberState) {
		if (serviceNumberState.success) {
			serviceNumber = serviceNumberState.phoneNumber
			val dialIntent = Intent(Intent.ACTION_DIAL).apply {
				data = Uri.parse("tel:$serviceNumber")
			}
			context.startActivity(dialIntent)
			clearCallState()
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
						BookingHolder(
							bookingUi = it,
							onClick = { reservationId ->
								selectBooking(reservationId)
							},
							createCall = { toId, cropId ->
								createCall(toId, cropId)
								analytics.call.trackCallSource(
									source = CallAnalytics.CallSource.BOOKING_HOLDER,
									farmerId = toId,
									cropType = getCropType(it.crop!!.name)
								)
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
		serviceNumberState = CreateCallState(),
		createCall = { a, b -> },
		clearCallState = {  },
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
			painter = painterResource(R.drawable.img_no_farms),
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