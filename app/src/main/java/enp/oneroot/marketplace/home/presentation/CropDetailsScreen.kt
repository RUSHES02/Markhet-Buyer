package enp.oneroot.marketplace.home.presentation

import android.util.Log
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
import enp.oneroot.marketplace.core.domain.CropTypes
import enp.oneroot.marketplace.core.presentation.components.CustomAppBar
import enp.oneroot.marketplace.home.domain.modal.Crop
import enp.oneroot.marketplace.home.presentation.state.GetCropState
import enp.oneroot.marketplace.ui.theme.surfaceColor

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun CropDetailsScreen(
    cropId: String,
	cropType: CropTypes,
    getCropById: (String, cropType: CropTypes) -> Unit,
    cropState: GetCropState<Crop>,
    navController: NavController,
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
			cropType = cropType,
			getCropById = { id, cropType ->
                Log.d("CropDetailsScreen", "getCropById:  $id || $cropType")
                getCropById(id, cropType)
			},
			cropState = cropState,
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
		cropType = CropTypes.BANANA,
		getCropById = {a, b -> },
		cropState = GetCropState<Crop>(),
		navController = rememberNavController(),
		callState = CreateCallState(),
		createCall = { a, b -> },
		clearCallState = {  },
	)
}