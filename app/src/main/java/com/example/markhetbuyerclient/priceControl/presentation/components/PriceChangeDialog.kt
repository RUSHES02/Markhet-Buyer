package com.example.markhetbuyerclient.priceControl.presentation.components

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.focusable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.markhetbuyerclient.core.presentation.components.CustomButton
import com.example.markhetbuyerclient.profile.presentation.state.UpdateDetailState
import com.example.markhetbuyerclient.ui.theme.backgroundDefault
import com.example.markhetbuyerclient.ui.theme.neutral4

@Composable
fun PriceChangeDialog(
	onDismiss: () -> Unit,
	updatePrice: (String, Double) -> Unit,
	priceState: UpdateDetailState,
	price: Double
) {
	
	val TAG = "PriceChangeDialog"
	val floatRegex = remember { Regex("^\\d*(\\.\\d{0,2})?\$") }
	
	var priceValue by remember {
		mutableStateOf(price.toString())
	}
	var isFocused by remember { mutableStateOf(true) }
	val focusRequester = remember { FocusRequester() }
	
	LaunchedEffect(priceState) {
		if (priceState.success){
			onDismiss()
		}
	}
	
	Dialog(
		onDismissRequest = {
			onDismiss()
		},
	) {
		Column(
			modifier = Modifier
				.fillMaxWidth()
				.background(Color.White)
				.padding(
					horizontal = 16.dp,
					vertical = 8.dp
				),
			horizontalAlignment = Alignment.CenterHorizontally,
			verticalArrangement = Arrangement.spacedBy(4.dp)
		){
			Row {
				Spacer(modifier = Modifier.weight(1f))
				
				Icon(
					modifier = Modifier
						.clickable{
							onDismiss()
						},
					imageVector = Icons.Default.Close,
					contentDescription = "Close"
				)
			}
			
			Row {
				Text(
					text = "At what price do you want to buy your crop ?",
					color = Color.Black,
					fontSize = 22.sp,
					lineHeight = 28.sp
				)
			}
			
			Row(
				modifier = Modifier
					.fillMaxWidth()
			) {
				Text(
					text = "Select your preferred price per nut",
					fontSize = 11.sp,
					lineHeight = 16.sp,
					color = neutral4
				)
				
			}
			
			Row (
				modifier = Modifier
					.fillMaxWidth(),
				horizontalArrangement = Arrangement.SpaceEvenly,
				verticalAlignment = Alignment.CenterVertically
			) {
				Icon(
					imageVector = Icons.Default.Remove,
					contentDescription = "Decrease",
					modifier = Modifier
						.clickable{
							priceValue = (priceValue.toDoubleOrNull()?.minus(0.5) ?: 0.0).toString()
						}
				)
				
				BasicTextField(
					value = priceValue.toString(),
					onValueChange = {
						if (it.isEmpty() || it.matches(floatRegex)) {
							priceValue = it
						}
					},
					keyboardOptions = KeyboardOptions.Default.copy(
						keyboardType = KeyboardType.Number
					),
					modifier = Modifier
						.clip(CircleShape)
						.background(backgroundDefault)
				){
					Box(
						modifier = Modifier
							.size(50.dp)
							.background(backgroundDefault)
							.focusRequester(focusRequester)
							.onFocusChanged { focusState ->
								isFocused = focusState.isFocused
							}
							.focusable(),
						
						contentAlignment = Alignment.Center
					) {
						Text(
							modifier = Modifier
								.align(Alignment.Center)
								.wrapContentHeight(),
							text = priceValue.toString(),
							fontSize = 18.sp,
							color = Color.Black,
							textAlign = TextAlign.Center,
						)
					}
				}
				
				
				Icon(
					imageVector = Icons.Default.Add,
					contentDescription = "Increase",
					modifier = Modifier
						.clickable{
							priceValue = (priceValue.toDoubleOrNull()?.plus(0.5) ?: 0.0).toString()
							Log.d(TAG, "Price Increment: ${priceValue}")
						}
				)
			}
			
			CustomButton(
				modifier = Modifier
					.fillMaxWidth(),
				text = "Done",
				onClick = {
					updatePrice("Naati", priceValue.toDouble())
					onDismiss()
				}
			)
		}
	}
}

@Preview
@Composable
private fun PriceChangeDialogPreview() {
	PriceChangeDialog(
		onDismiss = {  },
		updatePrice = {a, b ->  },
		priceState = UpdateDetailState(),
		price = 26.3
	)
}