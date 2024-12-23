package com.example.markhetbuyerclient.bookings.presentation

import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.markhetbuyerclient.bookings.presentation.components.BookingHolder
import com.example.markhetbuyerclient.bookings.presentation.modals.BookingUi
import com.example.markhetbuyerclient.bookings.presentation.modals.toBookingUi
import com.example.markhetbuyerclient.bookings.presentation.state.BookingListState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookingsScreen(
	modifier: Modifier = Modifier,
	bookingsListState: BookingListState
) {
	val TAG = "BookingsScreen"
	var bookingList by remember {
		mutableStateOf(emptyList<BookingUi>())
	}
	
	LaunchedEffect(bookingsListState) {
		if (bookingsListState.success) {
			bookingList = bookingsListState.data.map { it.toBookingUi() }
			Log.d(TAG, "BookingsScreen: $bookingList")
		}
	}
	
	Scaffold(
		topBar = {
			TopAppBar(
				title = {
					Text(
						modifier = Modifier,
						textAlign = TextAlign.Center,
						text = "Bookings",
						fontSize = 21.sp
					)
				},
				navigationIcon = {
					IconButton(
						onClick = {
						}
					) {
						Icon(
							imageVector = Icons.Default.ArrowBackIosNew,
							contentDescription = "Back"
						)
					}
				},
				expandedHeight = 50.dp
			)
		}
	) { innerPadding ->
		
		Box(
			modifier = modifier
				.fillMaxSize()
				.padding(innerPadding)
		){
			if (bookingsListState.loading) {
				CircularProgressIndicator(
					modifier = Modifier.align(Alignment.Center)
				)
			}else {
				if (bookingList.isNotEmpty()) {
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
							)
						}
					}
				}
			}
		}
	}
}

@Preview
@Composable
private fun BookingsScreenPreview() {
	BookingsScreen(
		modifier = Modifier,
		bookingsListState = BookingListState()
	)
}