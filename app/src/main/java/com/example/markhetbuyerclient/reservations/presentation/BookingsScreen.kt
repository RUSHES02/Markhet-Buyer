package com.example.markhetbuyerclient.reservations.presentation

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookingsScreen(
	modifier: Modifier = Modifier
) {
	Scaffold(
		topBar = {
			TopAppBar(
				modifier = Modifier
					.padding(16.dp),
				title = {
					Text(
						modifier = Modifier
							.fillMaxWidth(),
						text = "Bookings",
						fontSize = 18.sp,
						textAlign = TextAlign.Center
					)
				},
				
			)
		}
	) { innerPadding ->
	
	}
}

@Preview
@Composable
private fun BookingsScreenPreview() {
	BookingsScreen()
}