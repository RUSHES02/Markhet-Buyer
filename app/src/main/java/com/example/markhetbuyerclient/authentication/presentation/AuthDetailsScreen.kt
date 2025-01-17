package com.example.markhetbuyerclient.authentication.presentation

import android.util.Log
import androidx.appcompat.app.AppCompatDelegate
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.markhetbuyerclient.R
import com.example.markhetbuyerclient.authentication.domain.modal.PincodeInfo
import com.example.markhetbuyerclient.authentication.presentation.components.CropTile
import com.example.markhetbuyerclient.authentication.presentation.state.AuthenticationState
import com.example.markhetbuyerclient.core.presentation.components.CustomButton
import com.example.markhetbuyerclient.core.presentation.components.CustomDropDown
import com.example.markhetbuyerclient.core.presentation.components.CustomTextField
import com.example.markhetbuyerclient.core.presentation.components.LoadingOverlay
import com.example.markhetbuyerclient.core.presentation.utils.getCropName
import com.example.markhetbuyerclient.core.presentation.utils.getCropType
import com.example.markhetbuyerclient.ui.theme.greyPrimary1
import com.example.markhetbuyerclient.ui.theme.greySecondary4
import com.example.markhetbuyerclient.ui.theme.surfaceColor

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AuthDetailsScreen(
	onNextClick: (String, String, String, String) -> Unit,
	onSuccess: () -> Unit,
	authState: AuthenticationState,
	getPincodeInfo: (String) -> Unit,
	villageList: List<PincodeInfo> = emptyList(),
) {
	val lngTag = AppCompatDelegate.getApplicationLocales().toLanguageTags()
	val TAG = "UserDetailsScreen"
	val context = LocalContext.current
//	var authActionType: AuthActionType = if (authState.auth.status == 404) AuthActionType.SIGN_UP else AuthActionType.LOGIN
	var loadingIndicator by remember {
		mutableStateOf(false)
	}
	var name by remember { mutableStateOf("") }
	var errorName by remember { mutableStateOf("") }
	var pincode by remember { mutableStateOf("") }
	var village by remember { mutableStateOf("") }
	var errorVillage by remember { mutableStateOf("") }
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
	var errorCrops by remember {
		mutableStateOf("")
	}
	var selectCropIndex by remember {
		mutableIntStateOf(0)
	}
	
	LaunchedEffect(authState) {
		if (authState.success) {
			Log.d(TAG, "signUpUserState: $authState")
			loadingIndicator = false
			onSuccess()
		}else{
			loadingIndicator = false
		}
	}
	LaunchedEffect(authState.loading) {
		if (authState.loading){
			loadingIndicator = true
		}else {
			loadingIndicator = false
		}
	}
	
	LaunchedEffect(pincode) {
		Log.d(TAG, "Pincode: $pincode")
		if (pincode.length == 6) {
			getPincodeInfo(pincode)
			Log.d(TAG, "Pincode: $pincode fetched")
		}
	}
	
	Box {
		Column(
			modifier = Modifier
				.fillMaxSize()
				.background(surfaceColor)
				.padding(16.dp)
				.windowInsetsPadding(WindowInsets.safeContent),
			horizontalAlignment = Alignment.CenterHorizontally,
			verticalArrangement = Arrangement.spacedBy(16.dp)
		) {
			Row(
				modifier = Modifier
					.fillMaxWidth()
			) {
				IconButton(
					modifier = Modifier,
					onClick = {}
				) {
//					Icon(
//						imageVector = ImageVector.vectorResource(R.drawable.ic_back),
//						contentDescription = "Back",
//						tint = greyPrimary1
//					)
				}
			}
			
			Text(
				modifier = Modifier
					.fillMaxWidth(),
				text = stringResource(R.string.auth_details_heading),
				style = MaterialTheme.typography.headlineMedium,
				color = greyPrimary1,
				textAlign = TextAlign.Left
			)
			
			Text(
				modifier = Modifier
					.fillMaxWidth(),
				text = stringResource(R.string.auth_details_subheading),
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
				placeholder = stringResource(R.string.ph_name),
				error = errorName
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
				placeholder = stringResource(R.string.ph_pincode),
				keyboardOptions = KeyboardOptions.Default.copy(
					keyboardType = KeyboardType.Number
				),
			)
			
			CustomDropDown(
				menuList = villageList.map { it.village.toString() },
				onValueChange = {
					village = it
				},
				label = stringResource(R.string.village),
				error = errorVillage
			)
			
			FlowRow(
				modifier = Modifier
					.fillMaxWidth(),
				horizontalArrangement = Arrangement.SpaceAround,
				verticalArrangement = Arrangement.spacedBy(20.dp)
			) {
				cropList.forEachIndexed { i, crop ->
					Log.d(TAG, "Language: ${(AppCompatDelegate.getApplicationLocales())}")
					CropTile(
						onClick = {
							selectedCrop = crop
							selectCropIndex = i
						},
						isSelected = i == selectCropIndex,
						name = getCropName(getCropType(crop), lngTag),
					)
				}
			}
			
			Spacer(modifier = Modifier.weight(1f))
			
			CustomButton(
				modifier = Modifier
					.fillMaxWidth(),
				text = stringResource(R.string.register),
				onClick = {
					errorName = if (name.isEmpty()) {
						context.getString(R.string.error_name)
					}else {
						""
					}
					errorVillage = if (village.isEmpty()) {
						context.getString(R.string.error_village)
					}else {
						""
					}
					
					if (errorName.isEmpty() && errorVillage.isEmpty() && errorCrops.isEmpty()) {
						onNextClick(name, pincode, selectedCrop, village)
					}
				}
			)
		}
		LoadingOverlay(isLoading = loadingIndicator)
	}
}

@Preview
@Composable
private fun AuthDetailsScreenPreview() {
	AuthDetailsScreen(
		onNextClick = { a, b, c, d -> },
		onSuccess = { },
		authState = AuthenticationState(),
		getPincodeInfo = {  },
		villageList = emptyList(),
	)
}