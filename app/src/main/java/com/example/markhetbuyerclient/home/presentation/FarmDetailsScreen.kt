package com.example.markhetbuyerclient.home.presentation

import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun FarmDetailsScreen(

) {
	
	Scaffold(
		modifier = Modifier,
		topBar = {
			TopAppBar(
				modifier = Modifier
					.padding(16.dp),
				title = {
					Text(
						text = "Farm Details",
						fontSize = 18.sp
					)
				},
				navigationIcon = {
					Icon(
						imageVector = Icons.Default.ArrowBackIosNew,
						contentDescription = "Back"
					)
				}
			)
		}
	) { innerPadding ->
		FarmPage(
			modifier = Modifier
				.padding(innerPadding)
		)
	}
}

@Preview
@Composable
private fun FarmDetailsScreenPreview() {
	FarmDetailsScreen()
}