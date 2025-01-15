package com.example.markhetbuyerclient.home.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.markhetbuyerclient.R
import com.example.markhetbuyerclient.calls.presentation.state.ServiceNumState
import com.example.markhetbuyerclient.core.domain.CropTypes
import com.example.markhetbuyerclient.core.presentation.components.CustomAppBar
import com.example.markhetbuyerclient.home.domain.modal.Crop
import com.example.markhetbuyerclient.home.presentation.navigation.CreateReservationScreen
import com.example.markhetbuyerclient.home.presentation.state.GetCropState
import com.example.markhetbuyerclient.ui.theme.surfaceColor

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun FarmDetailsScreen(
	cropId: String,
	getCropById: (String) -> Unit,
	cropState: GetCropState<Crop>,
	navController: NavController,
	buyerPrice: Double = 0.0,
	serviceNumberState: ServiceNumState,
	createCall: (String, String) -> Unit,
	clearServiceNumState: () -> Unit
) {
	Scaffold(
		modifier = Modifier,
		topBar = {
			CustomAppBar(
				title = stringResource(R.string.farm_details),
				onBackClick = {
					navController.popBackStack()
				}
			)
		}
	) { innerPadding ->
		FarmPage(
			modifier = Modifier
				.fillMaxSize()
				.background(surfaceColor)
				.padding(innerPadding),
			id = cropId,
			getCropById = { id ->
				getCropById(id)
			},
			cropState = cropState,
			goToReservation ={
				navController
					.navigate(
						CreateReservationScreen(
							cropId = cropId,
							initialPrice = buyerPrice
						)
					)
			},
			serviceNumberState = serviceNumberState,
			createCall = { toId, cropId ->
				createCall(toId, cropId)
			},
			clearServiceNumState = clearServiceNumState,
		)
	}
}

@Preview
@Composable
private fun FarmDetailsScreenPreview() {
	FarmDetailsScreen(
		cropId = "",
		getCropById = { },
		cropState = GetCropState<Crop>(),
		navController = rememberNavController(),
		buyerPrice = 5.30,
		serviceNumberState = ServiceNumState(),
		createCall = { a, b -> },
		clearServiceNumState = {  },
	)
}