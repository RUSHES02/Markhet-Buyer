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
    menuList: Map<String, String>,
    readOnly: Boolean = false,
    value: String? = null,
    defaultSelection: String? = null,
    onValueChange: (String) -> Unit,
) {
    var menuExpanded by remember {
	    mutableStateOf(false)
    }

    Log.d("value", value.toString())
	
	Column(
	) {
		
		if (label != null) {
			Text(
				modifier = Modifier
					.padding(),
				text = label,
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
				.wrapContentHeight()
		) {
			OutlinedTextField(
				readOnly = true,
				modifier = modifier
					.menuAnchor()
					.wrapContentHeight(),
				shape = RoundedCornerShape(30.dp),
				maxLines = 1,
				singleLine = true,
				value = value ?: "",
				onValueChange = {},
				textStyle = TextStyle(
					fontSize = 14.sp,
					color = colorText
				),
				placeholder = {
					if (placeholder != null) {
						Text(
							text = placeholder,
							maxLines = 1,
							overflow = TextOverflow.Companion.Ellipsis,
							fontSize = 14.sp,
							color = colorLabel
						)
					}
				},
				colors = OutlinedTextFieldDefaults.colors(
					unfocusedContainerColor = Color.Companion.White,
					unfocusedBorderColor = greyLight,
					unfocusedPlaceholderColor = greyLight,
					focusedContainerColor = Color.Companion.White,
					focusedBorderColor = greyLight,
				),
				trailingIcon = {
					IconButton(
						modifier = Modifier
							.padding(end = 5.dp)
							.clip(androidx.compose.foundation.shape.RoundedCornerShape(30.dp))
							.background(colorSurface),
						onClick = {
							Log.d("trailing Icon1", "$menuExpanded")
							if (readOnly) {
								menuExpanded = !menuExpanded
							}
						}
					) {
						Icon(
							modifier = Modifier
								.scale(0.7f),
							imageVector = if (menuExpanded) Icons.Outlined.KeyboardArrowUp else Icons.Outlined.KeyboardArrowDown,
							contentDescription = "Back",
							tint = Color.Companion.Black
						)
					}
				}
			)
			
			ExposedDropdownMenu(
				modifier = modifier
					.background(Color.Companion.White),
				expanded = menuExpanded,
				onDismissRequest = { menuExpanded = false }
			) {
				menuList.forEach { (key, value) -> // Iterate over key-value pairs
					DropdownMenuItem(
						text = {
							Text(
								text = key, // Display only the key
								color = Color.Black,
								maxLines = 1,
								fontSize = 14.sp,
								overflow = TextOverflow.Ellipsis
							)
						},
						onClick = {
							menuExpanded = false
							onValueChange(value) // Return the value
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
        placeholder = "username",
        value = "",
        menuList = mapOf(
	        "USA" to "United States",
			"IND" to "India",
			"UK" to "United Kingdom",
			"AUS" to "Australia"
		)
    ) {}
}