package com.example.markhetbuyerclient.home.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.markhetbuyerclient.home.domain.modal.Crop
import com.example.markhetbuyerclient.home.domain.modal.toCropHolderUi
import com.example.markhetbuyerclient.home.presentation.components.FarmOptHolder
import com.example.markhetbuyerclient.home.presentation.state.GetCropsState

@Composable
fun FarmsList(
	loadNextCrops: () -> Unit,
	cropsState : GetCropsState<Crop>,
) {
	LazyColumn(
		modifier = Modifier
			.fillMaxWidth()
			.padding(8.dp),
		verticalArrangement = Arrangement.spacedBy(4.dp),
	) {
		items(cropsState.crops.size) { i ->
			val item = cropsState.crops[i].toCropHolderUi()
			if (i >= cropsState.crops.size - 1 && !cropsState.endReached && !cropsState.isLoading) {
				loadNextCrops()
			}
			FarmOptHolder(
				farmOptHolderUi = item
			)
		}
		item {
			if (cropsState.isLoading) {
				Row(
					modifier = Modifier
						.fillMaxWidth()
						.padding(8.dp),
					horizontalArrangement = Arrangement.Center
				) {
					CircularProgressIndicator()
				}
			}
		}
	}
}