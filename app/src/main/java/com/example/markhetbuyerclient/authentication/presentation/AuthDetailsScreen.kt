package com.example.markhetbuyerclient.authentication.presentation

import android.util.Log
import androidx.appcompat.app.AppCompatDelegate
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.markhetbuyerclient.R
import com.example.markhetbuyerclient.authentication.presentation.components.CropTile
import com.example.markhetbuyerclient.authentication.presentation.navigation.AuthActionType
import com.example.markhetbuyerclient.authentication.presentation.state.AuthenticationState
import com.example.markhetbuyerclient.authentication.presentation.state.UpdateUserState
import com.example.markhetbuyerclient.core.presentation.components.CustomButton
import com.example.markhetbuyerclient.core.presentation.components.CustomTextField
import com.example.markhetbuyerclient.core.presentation.components.ScreenTitle
import com.example.markhetbuyerclient.ui.theme.colorSurface

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AuthDetailsScreen(
	onNextClick: (String, String, String, AuthActionType) -> Unit,
	onSuccess: () -> Unit,
	authState: AuthenticationState,
	updateUserState: UpdateUserState
) {
	val TAG = "UserDetailsScreen"
	var authActionType: AuthActionType = if (authState.auth.status == 404) AuthActionType.SIGN_UP else AuthActionType.LOGIN
	
	var name by remember { mutableStateOf(authState.auth.buyer.name ?: "") }
	var pincode by remember { mutableStateOf(authState.auth.buyer.pincode ?: "") }
	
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
	
	LaunchedEffect(authState) {
		if (authActionType == AuthActionType.SIGN_UP && authState.success) {
			Log.d(TAG, "signUpUserState: $authState")
			onSuccess()
		}
	}
	
	LaunchedEffect(updateUserState) {
		if (authActionType == AuthActionType.SIGN_UP && updateUserState.success){
			Log.d(TAG, "updateUserUserState: $updateUserState")
			onSuccess()
		}
	}
	Column(
		modifier = Modifier
			.fillMaxSize()
			.background(colorSurface)
			.padding(16.dp),
		horizontalAlignment = Alignment.CenterHorizontally,
		verticalArrangement = Arrangement.spacedBy(16.dp)
	) {
		ScreenTitle(text = stringResource(R.string.let_s_get_to_know_you))
		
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
			onValueChange = { pincode = it },
			label = stringResource(R.string.pin_code),
			placeholder = stringResource(R.string.pin_code),
			keyboardOptions = KeyboardOptions.Default.copy(
				keyboardType = KeyboardType.Number
			),
		)
		
		FlowRow (
			modifier = Modifier
				.fillMaxWidth(),
			maxItemsInEachRow = 2,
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
				onNextClick(name, pincode, selectedCrop, authActionType)
			}
		)
	}
}

@Preview
@Composable
private fun AuthDetailsScreenPreview() {
	AuthDetailsScreen(
		onNextClick = {a, b, c, d -> },
		onSuccess = { },
		authState = AuthenticationState(),
		updateUserState = UpdateUserState()
	)
}