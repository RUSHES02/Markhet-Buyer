package enp.oneroot.marketplace.authentication.presentation

import android.content.Context
import android.content.IntentFilter
import android.os.Build
import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import enp.oneroot.marketplace.R
import enp.oneroot.marketplace.authentication.presentation.components.OtpTextBox
import enp.oneroot.marketplace.authentication.presentation.state.AuthenticationState
import enp.oneroot.marketplace.authentication.presentation.state.OtpState
import enp.oneroot.marketplace.authentication.presentation.state.SendOtpState
import enp.oneroot.marketplace.authentication.presentation.utils.SmsBroadcastReceiver
import enp.oneroot.marketplace.authentication.presentation.viewModel.OtpAction
import enp.oneroot.marketplace.core.presentation.components.CustomButton
import enp.oneroot.marketplace.core.presentation.components.LoadingOverlay
import enp.oneroot.marketplace.ui.theme.greyPrimary1
import enp.oneroot.marketplace.ui.theme.greySecondary1
import enp.oneroot.marketplace.ui.theme.greySecondary4
import enp.oneroot.marketplace.ui.theme.surfaceColor
import com.google.android.gms.auth.api.phone.SmsRetriever
import com.mixpanel.android.mpmetrics.MixpanelAPI
import kotlinx.coroutines.delay
import org.json.JSONObject
import org.koin.compose.koinInject
import java.util.Locale

