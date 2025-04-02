package enp.oneroot.marketplace.home.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import enp.oneroot.marketplace.R
import enp.oneroot.marketplace.calls.presentation.state.CreateCallState
import enp.oneroot.marketplace.calls.presentation.state.ServiceNumState
import enp.oneroot.marketplace.core.presentation.components.CustomAppBar
import enp.oneroot.marketplace.home.domain.modal.Crop
import enp.oneroot.marketplace.home.presentation.navigation.CreateReservationScreen
import enp.oneroot.marketplace.home.presentation.state.GetCropState
import enp.oneroot.marketplace.ui.theme.surfaceColor

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun CropDetailsScreen(
    cropId: String,
    getCropById: (String) -> Unit,
    cropState: GetCropState<Crop>,
    navController: NavController,
    buyerPrice: Double = 0.0,
    callState: CreateCallState,
    createCall: (String, String) -> Unit,
    clearCallState: () -> Unit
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
			callState = callState,
			createCall = { toId, cropId ->
				createCall(toId, cropId)
			},
			clearCallState = clearCallState,
		)
	}
}

@Preview
@Composable
private fun CropDetailsScreenPreview() {
	CropDetailsScreen(
		cropId = "",
		getCropById = { },
		cropState = GetCropState<Crop>(),
		navController = rememberNavController(),
		buyerPrice = 5.30,
		callState = CreateCallState(),
		createCall = { a, b -> },
		clearCallState = {  },
	)
}