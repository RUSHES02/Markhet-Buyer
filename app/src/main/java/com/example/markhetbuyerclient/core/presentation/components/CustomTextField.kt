package com.example.markhetbuyerclient.core.presentation.components

import android.util.Log
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.PointerIcon
import androidx.compose.ui.input.pointer.pointerHoverIcon
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.markhetbuyerclient.ui.theme.greyPrimary1
import com.example.markhetbuyerclient.ui.theme.greySecondary1
import com.example.markhetbuyerclient.ui.theme.greySecondary4
import com.example.markhetbuyerclient.ui.theme.greyTertiary1
import com.example.markhetbuyerclient.ui.theme.primaryColor3
import com.example.markhetbuyerclient.ui.theme.secondaryColor1
import com.example.markhetbuyerclient.ui.theme.secondaryColor2Trans1
import com.example.markhetbuyerclient.ui.theme.surfaceColor

@Composable
fun CustomTextField(
	modifier: Modifier = Modifier,
	label: String,
	placeholder: String,
	description: String = "",
	error: String = "",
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
	if (source.collectIsPressedAsState().value) {
		Log.d("OutlinedTextField", "interaction")
		onClick()
	}
	Column(
		modifier = Modifier
			.clickable{
				onClick()
			},
		verticalArrangement = Arrangement.spacedBy(8.dp),
		horizontalAlignment = Alignment.Start
	) {
		Text(
			modifier = Modifier
				.wrapContentHeight()
				.padding(),
			text = label,
			style = MaterialTheme.typography.bodyMedium,
			color = greySecondary1
		)
		
		if (description.isNotEmpty()) {
			Text(
				modifier = Modifier
					.wrapContentHeight()
					.padding(),
				text = description,
				style = MaterialTheme.typography.bodySmall,
				color = greySecondary4
			)
		}
		
		OutlinedTextField(
			modifier = modifier
				.wrapContentHeight()
				.pointerHoverIcon(icon = PointerIcon.Companion.Default),
			interactionSource = source,
			shape = RoundedCornerShape(20f),
			minLines = maxLines,
			maxLines = maxLines,
			value = value,
			readOnly = readOnly,
			textStyle = MaterialTheme.typography.titleSmall.copy(color = greyPrimary1),
			onValueChange = { onValueChange(it) },
			placeholder = {
				Text(
					modifier = Modifier
						.wrapContentHeight(),
					text = placeholder,
					style = MaterialTheme.typography.titleSmall,
					color = greyTertiary1
				)
			},
			colors = OutlinedTextFieldDefaults.colors(
				unfocusedContainerColor = surfaceColor,
				unfocusedBorderColor = greyTertiary1,
				unfocusedPlaceholderColor = greyTertiary1,
				focusedContainerColor = surfaceColor,
				focusedBorderColor = secondaryColor1,
				cursorColor = secondaryColor1,
				selectionColors = TextSelectionColors(handleColor = secondaryColor1, backgroundColor = secondaryColor2Trans1)
			),
			keyboardOptions = keyboardOptions?.copy(
				imeAction = if(actions == ImeActions.NEXT)ImeAction.Next else ImeAction.Done
			) ?: KeyboardOptions.Default.copy(
				imeAction = if(actions == ImeActions.NEXT)ImeAction.Next else ImeAction.Done
			)
		)
		
		if (error.isNotEmpty()) {
			Text(
				modifier = Modifier
					.wrapContentHeight()
					.padding(),
				text = error,
				style = MaterialTheme.typography.bodySmall,
				color = greySecondary1
			)
		}
		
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