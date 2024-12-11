package com.example.markhetbuyerclient.core.presentation.components

import android.util.Log
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.selection.TextSelectionColors
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.PointerIcon
import androidx.compose.ui.input.pointer.pointerHoverIcon
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.markhetbuyerclient.ui.theme.colorLabel
import com.example.markhetbuyerclient.ui.theme.colorText
import com.example.markhetbuyerclient.ui.theme.greyLight
import com.example.markhetbuyerclient.ui.theme.primaryColor


@Composable
fun CustomTextField(
	modifier: Modifier = Modifier,
	annotatedLabel: AnnotatedString? = null,
	label: String?,
	placeholder: String,
	trailingIcon: @Composable() (() -> Unit)? = null,
	maxLines: Int = 1,
	value: String,
	readOnly: Boolean = false,
	onValueChange: (String) -> Unit,
	keyboardOptions: KeyboardOptions? = null,
	actions: ImeActions = ImeActions.NEXT,
	onClick: () -> Unit = {}
) {
	
	val source = remember {
		MutableInteractionSource()
	}
	if ( source.collectIsPressedAsState().value) {
		Log.d("OutlinedTextField", "interaction")
		onClick()
	}
	Column(
		modifier = Modifier
			.clickable{
				onClick()
			}
	) {
		if (annotatedLabel != null) {
			Text(
				modifier = Modifier
					.padding()
					,
				text = annotatedLabel,
				fontSize = 14.sp,
				style = MaterialTheme.typography.bodySmall,
				color = colorText
			)
		} else if(label != null){
			Text(
				modifier = Modifier
					.wrapContentHeight()
					.padding(),
				text = label,
				fontSize = 14.sp,
				style = MaterialTheme.typography.bodySmall,
				color = colorText
			)
		}
		
		Spacer(modifier = Modifier.size(10.dp))
		OutlinedTextField(
			modifier = modifier
				.wrapContentHeight()
//				.pointerHoverIcon(icon = PointerIcon.Companion.Default)
//				.pointerInput(Unit) {
//					detectTapGestures(onTap = {
//						Log.d("OutlinedTextField", "Tap detected!")
//					})
//				}
				.clickable {
					Log.d("OutlinedTextField", "Clickable triggered!")
					onClick()
				},
			interactionSource = source,
			shape = RoundedCornerShape(30.dp),
			minLines = maxLines,
			maxLines = maxLines,
			value = value,
			readOnly = readOnly,
			textStyle = TextStyle(fontSize = 14.sp, color = colorText),
			onValueChange = { onValueChange(it) },
			placeholder = {
				Text(
					modifier = Modifier
						.wrapContentHeight(),
					text = placeholder,
					fontSize = 14.sp,
					color = colorLabel
				)
			},
			colors = OutlinedTextFieldDefaults.colors(
				unfocusedContainerColor = Color.White,
				unfocusedBorderColor = greyLight,
				unfocusedPlaceholderColor = greyLight,
				focusedContainerColor = Color.White,
				focusedBorderColor = greyLight,
				cursorColor = primaryColor,
				selectionColors = TextSelectionColors(handleColor = primaryColor, backgroundColor = Color.Transparent)
			),
			trailingIcon = trailingIcon,
			keyboardOptions = keyboardOptions?.copy(
				imeAction = if(actions == ImeActions.NEXT)ImeAction.Next else ImeAction.Done
			) ?: KeyboardOptions.Default.copy(
				imeAction = if(actions == ImeActions.NEXT)ImeAction.Next else ImeAction.Done
			)
		)
	}
}

@Preview
@Composable
private fun CustomTextFieldPreview() {
	CustomTextField(
		value = "",
		onValueChange = {},
		label = "Label",
		placeholder = "Placeholder")
}

enum class ImeActions{
	NEXT, Done
}