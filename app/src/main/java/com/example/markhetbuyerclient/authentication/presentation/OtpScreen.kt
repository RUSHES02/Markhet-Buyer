package com.example.markhetbuyerclient.authentication.presentation

import android.content.Context
import android.util.Log
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.markhetbuyerclient.R
import com.example.markhetbuyerclient.authentication.presentation.components.OtpTextBox
import com.example.markhetbuyerclient.authentication.presentation.state.AuthenticationState
import com.example.markhetbuyerclient.authentication.presentation.state.OtpState
import com.example.markhetbuyerclient.authentication.presentation.state.SendOtpState
import com.example.markhetbuyerclient.authentication.presentation.viewModel.OtpAction
import com.example.markhetbuyerclient.core.presentation.components.CustomButton

@Composable
fun OtpScreen(
	onVerifyClick: (Context, String) -> Unit,
	onLoginSuccess: () -> Unit,
	onVerifyOtpSuccess: () -> Unit,
	sendOtpState: SendOtpState,
	authenticationState: AuthenticationState,
	state: OtpState,
	focusRequesters: List<FocusRequester>,
	onAction: (OtpAction) -> Unit,
	modifier: Modifier = Modifier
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
			Log.d(TAG, "login process${authenticationState.state}")
			onLoginSuccess()
		}else if (authenticationState.state == 404){
			Log.d(TAG, "signup process")
			onVerifyOtpSuccess()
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
		modifier = modifier
			.fillMaxSize(),
		horizontalAlignment = Alignment.CenterHorizontally,
		verticalArrangement = Arrangement.Center
	) {
		Row(
			modifier = Modifier
				.padding(16.dp),
			verticalAlignment = Alignment.CenterVertically,
			horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally)
		) {
			state.code.forEachIndexed { index, number ->
				OtpTextBox (
					number = number,
					focusRequester = focusRequesters[index],
					onFocusChanged = { isFocused ->
						if(isFocused) {
							onAction(OtpAction.OnChangeFieldFocused(index))
						}
					},
					onNumberChanged = { newNumber ->
						onAction(OtpAction.OnEnterNumber(newNumber, index))
					},
					onKeyboardBack = {
						onAction(OtpAction.OnKeyboardBack)
					},
					modifier = Modifier
						.weight(1f)
						.aspectRatio(1f)
				)
			}
		}
		
		Spacer(modifier = Modifier.weight(1f))
		
		CustomButton(
			text = stringResource(R.string.verify),
			onClick = {
				var code = ""
				state.code.forEach {
					code += it
				}
				onVerifyClick(context, code)
			}
		)
	}
}

@Preview
@Composable
private fun OtpScreenPreview() {
	OtpScreen(
		authenticationState = AuthenticationState(),
		onVerifyClick = { a, b -> },
		onLoginSuccess = {},
		onVerifyOtpSuccess = {},
		sendOtpState = SendOtpState(),
		state = TODO(),
		focusRequesters = TODO(),
		onAction = TODO(),
		modifier = TODO(),
	)
}

