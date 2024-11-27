package com.example.markhetbuyerclient.authentication.presentation

import android.app.Activity
import android.app.PendingIntent
import android.util.Log
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.IntentSenderRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.markhetbuyerclient.R
import com.example.markhetbuyerclient.authentication.presentation.state.SendOtpState
import com.example.markhetbuyerclient.core.presentation.components.CustomButton
import com.example.markhetbuyerclient.core.presentation.components.CustomTextField
import com.example.markhetbuyerclient.core.presentation.components.ScreenTitle
import com.example.markhetbuyerclient.ui.theme.colorSurface
import com.example.markhetbuyerclient.MainActivity
import com.google.android.gms.auth.api.identity.GetPhoneNumberHintIntentRequest
import com.google.android.gms.auth.api.identity.Identity

@Composable
fun MobileNumScreen(
	onSendOtp: (String) -> Unit,
	onSuccess: () -> Unit,
	sendOtpState: SendOtpState
) {
	val TAG = "MOBILE NUM SCREEN"
	val context = LocalContext.current as MainActivity
	
	val keyboardController = LocalSoftwareKeyboardController.current
	var mobileNumber by remember { mutableStateOf("") }
	val focusRequester = remember { FocusRequester() }
	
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
				Log.e(TAG, "Phone Number Hint failed")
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
						Log.e("Phone", "Launching the PendingIntent failed")
					}
				}
				.addOnFailureListener {
					Log.e("Phone", "Phone Number Hint failed")
				}
		} catch (e: Exception) {
			Log.e("Phone", "PhoneLoginScreen: Phone hint exception")
		}
	}
	
	LaunchedEffect(sendOtpState) {
		if (sendOtpState.success) {
			Log.d(TAG, "signUpUserState: $sendOtpState")
			onSuccess()
		}
	}
	
	Column(
		modifier = Modifier
			.fillMaxSize()
			.background(colorSurface)
			.padding(16.dp),
		horizontalAlignment = Alignment.CenterHorizontally
	) {
		ScreenTitle(
			text = stringResource(R.string.mobile_number)
		)
		
		CustomTextField(
			modifier = Modifier
				.fillMaxWidth()
				.focusRequester(focusRequester)
				.onFocusChanged { newFocusState ->
					if (newFocusState.isFocused) {
						keyboardController?.hide()
						getPhoneNumberHint()
					} else {
					}
				},
			value = mobileNumber,
			onValueChange = { mobileNumber = it },
			label = stringResource(R.string.phone_number),
			placeholder = stringResource(R.string.enter_your_phone_number),
			keyboardOptions = KeyboardOptions.Default.copy(
				keyboardType = KeyboardType.Phone
			),
		)
		
		Spacer(modifier = Modifier.height(16.dp))
		
		CustomButton(
			text = stringResource(R.string.send_otp),
			onClick = {
				onSendOtp(mobileNumber)
			}
		)
		
//		Text(
//			text = stringResource(R.string.don_t_have_an_account_sign_in),
//			modifier = Modifier
//				.clickable {
//					Log.d(TAG, "click register")
//				},
//			color = colorHeading
//		)
	}
}

@Preview
@Composable
private fun MobileNumScreenPreview() {
	MobileNumScreen(
		onSendOtp = {},
		onSuccess = {},
		sendOtpState =  SendOtpState()
	)
}