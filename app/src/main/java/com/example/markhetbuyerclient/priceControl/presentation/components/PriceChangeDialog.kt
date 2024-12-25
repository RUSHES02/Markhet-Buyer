package com.example.markhetbuyerclient.priceControl.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.example.markhetbuyerclient.core.presentation.components.CustomButton
import com.example.markhetbuyerclient.profile.presentation.state.UpdateDetailState
import com.example.markhetbuyerclient.ui.theme.greyPrimary1
import com.example.markhetbuyerclient.ui.theme.greyPrimary3
import com.example.markhetbuyerclient.ui.theme.greySecondary4

@Composable
fun PriceChangeDialog(
	onDismiss: () -> Unit,
	updatePrice: (String, Double) -> Unit,
	priceState: UpdateDetailState,
	price: Double,
	focusRequester: FocusRequester
) {
	
	val TAG = "PriceChangeDialog"
	val floatRegex = remember { Regex("^\\d*(\\.\\d{0,2})?\$") }
	
	var priceValue by remember { mutableStateOf(TextFieldValue(price.toString())) }
	var price by remember { mutableStateOf(price.toString()) }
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
				.clip(RoundedCornerShape(20f))
				.background(Color.White)
				.padding(
					horizontal = 16.dp,
					vertical = 8.dp
				),
			horizontalAlignment = Alignment.CenterHorizontally,
			verticalArrangement = Arrangement.spacedBy(8.dp)
		){
			Row {
				Spacer(modifier = Modifier.weight(1f))
				
				Icon(
					modifier = Modifier
						.size(24.dp)
						.clickable{
							onDismiss()
						},
					imageVector = Icons.Default.Close,
					contentDescription = "Close",
					tint = greyPrimary3
				)
			}
			
			Row {
				Text(
					text = "At what price do you want to buy your crop ?",
					color = greyPrimary1,
					style = MaterialTheme.typography.headlineMedium
				)
			}
			
			Row(
				modifier = Modifier
					.fillMaxWidth()
			) {
				Text(
					text = "Select your preferred price per nut",
					color = greySecondary4,
					style = MaterialTheme.typography.headlineSmall
				)
				
			}
			
			PriceController(
				modifier = Modifier
					.fillMaxWidth(),
				price = priceValue.text.toDouble(),
				focusRequester = focusRequester,
				onPriceChange = {price ->
					priceValue = TextFieldValue(price.toString())
				},
			)
			
			CustomButton(
				modifier = Modifier
					.fillMaxWidth(),
				text = "Done",
				onClick = {
					updatePrice("Naati", priceValue.text.toDouble())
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
		onDismiss = { },
		updatePrice = { a, b -> },
		priceState = UpdateDetailState(),
		price = 26.3,
		focusRequester = FocusRequester(),
	)
}