package com.example.markhetbuyerclient.priceControl.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.focusable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.markhetbuyerclient.ui.theme.greySecondary1
import com.example.markhetbuyerclient.ui.theme.secondaryColor1
import com.example.markhetbuyerclient.ui.theme.secondaryColor2Trans2

@Composable
fun PriceController(
	modifier: Modifier = Modifier,
	price: Double,
	onPriceChange: (Double) -> Unit,
	focusRequester: FocusRequester,
) {
	var price by remember { mutableStateOf(price.toString()) }
	val floatRegex = remember { Regex("^\\d*(\\.\\d{0,2})?\$") }
	LaunchedEffect(price) {
		onPriceChange(price.toDouble())
	}
	Row (
		modifier = modifier,
		horizontalArrangement = Arrangement.SpaceEvenly,
		verticalAlignment = Alignment.CenterVertically
	) {
		Icon(
			imageVector = Icons.Default.Remove,
			contentDescription = "Decrease",
			tint = greySecondary1,
			modifier = Modifier
				.clickable{
					price = (price.toDoubleOrNull()?.plus(0.25) ?: 0.0).toString()
				}
		)
		
		BasicTextField(
			value = price,
			onValueChange = {
				if (it.isNotEmpty() && it.matches(floatRegex)) {
					price = it
				}
			},
			keyboardOptions = KeyboardOptions.Default.copy(
				keyboardType = KeyboardType.Number
			),
			cursorBrush = SolidColor(secondaryColor1),
			textStyle = MaterialTheme.typography.titleMedium.copy(color = secondaryColor1, textAlign = TextAlign.Center),
			modifier = Modifier
				.clip(RoundedCornerShape(20f))
				.background(secondaryColor2Trans2)
				.focusable()
				.focusRequester(focusRequester)
				.padding(
					vertical = 8.dp,
					horizontal = 16.dp
				),
		)
		
		Icon(
			imageVector = Icons.Default.Add,
			contentDescription = "Increase",
			tint = greySecondary1,
			modifier = Modifier
				.clickable{
					price = (price.toDoubleOrNull()?.plus(0.25) ?: 0.0).toString()
				}
		)
	}
}