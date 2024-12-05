package com.example.markhetbuyerclient.home.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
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
import com.example.markhetbuyerclient.core.presentation.components.CustomButton
import com.example.markhetbuyerclient.home.presentation.components.FilterTag
import com.example.markhetbuyerclient.ui.theme.greyDark

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FiltersScreen() {
	Scaffold(
		modifier = Modifier,
		topBar = {
			TopAppBar(
				modifier = Modifier
					.padding(16.dp),
				title = {
					Text(
						text = "Filters",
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
		Column (
			modifier = Modifier
				.fillMaxSize()
				.padding(innerPadding)
				.padding(16.dp),
			verticalArrangement = Arrangement.spacedBy(25.dp)
		){
			CategoryFilter(
				category = "Location",
				list = listOf("Chamrasnagar", "Hassur")
			)
			
			CategoryFilter(
				category = "Crop Type",
				list = listOf("Chamrasnagar", "Hassur")
			)
			
			Spacer(modifier = Modifier.weight(1f))
			
			CustomButton(
				text = "Apply Filters",
				onClick = {}
			)
		}
	}
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun CategoryFilter(
	category: String,
	list: List<String>
) {
	Column(
		modifier = Modifier
			.fillMaxWidth(),
		verticalArrangement = Arrangement
			.spacedBy(16.dp),
	) {
		Text(
			text = category,
			fontSize = 16.sp,
			lineHeight = 24.sp,
			color = greyDark
		)
	
		FlowRow (
			horizontalArrangement = Arrangement.spacedBy(8.dp),
			verticalArrangement = Arrangement.spacedBy(8.dp)
		){
			list.forEach {
				FilterTag(
					text = it,
					active = false
				)
			}
		}
	}
}

@Preview
@Composable
private fun FiltersScreenPreview() {
	FiltersScreen()
}