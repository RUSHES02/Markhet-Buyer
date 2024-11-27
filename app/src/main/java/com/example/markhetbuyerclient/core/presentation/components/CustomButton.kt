package com.example.markhetbuyerclient.core.presentation.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun CustomButton(
	text: String,
	onClick: () -> Unit,
	modifier: Modifier = Modifier
) {
	Button(
		onClick = onClick,
		modifier = modifier
			.fillMaxWidth()
			.padding(vertical = 8.dp)
	) {
		Text(text)
	}
}

@Preview
@Composable
private fun CustomButtonPreview() {
	CustomButton(
		text = "Button",
		onClick = {}
	)
}
