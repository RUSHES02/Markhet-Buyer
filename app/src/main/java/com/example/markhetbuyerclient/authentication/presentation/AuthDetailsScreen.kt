package com.example.markhetbuyerclient.authentication.presentation

import android.util.Log
import androidx.appcompat.app.AppCompatDelegate
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.markhetbuyerclient.R
import com.example.markhetbuyerclient.authentication.domain.modal.PincodeInfo
import com.example.markhetbuyerclient.authentication.presentation.components.CropTile
import com.example.markhetbuyerclient.authentication.presentation.state.AuthenticationState
import com.example.markhetbuyerclient.authentication.presentation.state.GetStreamTokenState
import com.example.markhetbuyerclient.core.presentation.components.CustomButton
import com.example.markhetbuyerclient.core.presentation.components.CustomDropDown
import com.example.markhetbuyerclient.core.presentation.components.CustomTextField
import com.example.markhetbuyerclient.core.presentation.components.ScreenTitle
import com.example.markhetbuyerclient.ui.theme.colorSurface
import com.example.markhetbuyerclient.ui.theme.greyPrimary1
import com.example.markhetbuyerclient.ui.theme.greySecondary4
import com.example.markhetbuyerclient.ui.theme.surfaceColor

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AuthDetailsScreen(
	onNextClick: (String, String, String, String) -> Unit,
	onSuccess: () -> Unit,
	authState: AuthenticationState,
	getStreamTokenState: GetStreamTokenState,
	getPincodeInfo: (String) -> Unit,
	villageList: List<PincodeInfo> = emptyList(),
) {
	val TAG = "UserDetailsScreen"
//	var authActionType: AuthActionType = if (authState.auth.status == 404) AuthActionType.SIGN_UP else AuthActionType.LOGIN
	
	var name by remember { mutableStateOf("") }
	var pincode by remember { mutableStateOf("") }
	var village by remember { mutableStateOf("") }
	var cropList = listOf(
		"Tender Coconut",
		"Turmeric",
		"Banana",
		"Dry Coconut"
	)
	var selectedCrop by remember {
		mutableStateOf(
			cropList.first()
		)
	}
	var selectCropIndex by remember {
		mutableIntStateOf(0)
	}
	
	LaunchedEffect(getStreamTokenState) {
		if (getStreamTokenState.success) {
			Log.d(TAG, "signUpUserState: $authState")
			onSuccess()
		}
	}
	
	LaunchedEffect(pincode) {
		Log.d(TAG, "Pincode: $pincode")
		if (pincode.length == 6) {
			getPincodeInfo(pincode)
			Log.d(TAG, "Pincode: $pincode fetched")
		}
	}
	
	Column(
		modifier = Modifier
			.fillMaxSize()
			.background(surfaceColor)
			.padding(16.dp),
		horizontalAlignment = Alignment.CenterHorizontally,
		verticalArrangement = Arrangement.spacedBy(16.dp)
	) {
		Row(
			modifier = Modifier
				.fillMaxWidth()
		) {
			IconButton(
				modifier = Modifier,
				
				onClick = {
				
				}
			) {
				Icon(
					imageVector = ImageVector.vectorResource(R.drawable.ic_back),
					contentDescription = "Back",
					tint = greyPrimary1
				)
			}
		}
		
		Text(
			modifier = Modifier
				.fillMaxWidth(),
			text = "Enter your personal details",
			style = MaterialTheme.typography.headlineMedium,
			color = greyPrimary1,
			textAlign = TextAlign.Left
		)
		
		Text(
			modifier = Modifier
				.fillMaxWidth(),
			text = "We will use these details to create your account",
			color = greySecondary4,
			style = MaterialTheme.typography.headlineSmall,
			textAlign = TextAlign.Left
		)
		
		CustomTextField(
			modifier = Modifier
				.fillMaxWidth(),
			value = name,
			onValueChange = { name = it },
			label = stringResource(R.string.name),
			placeholder = stringResource(R.string.enter_your_name)
		)
		
		CustomTextField(
			modifier = Modifier
				.fillMaxWidth(),
			value = pincode,
			onValueChange = {
				if (it.length <= 6)
					pincode = it
			},
			label = stringResource(R.string.pin_code),
			placeholder = stringResource(R.string.pin_code),
			keyboardOptions = KeyboardOptions.Default.copy(
				keyboardType = KeyboardType.Number
			),
		)
		
		CustomDropDown(
			menuList = villageList.map { it.village.toString() },
			onValueChange = {
				village = it
			},
			label = "Village"
		)
		
		FlowRow (
			modifier = Modifier
				.fillMaxWidth(),
//			maxItemsInEachRow = 2,
			horizontalArrangement = Arrangement.SpaceAround,
			verticalArrangement = Arrangement.spacedBy(20.dp)
		){
			cropList.forEachIndexed { i, crop ->
				Log.d(TAG, "Language: ${(AppCompatDelegate.getApplicationLocales())}")
				CropTile(
					onClick = {
						selectedCrop = crop
						selectCropIndex = i
					},
					isSelected = i == selectCropIndex,
					name = crop,
				)
			}
		}
		
		Spacer(modifier = Modifier.weight(1f))
		
		CustomButton(
			modifier = Modifier
				.fillMaxWidth(),
			text = stringResource(R.string.register),
			onClick = {
				onNextClick(name, pincode, selectedCrop, village)
			}
		)
	}
}

@Preview
@Composable
private fun AuthDetailsScreenPreview() {
	AuthDetailsScreen(
		onNextClick = { a, b, c, d -> },
		onSuccess = { },
		authState = AuthenticationState(),
		getStreamTokenState = GetStreamTokenState(),
		getPincodeInfo = {  },
		villageList = emptyList(),
	)
}