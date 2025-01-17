package com.example.markhetbuyerclient.authentication.presentation.components

import android.view.KeyEvent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.focusable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.key.onKeyEvent
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.text.isDigitsOnly
import com.example.markhetbuyerclient.ui.theme.greySecondary1
import com.example.markhetbuyerclient.ui.theme.greyTertiary2
import com.example.markhetbuyerclient.ui.theme.secondaryColor1
import com.example.markhetbuyerclient.ui.theme.secondaryColor2Trans1

@Composable
fun OtpTextBox(
	modifier: Modifier = Modifier,
	number: Int?,
	focusRequester: FocusRequester,
	onFocusChanged: (Boolean) -> Unit,
	onNumberChanged: (Int?) -> Unit,
	onKeyboardBack: () -> Unit,
) {
	val text by remember(number) {
		mutableStateOf(
			TextFieldValue(
				text = number?.toString().orEmpty(),
				selection = TextRange(
					index = if(number != null) 1 else 0
				)
			)
		)
	}
	var isFocused by remember {
		mutableStateOf(false)
	}
	
	Box(
		modifier = modifier
			.size(80.dp)
			.wrapContentHeight()
			.border(
				1.dp,
				color = when {
					isFocused -> greySecondary1
					number.toString().isBlank() -> Color.Transparent
					else -> Color.Transparent
				}, shape = RoundedCornerShape(40f)
			)
			.padding(8.dp)
			.background(
				color = when {
					isFocused -> greyTertiary2
					number != null -> secondaryColor2Trans1
					else -> greyTertiary2
				},
				shape = RoundedCornerShape(40f)
			)
			.focusable()
			.focusRequester(focusRequester)
			.onFocusChanged { focusState ->
				isFocused = focusState.isFocused
			},
		contentAlignment = Alignment.Center
	) {
		BasicTextField(
			value = text,
			onValueChange = { newText ->
				val newNumber = newText.text
				if(newNumber.length <= 1 && newNumber.isDigitsOnly()) {
					onNumberChanged(newNumber.toIntOrNull())
				}
			},
			textStyle = MaterialTheme.typography.headlineLarge.copy(secondaryColor1, textAlign = TextAlign.Center),
			keyboardOptions = KeyboardOptions(
				keyboardType = KeyboardType.NumberPassword
			),
			modifier = Modifier
				.wrapContentHeight()
				.aspectRatio(1f)
				.padding(8.dp)
				.focusRequester(focusRequester)
				.onFocusChanged {
					isFocused = it.isFocused
					onFocusChanged(it.isFocused)
				}
				.onKeyEvent { event ->
					val didPressDelete = event.nativeKeyEvent.keyCode == KeyEvent.KEYCODE_DEL
					if(didPressDelete && number == null) {
						onKeyboardBack()
					}
					false
				},
			decorationBox = { innerBox ->
				innerBox()
				if(!isFocused && number == null) {
					Text(
						text = "-",
						textAlign = TextAlign.Center,
						color = secondaryColor1,
						style = MaterialTheme.typography.headlineMedium,
						modifier = Modifier
							.fillMaxSize()
							.wrapContentSize()
					)
				}
			}
		)
	}
}

@Preview
@Composable
private fun  OtpTextBoxPreview() {
	OtpTextBox(
		number = 1,
		focusRequester = remember { FocusRequester() },
		onFocusChanged = {},
		onKeyboardBack = {},
		onNumberChanged = {},
		modifier = Modifier
	)
}