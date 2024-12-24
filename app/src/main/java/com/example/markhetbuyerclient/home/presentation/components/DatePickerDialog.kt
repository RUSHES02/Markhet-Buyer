package com.example.markhetbuyerclient.home.presentation.components

import android.util.Log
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.markhetbuyerclient.core.presentation.components.ButtonType
import com.example.markhetbuyerclient.core.presentation.components.CustomButton
import com.example.markhetbuyerclient.ui.theme.colorAlert
import com.example.markhetbuyerclient.ui.theme.colorHeading
import com.example.markhetbuyerclient.ui.theme.colorText
import com.example.markhetbuyerclient.ui.theme.primaryColor
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DatePickerDialog(
	modifier: Modifier = Modifier,
	onDismiss: () -> Unit,
	onContinue: (Date?) -> Unit,
) {
	
	val context = LocalContext.current
	val today = System.currentTimeMillis()
	val datePickerState = rememberDatePickerState(
		initialDisplayMode = DisplayMode.Picker,
		initialSelectedDateMillis = today,
	)
	
	var formatedDate by remember { mutableStateOf("") }
	var date : Date = Date()
	LaunchedEffect(key1 = datePickerState.selectedDateMillis, key2 = Unit) {
		val selectedDate = datePickerState.selectedDateMillis
		if (selectedDate != null) {
			date = Date(selectedDate)
			Log.d("date selected", date.toString())
			formatedDate = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(date).toString()
		}
	}
//
//	val label = buildAnnotatedString {
//		append(stringResource(R.string.please_enter_the) + " ")
//		withStyle(style = SpanStyle(fontWeight = FontWeight(500),
//			color = colorHeading
//		)
//		){
//			append(stringResource(R.string.expiry_date) + " ")
//		}
//		append(stringResource(R.string.select_expiry_date_message))
//	}
	Dialog(
		onDismissRequest = { onDismiss() }
	) {
		Column(
			modifier = modifier
				.requiredWidth(360.dp)
				.background(Color.White, RoundedCornerShape(30.dp))
				.clip(RoundedCornerShape(30.dp))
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
						Text(
							text = "Select date",
							fontSize = 20.sp,
							fontWeight = FontWeight.Bold,
							textAlign = TextAlign.Center,
							color = colorHeading
						)
					}
				},
				headline = {
					Text(
						modifier = Modifier
							.wrapContentWidth()
							.padding(16.dp),
						text = formatedDate,
//            fontSize = 16.sp,
						fontWeight = FontWeight.Bold,
						textAlign = TextAlign.Left,
						color = colorHeading
					)
				},
				showModeToggle = false,
				colors = DatePickerDefaults.colors(
					yearContentColor = Color.Black,
					currentYearContentColor = Color.Black,
					selectedYearContentColor = Color.Black,
					selectedYearContainerColor = primaryColor.copy(alpha = 0.08f),
					selectedDayContentColor = Color.Black,
					todayDateBorderColor = primaryColor,
					todayContentColor = Color.Black,
					headlineContentColor = colorHeading,
					subheadContentColor = colorText,
					containerColor = Color.White,
					weekdayContentColor = Color.Black,
					dayContentColor = colorHeading,
					titleContentColor = Color.Black,
					selectedDayContainerColor =
					if ( datePickerState.selectedDateMillis!! < today) {
						colorAlert.copy(alpha = 0.08f)
					}else {
						primaryColor.copy(alpha = 0.08f)
						
					},
				)
			)
			
			Row(
				modifier = Modifier
					.fillMaxWidth()
					.padding(16.dp),
				horizontalArrangement = Arrangement.spacedBy(16.dp)
			) {
				
				CustomButton(
					text = "Continue",
					onClick = { onDismiss() },
					buttonType = ButtonType.SECONDARY,
					modifier = Modifier
						.weight(1f)
				)
				
				CustomButton(
					text = "Reserve Farm",
					onClick = {
						if(datePickerState.selectedDateMillis!! <= today){
							Toast.makeText(context,
								"Please select a valid date", Toast.LENGTH_SHORT).show()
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