package enp.oneroot.marketplace.core.presentation.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import enp.oneroot.marketplace.R
import enp.oneroot.marketplace.ui.theme.greyTertiary1
import enp.oneroot.marketplace.ui.theme.greyTertiary2
import enp.oneroot.marketplace.ui.theme.primaryColor3
import enp.oneroot.marketplace.ui.theme.secondaryColor1
import enp.oneroot.marketplace.ui.theme.surfaceColor

/**
 * A custom composable button with customizable properties.
 *
 * @param modifier The modifier to apply to the button.
 * @param text The text to display on the button.
 * @param icon An optional icon to display with the button at the start.
 * @param onClick The action to perform when the button is clicked.
 * @param buttonType The type of button to display. Defaults to [ButtonType.PRIMARY].
 * @param disabled A boolean indicating whether the button is disabled. Defaults to `false`.
 */
@Composable
fun CustomButton(
	modifier: Modifier = Modifier,
	text: String,
	icon: Int? = null,
	onClick: () -> Unit,
	buttonType: ButtonType = ButtonType.PRIMARY,
	disabled: Boolean = false
) {
	// Create a mutable state for the button's disabled state
	val buttonDisabled by remember {
		mutableStateOf(disabled)
	}
	// Calculate the container and content colors based on the button type and disabled state
	val containerColor =
		if (buttonType == ButtonType.PRIMARY) {
			if (buttonDisabled) greyTertiary2
			else secondaryColor1
		}else {
			surfaceColor
		}
	// Calculate the border color based on the button type and disabled state
	val borderColor =
		if (buttonType == ButtonType.PRIMARY) {
			if (buttonDisabled) greyTertiary2
			else secondaryColor1
		}else {
			if (buttonDisabled) greyTertiary1
			else secondaryColor1
		}
	// Calculate the content color based on the button type and disabled state
	val contentColor =
		if (buttonType == ButtonType.PRIMARY) {
			if (buttonDisabled) greyTertiary1
			else primaryColor3
		}else {
			if (buttonDisabled) greyTertiary1
			else secondaryColor1
		}
	Button(
		onClick = onClick,
		modifier = modifier
			.padding(vertical = 8.dp),
		shape = RoundedCornerShape(20f),
		colors = ButtonDefaults.buttonColors(
			containerColor = containerColor,
			contentColor = contentColor,
		),
		border = BorderStroke(1.dp, borderColor),
		enabled = !buttonDisabled,
	) {
		Row (
			horizontalArrangement = Arrangement.spacedBy(8.dp),
			verticalAlignment = Alignment.CenterVertically
		) {
			// Display the icon if provided
			if (icon != null) {
				Icon(
					modifier = Modifier
						.size(13.dp),
					painter = painterResource(id = icon),
					contentDescription = "Button Icon",
					tint = contentColor
				)
			}
			// Display the text
			Text(
				text = text,
				color = contentColor,
				style = MaterialTheme.typography.labelMedium
			)
		}
	}
}

@Preview
@Composable
private fun CustomButtonPreview() {
	CustomButton(
		text = "Button",
		onClick = {},
		buttonType = ButtonType.PRIMARY,
		icon = R.drawable.ic_customer_sup,
		disabled = true
	)
}

enum class ButtonType {
	PRIMARY,
	SECONDARY
}