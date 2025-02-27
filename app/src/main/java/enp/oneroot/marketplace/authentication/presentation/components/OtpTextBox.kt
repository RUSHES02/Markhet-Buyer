package enp.oneroot.marketplace.authentication.presentation.components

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
import enp.oneroot.marketplace.ui.theme.greySecondary1
import enp.oneroot.marketplace.ui.theme.greyTertiary2
import enp.oneroot.marketplace.ui.theme.secondaryColor1
import enp.oneroot.marketplace.ui.theme.secondaryColor2Trans1

/**
 * A composable function that creates a single text box for an OTP (One-Time Password) input.
 *
 * ### Behavior:
 * - The box displays the entered digit or remains empty if no input is provided.
 * - The background and border colors change based on focus and input state.
 * - A "-" placeholder is shown when the field is empty and unfocused.
 * - Deletes the current digit when the backspace key is pressed.
 *
 * ### UI Properties:
 * - **Border Color:**
 *   - `greySecondary1` when focused.
 *   - `Color.Transparent` otherwise.
 * - **Background Color:**
 *   - `greyTertiary2` when unfocused.
 *   - `secondaryColor2Trans1` when a digit is entered.
 * - **Text Style:** Uses `MaterialTheme.typography.headlineLarge` with `secondaryColor1` color.
 *
 * @param modifier The modifier to be applied to the layout.
 * @param number The current digit displayed in the text box. Null if the box is empty.
 * @param focusRequester The FocusRequester for this text box to manage its focus state.
 * @param onFocusChanged A callback function that is invoked when the focus state of the text box changes.
 *                       It receives a Boolean indicating whether
 */
@Composable
fun OtpTextBox(
	modifier: Modifier = Modifier,
	number: Int?,
	focusRequester: FocusRequester,
	onFocusChanged: (Boolean) -> Unit,
	onNumberChanged: (Int?) -> Unit,
	onKeyboardBack: () -> Unit,
) {
	// Holds the text field value, ensuring the entered digit is correctly displayed.
	val text by remember(number) {
		mutableStateOf(
			TextFieldValue(
				text = number?.toString().orEmpty(),  // Convert the number to string, or empty if null.
				selection = TextRange(
					index = if (number != null) 1 else 0
				)  // Keep cursor position at the end.
			)
		)
	}
	// Tracks whether this field is currently focused.
	var isFocused by remember { mutableStateOf(false) }
	
	Box(
		modifier = modifier
			.size(80.dp)
			.wrapContentHeight()
			// Apply border color based on selection state
			.border(
				1.dp,
				color = when {
					isFocused -> greySecondary1
					number.toString().isBlank() -> Color.Transparent
					else -> Color.Transparent
				}, shape = RoundedCornerShape(40f)
			)
			.padding(8.dp)
			// Apply background color based on selection state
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
					// If backspace is pressed while the field is empty, trigger the backspace action.
					val didPressDelete = event.nativeKeyEvent.keyCode == KeyEvent.KEYCODE_DEL
					if(didPressDelete && number == null) {
						onKeyboardBack()
					}
					false
				},
			decorationBox = { innerBox ->
				innerBox()
				// Show a "-" placeholder when the field is empty and unfocused.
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