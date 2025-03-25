package enp.oneroot.marketplace.bookings.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.clevertap.android.sdk.CleverTapAPI
import enp.oneroot.marketplace.R
import enp.oneroot.marketplace.bookings.presentation.components.BookingCreatedDialog
import enp.oneroot.marketplace.bookings.presentation.state.BookingState
import enp.oneroot.marketplace.core.domain.CropTypes
import enp.oneroot.marketplace.core.presentation.components.CustomAppBar
import enp.oneroot.marketplace.core.presentation.components.CustomButton
import enp.oneroot.marketplace.home.presentation.components.DatePickerDialog
import enp.oneroot.marketplace.home.presentation.components.FilterTag
import enp.oneroot.marketplace.home.presentation.modals.FilterTagUi
import enp.oneroot.marketplace.mainContainer.presentation.navigation.BookingsNavGraph
import enp.oneroot.marketplace.mainContainer.presentation.navigation.HomeNavGraph
import enp.oneroot.marketplace.priceControl.domain.modal.Price
import enp.oneroot.marketplace.priceControl.presentation.components.PriceController
import enp.oneroot.marketplace.ui.theme.greyPrimary1
import enp.oneroot.marketplace.ui.theme.greySecondary4
import enp.oneroot.marketplace.ui.theme.surfaceColor
import com.mixpanel.android.mpmetrics.MixpanelAPI
import org.json.JSONObject
import org.koin.compose.koinInject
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
	val mixPanel: MixpanelAPI = koinInject()
	val cleverTap: CleverTapAPI = koinInject()
	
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
			name = stringResource(R.string.today),
			isSelected = false
		),
		FilterTagUi(
			name = stringResource(R.string.tomorrow),
			isSelected = false
		),
		FilterTagUi(
			name = stringResource(R.string.after_days, 1),
			isSelected = false
		),
		FilterTagUi(
			name = stringResource(R.string.after_days, 2),
			isSelected = false
		),
		FilterTagUi(
			name = stringResource(R.string.after_days, 3),
			isSelected = false
		),
		FilterTagUi(
			name = stringResource(R.string.after_days, 4),
			isSelected = false
		),
		FilterTagUi(
			name = stringResource(R.string.other),
			isSelected = false
		)
	)
	var bookingCreatedDialog by remember { mutableStateOf(false) }
	if (bookingCreatedDialog){
		BookingCreatedDialog(
			onDismiss = {
				bookingCreatedDialog = false
				navController.navigate(HomeNavGraph){
					popUpTo(HomeNavGraph){
						inclusive = true
					}
				}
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
			bookingCreatedDialog = true
		}
	}
	Scaffold(
		modifier = Modifier
			.fillMaxSize(),
		topBar = {
			CustomAppBar(
				title = stringResource(R.string.booking_preference),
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
					text = stringResource(R.string.booking_date),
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
									selectedTag = -1
								} else {
									selectedTag = i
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
					text = stringResource(R.string.price),
					style = MaterialTheme.typography.headlineMedium,
					color = greyPrimary1,
					textAlign = TextAlign.Left
				)
				
				Text(
					text = stringResource(R.string.select_price_sub),
					color = greySecondary4,
					style = MaterialTheme.typography.headlineSmall,
					textAlign = TextAlign.Left
				)
				
				PriceController(
					modifier = Modifier
						.fillMaxWidth(),
					priceObject = Price(
						price = reservationPrice,
						cropType = CropTypes.TENDER_COCONUT,
						cropVariety = ""
					),
					onPriceChange = { priceValue ->
						reservationPrice = priceValue.toDouble()
					},
				)
			}
			
			Spacer(modifier = Modifier.weight(1f))
			
			CustomButton(
				modifier = Modifier
					.fillMaxWidth(),
				text = stringResource(R.string.confirm),
				onClick = {
					createReservation(
						cropId,
						reservationPrice,
						selectedDate.format(formatter)
					)
					mixPanel.track("Reservation", JSONObject().apply {
						put("action", "Confirm")
						put("crop", createReservationState.data?.crop)
					})
					cleverTap.pushEvent("Reservation", mapOf(
						"action" to "Confirm",
						"crop" to createReservationState.data?.crop,
						"Identity" to "BUYER",
					))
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