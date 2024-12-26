package com.example.markhetbuyerclient.profile.presentation.components

import android.app.Activity
import android.app.PendingIntent
import android.util.Log
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.IntentSenderRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.example.markhetbuyerclient.MainActivity
import com.example.markhetbuyerclient.core.presentation.components.ButtonType
import com.example.markhetbuyerclient.core.presentation.components.CustomButton
import com.example.markhetbuyerclient.core.presentation.components.CustomTextField
import com.example.markhetbuyerclient.profile.presentation.state.UpdateDetailState
import com.example.markhetbuyerclient.ui.theme.greyPrimary1
import com.example.markhetbuyerclient.ui.theme.greySecondary4
import com.google.android.gms.auth.api.identity.GetPhoneNumberHintIntentRequest
import com.google.android.gms.auth.api.identity.Identity

@Composable
fun ChangeNumberDialog(
	onDismissRequest: () -> Unit,
	updateNumber: (String) -> Unit,
	mobileState: UpdateDetailState,
	mobileNumber: String
) {
	val TAG = "ChangeNumberDialog"
	val context = LocalContext.current as MainActivity
	var mobileNumber by remember {
		mutableStateOf(mobileNumber)
	}
	val focusRequester = remember { FocusRequester() }
	
	LaunchedEffect(mobileState) {
		if(mobileState.success){
			onDismissRequest()
		}
	}
	val keyboardController = LocalSoftwareKeyboardController.current
	
	val phoneNumberHintIntentResultLauncher =
		rememberLauncherForActivityResult(
			contract = ActivityResultContracts.StartIntentSenderForResult()
		) { result ->
			try {
				val phoneNumberHint = Identity
					.getSignInClient(context as Activity)
					.getPhoneNumberFromIntent(result.data)
				mobileNumber = phoneNumberHint.substring(3)
			} catch (e: Exception) {
				Log.e(TAG, "Phone Number Hint failed $e")
			}
		}
	
	val getPhoneNumberHint = {
		val request: GetPhoneNumberHintIntentRequest =
			GetPhoneNumberHintIntentRequest.builder().build()
		try {
			Identity.getSignInClient(context as Activity)
				.getPhoneNumberHintIntent(request)
				.addOnSuccessListener { result: PendingIntent ->
					try {
						phoneNumberHintIntentResultLauncher.launch(
							IntentSenderRequest.Builder(result).build()
						)
					} catch (e: Exception) {
						Log.e("Phone", "Launching the PendingIntent failed $e")
					}
				}
				.addOnFailureListener {
					Log.e("Phone", "Phone Number Hint failed")
				}
		} catch (e: Exception) {
			Log.e("Phone", "PhoneLoginScreen: Phone hint exception $e")
		}
	}
	
	LaunchedEffect(Unit) {
		focusRequester.requestFocus()
		getPhoneNumberHint()
	}
	Dialog(
		onDismissRequest = {
			onDismissRequest()
		}
	) {
		Column(
			modifier = Modifier
				.fillMaxWidth()
				.background(Color.White)
				.padding(
					horizontal = 16.dp,
					vertical = 8.dp
				),
			horizontalAlignment = Alignment.CenterHorizontally,
			verticalArrangement = Arrangement.spacedBy(8.dp)
		) {
			Row {
				Spacer(modifier = Modifier.weight(1f))
				
				Icon(
					modifier = Modifier
						.clickable{
							onDismissRequest()
						},
					imageVector = Icons.Default.Close,
					contentDescription = "Close"
				)
			}
			
			Row(
				modifier = Modifier
					.fillMaxWidth()
			) {
				Text(
					text = "This will change your contact number for calls but you profile will remain the same",
					style = MaterialTheme.typography.headlineSmall,
					color = greySecondary4
				)
			}
			
			Row (
				modifier = Modifier
					.fillMaxWidth()
			){
				Text(
					text = "Enter new number",
					color = greyPrimary1,
					style = MaterialTheme.typography.headlineMedium
				)
			}
			
			CustomTextField(
				modifier = Modifier
					.fillMaxWidth()
					.focusRequester(focusRequester)
					.onFocusChanged { newFocusState ->
						if (newFocusState.isFocused) {
							getPhoneNumberHint()
						}
					},
				label = "Mobile No.",
				placeholder = "Enter your number here",
				value = mobileNumber,
				onValueChange = {
				
				},
				readOnly = true,
				onClick = {
					keyboardController?.hide()
					getPhoneNumberHint()
				}
			)
			
			Row(
				horizontalArrangement = Arrangement.spacedBy(16.dp)
			) {
				CustomButton(
					text = "No",
					onClick = {
						onDismissRequest()
					},
					buttonType = ButtonType.SECONDARY,
					modifier = Modifier
						.weight(1f)
				)
				
				CustomButton(
					text = "Confirm",
					onClick = {
						updateNumber(mobileNumber)
					},
					modifier = Modifier
						.weight(1f)
				)
			}
		}
	}
}

@Preview
@Composable
private fun ChangeNumberPreview() {
	ChangeNumberDialog(
		onDismissRequest = {},
		updateNumber = {},
		mobileState = UpdateDetailState(),
		mobileNumber = "9140205526"
	)
}