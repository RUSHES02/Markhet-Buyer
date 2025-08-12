package enp.oneroot.marketplace.core.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.selection.TextSelectionColors
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.KeyboardArrowDown
import androidx.compose.material.icons.outlined.KeyboardArrowUp
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import enp.oneroot.marketplace.ui.theme.dangerColor
import enp.oneroot.marketplace.ui.theme.greyPrimary1
import enp.oneroot.marketplace.ui.theme.greySecondary1
import enp.oneroot.marketplace.ui.theme.greyTertiary1
import enp.oneroot.marketplace.ui.theme.primaryColor3
import enp.oneroot.marketplace.ui.theme.secondaryColor1
import enp.oneroot.marketplace.ui.theme.secondaryColor2
import enp.oneroot.marketplace.ui.theme.secondaryColor2Trans1
import kotlin.collections.forEach

/**
 * A custom dropdown component that allows the user to select an item from a list.
 *
 * @param modifier The modifier to be applied to the layout.
 * @param label The label text to be displayed above the dropdown.
 * @param placeholder The placeholder text to be displayed in the text field when no value is selected.
 * @param menuList The list of items to be displayed in the dropdown menu.
 * @param readOnly Whether the text field is read-only. If true, the user cannot type in the field, but can still select items from the dropdown.
 * @param value The currently selected value in the dropdown */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomDropDown(
	modifier: Modifier = Modifier,
	label: String,
	placeholder: String? = null,
	menuList: List<String>,
	readOnly: Boolean = false,
	value: String = "",
	onValueChange: (String) -> Unit,
	onSelectOpt: () -> Unit = {},
	error: String
) {
	var menuExpanded by remember { mutableStateOf(false) } // Track whether the dropdown menu is expanded
	var textFieldValue by remember { mutableStateOf(value) } // Manage user input locally
	
	val filteredMenuList = menuList.filter {
		it.contains(textFieldValue, ignoreCase = true) // Filter based on user input
	}
	val errorLabel by remember(error) { mutableStateOf(error) } // state variable to hold the error message
	
	Column(modifier = modifier) {
		// text label
		Text(
			modifier = Modifier
				.wrapContentHeight()
				.padding(),
			text = label,
			style = MaterialTheme.typography.bodyMedium,
			color = greySecondary1
		)
		
		Spacer(modifier = Modifier.size(10.dp))
		// dropdown box
		ExposedDropdownMenuBox(
			expanded = menuExpanded,
			onExpandedChange = {
				if (!readOnly) {
					menuExpanded = it
				}
			},
			modifier = Modifier
				.fillMaxWidth()
				.wrapContentHeight()
		) {
			Column {
				// text field
				OutlinedTextField(
					readOnly = readOnly,
					modifier = Modifier
						.menuAnchor()
						.fillMaxWidth()
						.wrapContentHeight(),
					shape = RoundedCornerShape(20f),
					maxLines = 1,
					singleLine = true,
					value = textFieldValue, // Bind to local state
					onValueChange = { newValue ->
						textFieldValue = newValue
						onValueChange(newValue) // Send value to parent composable
						menuExpanded = true // Open the dropdown while typing
					},
					textStyle = MaterialTheme.typography.titleSmall.copy(color = greyPrimary1),
					placeholder = {
						if (placeholder != null) {
							Text(
								modifier = Modifier
									.wrapContentHeight(),
								text = placeholder,
								style = MaterialTheme.typography.titleSmall,
								color = greyTertiary1
							)
						}
					},
					colors = OutlinedTextFieldDefaults.colors(
						unfocusedContainerColor = primaryColor3,
						unfocusedBorderColor = greyTertiary1,
						unfocusedPlaceholderColor = greyTertiary1,
						focusedContainerColor = primaryColor3,
						focusedBorderColor = secondaryColor1,
						cursorColor = secondaryColor1,
						selectionColors = TextSelectionColors(
							handleColor = secondaryColor1,
							backgroundColor = secondaryColor2Trans1
						)
					
					),
					trailingIcon = {
						Icon(
							modifier = Modifier.scale(0.7f),
							imageVector = if (menuExpanded) Icons.Outlined.KeyboardArrowUp else Icons.Outlined.KeyboardArrowDown,
							contentDescription = "Toggle Dropdown",
							tint = Color.Black
						)
					}
				)
				// error text
				if (errorLabel.isNotEmpty()) {
					Text(
						modifier = Modifier
							.wrapContentHeight()
							.padding(),
						text = errorLabel,
						style = MaterialTheme.typography.bodySmall,
						color = dangerColor
					)
				}
			}
			// dropdown menu
			ExposedDropdownMenu(
				modifier = Modifier
					.background(Color.White)
					.border(1.dp, secondaryColor2, RoundedCornerShape(20f)),
				expanded = menuExpanded,
				onDismissRequest = { menuExpanded = false }
			) {
				filteredMenuList.forEach { option ->
					// dropdown item
					DropdownMenuItem(
						text = {
							Text(
								text = option,
								color = greySecondary1,
								style = MaterialTheme.typography.titleSmall,
								maxLines = 1,
								overflow = TextOverflow.Ellipsis
							)
						},
						onClick = {
							textFieldValue = option // Set the selected value
							menuExpanded = false // Close dropdown
							onValueChange(option) // Notify parent
							onSelectOpt()
						},
						modifier = Modifier
							.background(Color.White)
							.fillMaxWidth()
					)
				}
			}
		}
	}
}

@Preview
@Composable
private fun CustomDropDownPreview(){
	CustomDropDown(
		label = "Gender",
		placeholder = "Name",
		value = "",
		menuList = listOf("Male", "Female"),
		error = "",
		onValueChange = {},
	)
}