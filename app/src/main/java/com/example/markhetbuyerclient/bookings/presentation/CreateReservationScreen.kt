package com.example.markhetbuyerclient.bookings.presentation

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
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.markhetbuyerclient.bookings.presentation.state.ReservationState
import com.example.markhetbuyerclient.core.presentation.components.CustomButton
import com.example.markhetbuyerclient.home.presentation.components.DatePickerDialog
import com.example.markhetbuyerclient.home.presentation.components.FilterTag
import com.example.markhetbuyerclient.home.presentation.modals.FilterTagUi
import com.example.markhetbuyerclient.priceControl.presentation.components.PriceController
import com.example.markhetbuyerclient.ui.theme.neutral4
import java.time.LocalDate
import java.time.ZoneId
import java.time.format.DateTimeFormatter

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun CreateReservationScreen(
	navController: NavController,
	cropId: String,
	initialPrice: Double,
	createReservation: (String, Double, String) -> Unit,
	createReservationState: ReservationState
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
	
	LaunchedEffect(key1 = createReservationState){
		if (createReservationState.success){
		
		}
	}
	Scaffold(
		modifier = Modifier
			.fillMaxSize(),
		topBar = {
			TopAppBar(
				title = {
					Text(
						modifier = Modifier,
						textAlign = TextAlign.Center,
						text = "Filters",
						fontSize = 21.sp
					)
				},
				navigationIcon = {
					IconButton(
						onClick = {
							navController.popBackStack()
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
		Column(
			modifier = Modifier
				.fillMaxSize()
				.padding(innerPadding)
				.padding(16.dp),
			verticalArrangement = Arrangement.spacedBy(28.dp),
			horizontalAlignment = Alignment.CenterHorizontally
		){
			Column(
				modifier = Modifier,
				verticalArrangement = Arrangement.spacedBy(16.dp)
			) {
				Text(
					text = "When do you want to book the farm?",
					color = Color.Black,
					fontSize = 22.sp,
					lineHeight = 28.sp
				)
				
				FlowRow (
					horizontalArrangement = Arrangement.spacedBy(8.dp),
					verticalArrangement = Arrangement.spacedBy(8.dp)
				) {
					dates.forEachIndexed { i, tag ->
						FilterTag(
							filterTag = tag.copy(
								name = if (i == 5 && selectedTag == 5) selectedDate.format(formatter) else dates[i].name,
								isSelected = i == selectedTag
							),
							onClick = {
								selectedTag = i
								if (i == 5){
									showDatePicker = true
								}else {
									selectedDate = today.plusDays(i.toLong())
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
					color = Color.Black,
					fontSize = 22.sp,
					lineHeight = 28.sp
				)
				
				Text(
					text = "Select your preferred price per nut",
					fontSize = 11.sp,
					lineHeight = 16.sp,
					color = neutral4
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
	CreateReservationScreen(
		navController = rememberNavController(),
		cropId = "",
		initialPrice = 23.7,
		createReservation = { a, b, c -> },
		createReservationState = ReservationState(),
	)
}