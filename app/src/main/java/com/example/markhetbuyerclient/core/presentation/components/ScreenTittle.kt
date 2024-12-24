package com.example.markhetbuyerclient.core.presentation.components

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.markhetbuyerclient.ui.theme.greyPrimary1

@Composable
fun ScreenTitle(text: String) {
	Text(
		text = text,
		style = MaterialTheme.typography.headlineMedium,
		color = greyPrimary1,
	)
}

@Preview
@Composable
private fun ScreenTitlePreview() {
	ScreenTitle("Title Preview")
}