@Composable
fun OtpScreen(
	onVerifyClick: (Context, String) -> Unit,
	onLoginSuccess: () -> Unit,
	onResendOtp: () -> Unit,
	mobileNumber: String,
	onBack: () -> Unit,
	onVerifyOtpSuccess: () -> Unit,
	onWrongUser: () -> Unit,
	sendOtpState: SendOtpState,
	authenticationState: AuthenticationState,
	state: OtpState,
	focusRequesters: List<FocusRequester>,
	onAction: (OtpAction) -> Unit,
	modifier: Modifier = Modifier,
	clearOtpState: () -> Unit,
	otpLoadingState: Boolean,
	setLoading: (Boolean) -> Unit
) {
	val mixPanel: MixpanelAPI = koinInject()
	var otpCode by remember { mutableStateOf("") }
	val context = LocalContext.current
	
	var loadingIndicator by remember {
		mutableStateOf(false)
	}
	
	var timer by rememberSaveable {
		mutableIntStateOf(5)
	}
	
	val imeInsets = WindowInsets.ime // Detects the keyboard height
	val dialogPadding = imeInsets.asPaddingValues() // Converts it to padding values
	
	LaunchedEffect (key1 = timer){
		if(timer > 0){
			delay(1000)
			timer -= 1
		}
	}
	
	LaunchedEffect(sendOtpState) {
		if (sendOtpState.success){
			timer = 60
		}
	}
	LaunchedEffect(state.code) {
		if (state.code.size == 4){
			var code = ""
			state.code.forEach {
				if ( it != null) {
					code += it
				}
			}
			if (code.length == 4) {
				onVerifyClick(context, code)
				mixPanel.track("OtpPopulate", JSONObject().apply {
					put("success", false)
				})
			}
		}
	}
	LaunchedEffect(otpLoadingState) {
		loadingIndicator = otpLoadingState
	}
	LaunchedEffect(authenticationState.loading) {
		if (authenticationState.loading){
			loadingIndicator = true
		}
	}
	LaunchedEffect(authenticationState) {
		if (authenticationState.success){
			if (authenticationState.auth.buyer.identity != "BUYER"){
				onWrongUser()
			}else {
				onLoginSuccess()
			}
		}else if (authenticationState.state == 404){
			onVerifyOtpSuccess()
		}
	}
	
	SmsRetriever.getClient(context).startSmsRetriever()

	DisposableEffect(context) {
		val broadcastReceiver = SmsBroadcastReceiver().apply {
			setListener (
				object : SmsBroadcastReceiver.SmsListener {
					override fun onSmsReceived(message: String) {
						message.forEachIndexed { i, code ->
							onAction(OtpAction.OnEnterNumber(code.digitToInt(), i))
						}
//						otpCode = message
						onVerifyClick(context, message)
						mixPanel.track("OtpPopulate", JSONObject().apply {
							put("success", true)
						})
					}

					override fun onSmsTimeOut() {
						TODO("Not yet implemented")
					}
				}
			)
		}
		val intentFilter = IntentFilter(SmsRetriever.SMS_RETRIEVED_ACTION)
		if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
			context.registerReceiver(broadcastReceiver, intentFilter, Context.RECEIVER_EXPORTED)
		}
		onDispose {
			if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
				context.unregisterReceiver(broadcastReceiver)
			}
		}
	}
	
	Box {
		AuthBgScreen()
		Dialog(
			onDismissRequest = {
			},
			properties = DialogProperties(
				usePlatformDefaultWidth = false,
				dismissOnBackPress = false,
				dismissOnClickOutside = false
			)
		) {
			Box(
				modifier = Modifier
					.fillMaxSize()
					.padding(dialogPadding)
					.padding(horizontal = 16.dp)
					.background(Color.Transparent)
					.windowInsetsPadding(WindowInsets.safeContent)
			) {
				Box(
					modifier = Modifier
						.fillMaxWidth()
						.align(Alignment.BottomCenter)
						.background(
							color = surfaceColor,
							shape = RoundedCornerShape(40f)
						)
				) {
					Column(
						modifier = modifier
							.fillMaxWidth()
							.padding(16.dp),
						horizontalAlignment = Alignment.CenterHorizontally,
						verticalArrangement = Arrangement.Center
					) {
						
						Row(
							modifier = Modifier
								.fillMaxWidth()
						) {
							IconButton(
								modifier = Modifier,
								onClick = {
									onBack()
									clearOtpState()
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
							text = stringResource(R.string.otp_heading),
							style = MaterialTheme.typography.headlineMedium,
							color = greyPrimary1,
							textAlign = TextAlign.Center
						)
						
						Text(
							modifier = Modifier
								.fillMaxWidth(),
							text = stringResource(R.string.otp_subheading, mobileNumber),
							color = greySecondary4,
							style = MaterialTheme.typography.headlineSmall,
							textAlign = TextAlign.Center
						)
						
						Row(
							modifier = Modifier
								.padding(16.dp),
							verticalAlignment = Alignment.CenterVertically,
							horizontalArrangement = Arrangement.SpaceEvenly
						) {
							state.code.forEachIndexed { index, number ->
								OtpTextBox(
									number = number,
									focusRequester = focusRequesters[index],
									onFocusChanged = { isFocused ->
										if (isFocused) {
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
						if (timer != 0) {
							Row {
								Text(
									text = stringResource(R.string.resend_otp),
									style = MaterialTheme.typography.titleSmall,
									color = greySecondary1,
								)
								Spacer(modifier = Modifier.size(10.dp))
								Text(
									text = "${
										String.format(
											Locale.getDefault(),
											"%02d",
											timer / 60
										)
									}:${String.format(Locale.getDefault(), "%02d", timer % 60)}",
									style = MaterialTheme.typography.titleSmall,
									color = greyPrimary1
								)
							}
						} else {
							Column(
								horizontalAlignment = Alignment.CenterHorizontally,
							) {
								Text(
									text = stringResource(R.string.didnt_receive_otp),
									style = MaterialTheme.typography.titleSmall,
									color = greySecondary1,
								)
								
								CustomButton(
									modifier = Modifier
										.fillMaxWidth(),
									text = stringResource(R.string.resend),
									onClick = {
										onResendOtp()
									}
								)
							}
						}
//
//						CustomButton(
//							modifier = Modifier
//								.fillMaxWidth(),
//							text = stringResource(R.string.verify),
//							onClick = {
//								var code = ""
//								state.code.forEach {
//									code += it
//								}
//								onVerifyClick(context, code)
//							}
//						)
					}
				}
			}
		}
		
		LoadingOverlay(isLoading = loadingIndicator)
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
		onWrongUser = {},
		sendOtpState = SendOtpState(),
		state = TODO(),
		focusRequesters = TODO(),
		onAction = TODO(),
		modifier = TODO(),
		onResendOtp = TODO(),
		mobileNumber = TODO(),
		onBack = {},
		clearOtpState = { 5 },
		otpLoadingState = false,
		setLoading = {}
	)
}

