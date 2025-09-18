package enp.oneroot.marketplace.core.presentation.components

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
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import enp.oneroot.marketplace.R
import enp.oneroot.marketplace.ui.theme.dangerColor
import enp.oneroot.marketplace.ui.theme.greyPrimary1
import enp.oneroot.marketplace.ui.theme.greySecondary1
import enp.oneroot.marketplace.ui.theme.greySecondary4
import enp.oneroot.marketplace.ui.theme.greyTertiary1
import enp.oneroot.marketplace.ui.theme.secondaryColor1
import enp.oneroot.marketplace.ui.theme.secondaryColor2Trans1
import enp.oneroot.marketplace.ui.theme.surfaceColor

/**
 * A custom text field composable that provides a labeled input field with optional
 * description, error message, and placeholder.
 *
 * @param modifier The modifier to be applied to the text field.
 * @param label The label to be displayed above the text field.
 * @param placeholder The placeholder text to be displayed when the text field is empty.
 * @param description An optional description to be displayed below the label.
 * @param error An optional error message to be displayed below the text field.
 * @param maxLines The maximum number of lines for the text field.
 * @param value The current
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomTextField(
    modifier: Modifier = Modifier,
    label: String,
    mandatoryField: Boolean = false,
    placeholder: String,
    description: String = "",
    error: String = "",
    maxLines: Int = 1,
    value: String,
    trailingText: String? = null,
    leadingText: String? = null,
    readOnly: Boolean = false,
    onValueChange: (String) -> Unit,
    keyboardOptions: KeyboardOptions? = null,
    actions: ImeActions = ImeActions.NEXT,
    onClick: () -> Unit = {},
    leadingIcon: Int? = null,
    trailingIcon: Int? = null,
    trailingIconClick: () -> Unit = {}
) {
	// Create a MutableInteractionSource to track clicks on the text filed
	val source = remember { MutableInteractionSource() }
	if (source.collectIsPressedAsState().value) {
		onClick()
	}

    val leadingContent: @Composable (() -> Unit)? =
        when {
            !leadingText.isNullOrBlank() -> {
                {
                    Text(
                        text = leadingText,
                        style = MaterialTheme.typography.bodyLarge,
                        color = greySecondary1
                    )
                }
            }

            leadingIcon != null -> {
                {
                    IconButton(onClick = { trailingIconClick() }) {
                        Icon(
                            painter = painterResource(id = leadingIcon),
                            tint = greySecondary1,
                            contentDescription = null
                        )
                    }
                }
            }

            else -> null
        }

    val trailingContent: @Composable (() -> Unit)? =
        when {
            !trailingText.isNullOrBlank() -> {
                {
                    Text(
                        text = trailingText,
                        style = MaterialTheme.typography.bodyLarge,
                        color = greySecondary1
                    )
                }
            }

            trailingIcon != null -> {
                {
                    IconButton(onClick = { trailingIconClick() }) {
                        Icon(
                            painter = painterResource(id = trailingIcon),
                            tint = secondaryColor1,
                            contentDescription = null
                        )
                    }
                }
            }

            else -> null
        }

	Column(
		modifier = Modifier
			.clickable{
				onClick()
			},
		verticalArrangement = Arrangement.spacedBy(4.dp),
		horizontalAlignment = Alignment.Start
	) {
		// label text
		Text(
			modifier = Modifier
				.wrapContentHeight()
				.padding(),
			text = label,
			style = MaterialTheme.typography.bodyMedium,
			color = greySecondary1
		)
		// description text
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
		// text field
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
            leadingIcon = leadingContent,
            trailingIcon = trailingContent,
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
		// error text
		if (error.isNotEmpty()) {
			Text(
				modifier = Modifier
					.wrapContentHeight()
					.padding(),
				text = error,
				style = MaterialTheme.typography.bodySmall,
				color = dangerColor
			)
		}
	}
}

@Preview
@Composable
private fun CustomTextFieldPreview() {
	CustomTextField(
		value = "9140205526",
		onValueChange = {},
		label = "Label",
		placeholder = "Placeholder",
		trailingIcon = R.drawable.ic_arrow_right
	)
}

enum class ImeActions{
	NEXT, Done
}