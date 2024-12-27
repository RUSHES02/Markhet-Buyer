package com.example.markhetbuyerclient.bookings.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.markhetbuyerclient.bookings.presentation.components.BookingCreatedDialog
import com.example.markhetbuyerclient.bookings.presentation.state.BookingState
import com.example.markhetbuyerclient.core.presentation.components.CustomAppBar
import com.example.markhetbuyerclient.core.presentation.components.CustomButton
import com.example.markhetbuyerclient.home.presentation.components.DatePickerDialog
import com.example.markhetbuyerclient.home.presentation.components.FilterTag
import com.example.markhetbuyerclient.home.presentation.modals.FilterTagUi
import com.example.markhetbuyerclient.home.presentation.navigation.HomeScreen
import com.example.markhetbuyerclient.mainContainer.presentation.navigation.BookingsNavGraph
import com.example.markhetbuyerclient.mainContainer.presentation.navigation.BottomNavScreens
import com.example.markhetbuyerclient.mainContainer.presentation.navigation.HomeNavGraph
import com.example.markhetbuyerclient.priceControl.presentation.components.PriceController
import com.example.markhetbuyerclient.ui.theme.greyPrimary1
import com.example.markhetbuyerclient.ui.theme.greySecondary4
import com.example.markhetbuyerclient.ui.theme.surfaceColor
import java.time.LocalDate
import java.time.ZoneId
import java.time.format.DateTimeFormatter

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun CreateBookingScreen(
	navController: NavController,
	cropId: String,
	initialPrice: Double,
	createReservation: (String, Double, String) -> Unit,
	createReservationState: BookingState
) {
	val today = LocalDate.now()
	var selectedDate = remember { LocalDate.now() }
	var selectedTag by remember { mutableIntStateOf(0) }
	val formatter = DateTimeFormatter.ofPattern("yyyy/MM/dd")
	var showDatePicker by remember { mutableStateOf(false) }
	var reservationPrice by remember { mutableStateOf(initialPrice) }
	
	val focusRequester = remember { FocusRequester() }
	if (showDatePicker){
		DatePickerDialog(
			onDismiss = {
				showDatePicker = false
			},
			onContinue = {
				selectedDate = it?.toInstant()?.atZone(ZoneId.systemDefault())?.toLocalDate() ?: today
				showDatePicker = false
			}
		)
	}
	var dates = listOf<FilterTagUi>(
		FilterTagUi(
			name = "Today",
			isSelected = false
		),
		FilterTagUi(
			name = "Tomorrow",
			isSelected = false
		),
		FilterTagUi(
			name = "After 1 day",
			isSelected = false
		),
		FilterTagUi(
			name = "After 2 day",
			isSelected = false
		),
		FilterTagUi(
			name = "After 3 day",
			isSelected = false
		),
		FilterTagUi(
			name = "After 4 day",
			isSelected = false
		),
		FilterTagUi(
			name = "Other",
			isSelected = false
		)
	)
	var bookingCreatedDialog by remember { mutableStateOf(false) }
	if (bookingCreatedDialog){
		BookingCreatedDialog(
			onDismiss = {
				bookingCreatedDialog = false
			},
			onCall = {
			
			},
			onTrackOrder = {
				navController.navigate(BookingsNavGraph){
					popUpTo(HomeNavGraph){
						inclusive = true
					}
				}
			},
			onFindMoreFarms = {
				navController.navigate(HomeNavGraph){
					popUpTo(HomeNavGraph){
						inclusive = true
					}
				}
			}
		)
	}
	LaunchedEffect(key1 = createReservationState){
		if (createReservationState.success){
		
		}
	}
	Scaffold(
		modifier = Modifier
			.fillMaxSize(),
		topBar = {
			CustomAppBar(
				title = "Booking Preference",
				onBackClick = {
					navController.popBackStack()
				},
			)
		}
	) { innerPadding ->
		Column(
			modifier = Modifier
				.fillMaxSize()
				.padding(innerPadding)
				.background(surfaceColor)
				.padding(16.dp),
			verticalArrangement = Arrangement.spacedBy(28.dp),
			horizontalAlignment = Alignment.CenterHorizontally
		){
			Column(
				modifier = Modifier
					.fillMaxWidth(),
				verticalArrangement = Arrangement.spacedBy(16.dp)
			) {
				Text(
					text = "When do you want to book the farm?",
					style = MaterialTheme.typography.headlineMedium,
					color = greyPrimary1,
					textAlign = TextAlign.Left
				)
				
				FlowRow (
					horizontalArrangement = Arrangement.spacedBy(8.dp),
					verticalArrangement = Arrangement.spacedBy(8.dp)
				) {
					dates.forEachIndexed { i, tag ->
						FilterTag(
							filterTag = tag.copy(
								name = if (i == 6 && selectedTag == 6) selectedDate.format(formatter) else dates[i].name,
								isSelected = i == selectedTag
							),
							onClick = {
								if (selectedTag == i) {
									selectedTag = -1 // Deselect if the same tag is clicked
								} else {
									selectedTag = i // Select the clicked tag
									if (i == 6) {
										showDatePicker = true
									} else {
										selectedDate = today.plusDays(i.toLong())
									}
								}
							}
						)
					}
				}
			}
			
			Column(
				modifier = Modifier,
				verticalArrangement = Arrangement.spacedBy(16.dp)
			) {
				Text(
					text = "At what price do you want to buy it ?",
					style = MaterialTheme.typography.headlineMedium,
					color = greyPrimary1,
					textAlign = TextAlign.Left
				)
				
				Text(
					text = "Select your preferred price per nut",
					color = greySecondary4,
					style = MaterialTheme.typography.headlineSmall,
					textAlign = TextAlign.Left
				)
				
				PriceController(
					modifier = Modifier
						.fillMaxWidth(),
					price = reservationPrice,
					focusRequester = focusRequester,
					onPriceChange = { price ->
						reservationPrice = price
					},
				)
			}
			
			Spacer(modifier = Modifier.weight(1f))
			
			CustomButton(
				modifier = Modifier
					.fillMaxWidth(),
				text = "Confirm",
				onClick = {
					createReservation(
						cropId,
						reservationPrice,
						selectedDate.format(formatter)
					)
				}
			)
		}
	}
}

@Preview
@Composable
private fun CreateReservationScreenPreview() {
	CreateBookingScreen(
		navController = rememberNavController(),
		cropId = "",
		initialPrice = 23.7,
		createReservation = { a, b, c -> },
		createReservationState = BookingState(),
	)
}