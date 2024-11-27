package com.example.markhetbuyerclient.core.presentation.components

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.markhetbuyerclient.ui.theme.colorHeading

@Composable
fun ScreenTitle(text: String) {
	Text(
		text = text,
		style = MaterialTheme.typography.headlineMedium,
		modifier = Modifier
			.padding(bottom = 16.dp),
		color = colorHeading
	)
}

@Preview
@Composable
private fun ScreenTitlePreview() {
	ScreenTitle("Title Preview")
	
}