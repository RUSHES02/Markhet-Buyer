package com.example.markhetbuyerclient.authentication.presentation

import android.util.Log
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
import com.example.markhetbuyerclient.core.presentation.components.CustomButton
import com.example.markhetbuyerclient.core.presentation.components.CustomDropDown
import com.example.markhetbuyerclient.core.presentation.components.CustomTextField
import com.example.markhetbuyerclient.core.presentation.components.ScreenTitle
import com.example.markhetbuyerclient.authentication.presentation.navigation.AuthActionType
import com.example.markhetbuyerclient.authentication.presentation.state.AuthenticationState
import com.example.markhetbuyerclient.ui.theme.colorSurface

@Composable
fun AuthDetailsScreen(
	onNextClick: (String, String, String, AuthActionType) -> Unit,
	onSuccess: (String, String) -> Unit,
	authState: AuthenticationState,
	) {
	val TAG = "UserDetailsScreen"
	var authActionType: AuthActionType = if (authState.auth.status == 404) AuthActionType.SIGN_UP else AuthActionType.LOGIN
	
	var name by remember { mutableStateOf(authState.auth.farmer.name ?: "") }
	var pincode by remember { mutableStateOf(authState.auth.farmer.pincode ?: "") }
	
	var cropList = mapOf(
		"Tender Coconut" to "Tender Coconut",
		"Turmeric" to "Turmeric",
		"Banana" to "Banana",
		"Dry Coconut" to "Dry Coconut"
	)
	var selectedCrop by remember { mutableStateOf(if(authState.auth.farmer.crops != emptyList<String>()) authState.auth.farmer.crops[0] else cropList.values.first()) }
	
	LaunchedEffect(authState) {
		if (authState.success) {
			Log.d(TAG, "signUpUserState: $authState")
		}
	}
	
	Column(
		modifier = Modifier
			.fillMaxSize()
			.background(colorSurface)
			.padding(16.dp),
		horizontalAlignment = Alignment.CenterHorizontally
	) {
		ScreenTitle(text = "User Details")
		
		CustomTextField(
			modifier = Modifier
				.fillMaxWidth(),
			value = name,
			onValueChange = { name = it },
			label = stringResource(R.string.name),
			placeholder = stringResource(R.string.enter_your_name)
		)
		
		Spacer(modifier = Modifier.height(16.dp))
		
		CustomTextField(
			modifier = Modifier
				.fillMaxWidth(),
			value = pincode,
			onValueChange = { pincode = it },
			label = stringResource(R.string.phone_number),
			placeholder = stringResource(R.string.enter_your_phone_number),
			keyboardOptions = KeyboardOptions.Default.copy(
				keyboardType = KeyboardType.Number
			),
		)
		
		Spacer(modifier = Modifier.height(16.dp))
		
		CustomDropDown(
			modifier = Modifier
				.fillMaxWidth(),
			label = stringResource(R.string.select_a_crop),
			placeholder = stringResource(R.string.select_a_crop),
			menuList = cropList,
			value = cropList.entries.find { it.value == selectedCrop }?.key,
			onValueChange = { selectedCrop = it },
		)
		
		CustomButton(
			text = stringResource(R.string.register),
			onClick = {
				onNextClick(name, pincode, selectedCrop, authActionType)
			}
		)
		
//		Text(
//			text = stringResource(R.string.already_have_an_account_login),
//			modifier = Modifier
//				.clickable {
//					onLoginClick()
//				},
//			color = colorHeading
//		)
	}
}

@Preview
@Composable
private fun AuthDetailsScreenPreview() {
	AuthDetailsScreen(
		onNextClick = {a, b, c, d -> },
		onSuccess = {a, b -> },
		authState = AuthenticationState()
	)
}