package com.example.markhetbuyerclient.authentication.presentation

import android.content.Context
import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.markhetbuyerclient.R
import com.example.markhetbuyerclient.authentication.presentation.state.AuthenticationState
import com.example.markhetbuyerclient.authentication.presentation.state.SendOtpState
import com.example.markhetbuyerclient.core.presentation.components.CustomButton
import com.example.markhetbuyerclient.core.presentation.components.CustomTextField
import com.example.markhetbuyerclient.core.presentation.components.ScreenTitle
import com.example.markhetbuyerclient.ui.theme.colorSurface

@Composable
fun OtpScreen(
	onVerifyClick: (Context, String) -> Unit,
	onSuccess: () -> Unit,
	sendOtpState: SendOtpState,
	authenticationState: AuthenticationState,
) {
	var otpCode by remember { mutableStateOf("") }
	val context = LocalContext.current
	val TAG = "OtpScreen"
	Log.d(TAG, "sendOtpState: $sendOtpState")
	
//	SmsRetriever.getClient(context).startSmsRetriever()
	
//	LaunchedEffect(sendOtpState) {
//		if (sendOtpState.success){
//			onSuccess()
//		}
//	}
	
	LaunchedEffect(authenticationState) {
		if (authenticationState.success){
			onSuccess()
		}
	}
	
//	DisposableEffect(context) {
//		val broadcastReceiver = SmsBroadcastReceiver().apply {
//			setListener (
//				object : SmsBroadcastReceiver.SmsListener {
//					override fun onSmsReceived(message: String) {
//						otpCode = message
//					}
//
//					override fun onSmsTimeOut() {
//						TODO("Not yet implemented")
//					}
//
//				}
//			)
//		}
//		val intentFilter = IntentFilter(SmsRetriever.SMS_RETRIEVED_ACTION)
//		if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
//			context.registerReceiver(broadcastReceiver, intentFilter, Context.RECEIVER_EXPORTED)
//		}
//		onDispose {
//			if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
//				context.unregisterReceiver(broadcastReceiver)
//			}
//		}
//	}
	
	Column(
		modifier = Modifier
			.fillMaxSize()
			.background(colorSurface)
			.padding(16.dp),
		horizontalAlignment = Alignment.CenterHorizontally
	) {
		ScreenTitle(text = stringResource(R.string.verify_otp))
		
		CustomTextField(
			modifier = Modifier
				.fillMaxWidth(),
			value = otpCode,
			onValueChange = { otpCode = it },
			label = stringResource(R.string.otp_code),
			placeholder = stringResource(R.string.enter_otp),
		)
		
		Spacer(modifier = Modifier.height(16.dp))
		
		CustomButton(
			text = stringResource(R.string.verify),
			onClick = {
				onVerifyClick(context,otpCode)
			}
		)
	}
}

@Preview
@Composable
private fun OtpScreenPreview() {
	OtpScreen(
		authenticationState = AuthenticationState(),
		onVerifyClick = {a, b -> },
		onSuccess = {},
		sendOtpState = SendOtpState()
	)
}

