package enp.oneroot.marketplace.home.presentation.components

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredWidth
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDefaults
import androidx.compose.material3.DisplayMode
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import enp.oneroot.marketplace.R
import enp.oneroot.marketplace.core.presentation.components.ButtonType
import enp.oneroot.marketplace.core.presentation.components.CustomButton
import enp.oneroot.marketplace.ui.theme.dangerColor
import enp.oneroot.marketplace.ui.theme.greyPrimary1
import enp.oneroot.marketplace.ui.theme.greyPrimary2
import enp.oneroot.marketplace.ui.theme.greyPrimary3
import enp.oneroot.marketplace.ui.theme.primaryColor1
import enp.oneroot.marketplace.ui.theme.secondaryColor1
import enp.oneroot.marketplace.ui.theme.secondaryColor2Trans2
import enp.oneroot.marketplace.ui.theme.surfaceColor
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * A custom composable to select date. This shows an error message if the date selected
 * is not valid eg less than today
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DatePickerDialog(
	modifier: Modifier = Modifier,
	onDismiss: () -> Unit,
	onContinue: (Date?) -> Unit,
) {
	
	val context = LocalContext.current
	val today = System.currentTimeMillis()
	// remember the state of the date picker
	val datePickerState = rememberDatePickerState(
		initialDisplayMode = DisplayMode.Picker,
		initialSelectedDateMillis = today,
	)
	// remember the selected date
	var formatedDate by remember { mutableStateOf("") }
	var date : Date = Date()
	// launch effect to update the selected date
	LaunchedEffect(key1 = datePickerState.selectedDateMillis, key2 = Unit) {
		val selectedDate = datePickerState.selectedDateMillis
		if (selectedDate != null) {
			date = Date(selectedDate)
			// format the date
			formatedDate = SimpleDateFormat("yyyy/MM/dd", Locale.getDefault()).format(date).toString()
		}
	}

	Dialog(
		onDismissRequest = { onDismiss() }
	) {
		Column(
			modifier = modifier
				.requiredWidth(360.dp)
				.background(surfaceColor, RoundedCornerShape(40f))
				.clip(RoundedCornerShape(40f))
			,
			horizontalAlignment = Alignment.CenterHorizontally,
			verticalArrangement = Arrangement.spacedBy(20.dp)
		) {
			DatePicker(
				modifier = Modifier
					.fillMaxWidth(),
				state = datePickerState,
				title = {
					Column(
						modifier = Modifier
							.padding(12.dp),
						horizontalAlignment = Alignment.CenterHorizontally,
						verticalArrangement = Arrangement.spacedBy(6.dp)
					) {
						// set the title of the date picker
						Text(
							modifier = Modifier
								.fillMaxWidth(),
							text = stringResource(R.string.choose_date_heading),
							style = MaterialTheme.typography.headlineLarge,
							color = greyPrimary1
						)
					}
				},
				headline = {
					Text(
						modifier = Modifier
							.wrapContentWidth()
							.padding(16.dp),
						text = formatedDate,
						style = MaterialTheme.typography.headlineMedium,
						color = greyPrimary2
					)
				},
				showModeToggle = false,
				// set the colors of the date picker
				colors = DatePickerDefaults.colors(
					yearContentColor = greyPrimary3,
					currentYearContentColor = greyPrimary3,
					selectedYearContentColor = greyPrimary3,
					selectedYearContainerColor = secondaryColor2Trans2,
					selectedDayContentColor = greyPrimary2,
					todayDateBorderColor = secondaryColor1,
					todayContentColor = greyPrimary3,
					headlineContentColor = greyPrimary2,
					subheadContentColor = greyPrimary1,
					containerColor = primaryColor1,
					weekdayContentColor = greyPrimary3,
					dayContentColor = greyPrimary2,
					titleContentColor = Color.Black,
					selectedDayContainerColor =
					if ( datePickerState.selectedDateMillis!! < today) {
						dangerColor.copy(alpha = 0.10f)
					}else {
						secondaryColor2Trans2
					},
				)
			)
			// check if the selected date is less than today then show the error message
			if ( datePickerState.selectedDateMillis!! < today) {
				Text(
					text = "Error! This date is unavailable",
					color = dangerColor,
					style = MaterialTheme.typography.labelMedium
				)
			}
			Row(
				modifier = Modifier
					.fillMaxWidth()
					.padding(16.dp),
				horizontalArrangement = Arrangement.spacedBy(16.dp)
			) {
				CustomButton(
					text = stringResource(R.string.cont),
					onClick = { onDismiss() },
					buttonType = ButtonType.SECONDARY,
					modifier = Modifier
						.weight(1f)
				)
				
				CustomButton(
					text = stringResource(R.string.reserve_farm),
					onClick = {
						// check if the selected date is less than today then show the error message
						if(datePickerState.selectedDateMillis!! < today){
							Toast.makeText(context,
								context.getString(R.string.date_warning), Toast.LENGTH_SHORT).show()
						}else {
							onContinue(date)
							onDismiss()
						}
					},
					modifier = Modifier
						.weight(1f)
				)
			}
		}
	}
}

@Preview
@Composable
fun DatePickerDialogPreview(){
	DatePickerDialog(onDismiss = { /*TODO*/ },  onContinue = {})
}