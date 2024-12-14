package com.example.markhetbuyerclient.core.presentation.components

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.KeyboardArrowDown
import androidx.compose.material.icons.outlined.KeyboardArrowUp
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.markhetbuyerclient.ui.theme.colorLabel
import com.example.markhetbuyerclient.ui.theme.colorSurface
import com.example.markhetbuyerclient.ui.theme.colorText
import com.example.markhetbuyerclient.ui.theme.greyLight
import kotlin.collections.forEach
import kotlin.toString

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomDropDown(
	modifier: Modifier = Modifier,
	label: String? = null,
	placeholder: String? = null,
	menuList: List<String>,
	readOnly: Boolean = false,
	value: String = "",
	onValueChange: (String) -> Unit,
) {
	var menuExpanded by remember { mutableStateOf(false) }
	var textFieldValue by remember { mutableStateOf(value) } // Manage user input locally
	
	val filteredMenuList = menuList.filter {
		it.contains(textFieldValue, ignoreCase = true) // Filter based on user input
	}
	
	Log.d("CustomDropDown", "completeList: $menuList")
	Column(modifier = modifier) {
		if (label != null) {
			Text(
				modifier = Modifier.padding(),
				text = label,
				style = MaterialTheme.typography.bodySmall,
				fontSize = 14.sp,
				color = colorText
			)
		}
		
		Spacer(modifier = Modifier.size(10.dp))
		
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
			OutlinedTextField(
				readOnly = readOnly,
				modifier = Modifier
					.menuAnchor()
					.fillMaxWidth()
					.wrapContentHeight(),
				shape = RoundedCornerShape(30.dp),
				maxLines = 1,
				singleLine = true,
				value = textFieldValue, // Bind to local state
				onValueChange = { newValue ->
					textFieldValue = newValue
					onValueChange(newValue) // Send value to parent composable
					menuExpanded = true // Open the dropdown while typing
				},
				textStyle = TextStyle(fontSize = 14.sp, color = colorText),
				placeholder = {
					if (placeholder != null) {
						Text(
							text = placeholder,
							maxLines = 1,
							overflow = TextOverflow.Ellipsis,
							fontSize = 14.sp,
							color = colorLabel
						)
					}
				},
				colors = OutlinedTextFieldDefaults.colors(
					unfocusedContainerColor = Color.White,
					unfocusedBorderColor = greyLight,
					unfocusedPlaceholderColor = greyLight,
					focusedContainerColor = Color.White,
					focusedBorderColor = greyLight,
				),
				trailingIcon = {
					IconButton(
						modifier = Modifier
							.padding(end = 5.dp)
							.clip(RoundedCornerShape(30.dp))
							.background(colorSurface),
						onClick = {
							if (!readOnly) {
								menuExpanded = !menuExpanded
							}
						}
					) {
						Icon(
							modifier = Modifier.scale(0.7f),
							imageVector = if (menuExpanded) Icons.Outlined.KeyboardArrowUp else Icons.Outlined.KeyboardArrowDown,
							contentDescription = "Toggle Dropdown",
							tint = Color.Black
						)
					}
				}
			)
			
			ExposedDropdownMenu(
				modifier = Modifier.background(Color.White),
				expanded = menuExpanded,
				onDismissRequest = { menuExpanded = false }
			) {
				filteredMenuList.forEach { option ->
					DropdownMenuItem(
						text = {
							Text(
								text = option,
								color = Color.Black,
								style = MaterialTheme.typography.bodySmall,
								maxLines = 1,
								fontSize = 14.sp,
								overflow = TextOverflow.Ellipsis
							)
						},
						onClick = {
							textFieldValue = option // Set the selected value
							menuExpanded = false // Close dropdown
							onValueChange(option) // Notify parent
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
		menuList = listOf("Male", "Female")
	) {}
}