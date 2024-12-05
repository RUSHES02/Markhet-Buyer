package com.example.markhetbuyerclient.profile.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.markhetbuyerclient.core.presentation.components.ButtonType
import com.example.markhetbuyerclient.core.presentation.components.CustomButton
import com.example.markhetbuyerclient.core.presentation.components.CustomTextField
import com.example.markhetbuyerclient.ui.theme.neutral4

@Composable
fun ChangeNumber(
	onDismissRequest: () -> Unit,
) {
	Dialog(
		onDismissRequest = {
			onDismissRequest()
		}
	) {
		Column(
			modifier = Modifier
				.fillMaxWidth()
				.background(Color.White)
				.padding(
					horizontal = 16.dp,
					vertical = 8.dp
				),
			horizontalAlignment = Alignment.CenterHorizontally,
			verticalArrangement = Arrangement.spacedBy(8.dp)
		) {
			Row {
				Spacer(modifier = Modifier.weight(1f))
				
				Icon(
					imageVector = Icons.Default.Close,
					contentDescription = "Close"
				)
			}
			
			Row(
				modifier = Modifier
					.fillMaxWidth()
			) {
				Text(
					text = "This will change your contact number for calls but you profile will remain the same",
					fontSize = 16.sp,
					lineHeight = 18.sp,
					color = neutral4
				)
			}
			
			Row (
				modifier = Modifier
					.fillMaxWidth()
			){
				Text(
					text = "Enter new number",
					color = Color.Black,
					fontSize = 22.sp,
					lineHeight = 28.sp
				)
			}
			
			CustomTextField(
				label = "Mobile No.",
				placeholder = "Enter your number here",
				value ="5",
				onValueChange = {}
			)
			
			Row(
				horizontalArrangement = Arrangement.spacedBy(16.dp)
			) {
				CustomButton(
					text = "No",
					onClick = {},
					buttonType = ButtonType.ACCENT,
					modifier = Modifier
						.weight(1f)
				)
				
				CustomButton(
					text = "Verify",
					onClick = {},
					modifier = Modifier
						.weight(1f)
				)
			}
		}
	}
}

@Preview
@Composable
private fun ChangeNumberPreview() {
	ChangeNumber(
		onDismissRequest = {}
	)
}