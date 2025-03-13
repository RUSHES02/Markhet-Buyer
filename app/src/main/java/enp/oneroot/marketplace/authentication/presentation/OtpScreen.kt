package enp.oneroot.marketplace.authentication.presentation

import android.content.Context
import android.content.IntentFilter
import android.os.Build
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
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
import com.google.android.gms.auth.api.phone.SmsRetriever
import com.mixpanel.android.mpmetrics.MixpanelAPI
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
import kotlinx.coroutines.delay
import org.json.JSONObject
import org.koin.compose.koinInject
import java.util.Locale

/**
 * @author Abhijaan Ganguly
 * This screen is for the otp to enter and verify
 * @param onVerifyClick Function invoked when the user clicks submit.
 * @param authenticationState Current authentication state.
 * @param state Current otp code.
 * @param onResendOtp Function invoked when the user clicks resend otp.
 * @param mobileNumber Mobile number of the user.
 * @param onBack Function invoked when the user clicks on the back button.
 * @param onLoginSuccess Function invoked upon successful login.
 * @param onVerifyOtpSuccess Function when the opt is verified successfully and user is going through sign up process.
 * @param onWrongUser Function invoked when the login user is not a buyer.
 * @param sendOtpState Current send otp state.
 * @param focusRequesters List of focus requesters for otp code digits.
 * @param onAction Function invoked when the user interacts with the otp code digits.
 * @param clearOtpState Function invoked to clear the otp state when the user goes to the next screen.
 * @param otpLoadingState Current otp loading state.
 */
@Composable
fun OtpScreen(
	modifier: Modifier = Modifier,
	onVerifyClick: (Context, String) -> Unit,
	authenticationState: AuthenticationState,
	state: OtpState,
	onResendOtp: () -> Unit,
	mobileNumber: String,
	onBack: () -> Unit,
	onLoginSuccess: () -> Unit,
	onVerifyOtpSuccess: () -> Unit,
	onWrongUser: () -> Unit,
	sendOtpState: SendOtpState,
	focusRequesters: List<FocusRequester>,
	onAction: (OtpAction) -> Unit,
	clearOtpState: () -> Unit,
	otpLoadingState: Boolean,
) {
	val mixPanel: MixpanelAPI = koinInject()
	val context = LocalContext.current
	
	// State variable to track loading state and display loading indicator
	var loadingIndicator by remember { mutableStateOf(false) }
	
	//countdown timer for resend otp
	var timer by rememberSaveable { mutableIntStateOf(60) }
	//decrease the timer each second
	LaunchedEffect (timer){
		if(timer > 0){
			delay(1000)
			timer -= 1
		}
	}
	// reset the timer for 1 min if the otp is send successfully
	LaunchedEffect(sendOtpState) {
		if (sendOtpState.success){
			timer = 60
		}
	}
	
	// when the otp is entered then process the code and verify the code
	LaunchedEffect(state.code) {
		if (state.code.size == 4){
			var code = ""
			//converting the array of digits to string
			state.code.forEach {
				if ( it != null) {
					code += it
				}
			}
			//if the otp is of length 4 verify the code
			if (code.length == 4) {
				onVerifyClick(context, code)
				mixPanel.track("OtpPopulate", JSONObject().apply {
					put("success", false)
				})
			}
		}
	}
	
	// if the otp is still verifying display the loading indicator
	LaunchedEffect(otpLoadingState) {
		loadingIndicator = otpLoadingState
	}
	// if the user is logging in display the loading indicator
	LaunchedEffect(authenticationState.loading) {
		if (authenticationState.loading){
			loadingIndicator = true
		}
	}
	// navigate to the correct screen after otp is verified successfully
	LaunchedEffect(authenticationState) {
		if (authenticationState.success){ // if the user is logging in but the user is not buyer
			if (authenticationState.auth.buyer.identity != "BUYER"){
				onWrongUser()
			}else { // if a buyer is trying to login
				onLoginSuccess()
			}
		}else if (authenticationState.state == 404){ // if the user is not found so follow sign up process
			onVerifyOtpSuccess()
		}
	}
	
	// start the sms retriever
	SmsRetriever.getClient(context).startSmsRetriever()

	DisposableEffect(context) {
		//broadcast receiver to receive the otp
		val broadcastReceiver = SmsBroadcastReceiver().apply {
			setListener (
				object : SmsBroadcastReceiver.SmsListener {
					override fun onSmsReceived(message: String) {
						message.forEachIndexed { i, code ->
							onAction(OtpAction.OnEnterNumber(code.digitToInt(), i))
						}
//						onVerifyClick(context, message)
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
		//dispose the broadcast receiver when the composable is disposed
		onDispose {
			if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
				context.unregisterReceiver(broadcastReceiver)
			}
		}
	}
	
	//UI layout
	Scaffold { innerPadding ->
		// Background screen with an image carousel
		AuthBgScreen()
		
		Box(
			modifier = Modifier
				.fillMaxSize()
				.padding(16.dp)
				.background(Color.Transparent)
		) {
			Box(
				modifier = Modifier
					.fillMaxSize()
					.background(Color.Transparent)
					.padding(horizontal = 16.dp)
					.windowInsetsPadding(WindowInsets.safeContent)
			) {
				Box(
					modifier = Modifier
						.fillMaxWidth()
						.padding(innerPadding)
						.windowInsetsPadding(WindowInsets.ime)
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
						
						//heading text
						Text(
							modifier = Modifier
								.fillMaxWidth(),
							text = stringResource(R.string.otp_heading),
							style = MaterialTheme.typography.headlineMedium,
							color = greyPrimary1,
							textAlign = TextAlign.Center
						)
						
						//subheading text
						Text(
							modifier = Modifier
								.fillMaxWidth(),
							text = stringResource(R.string.otp_subheading, mobileNumber),
							color = greySecondary4,
							style = MaterialTheme.typography.headlineSmall,
							textAlign = TextAlign.Center
						)
						
						//otp text fields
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
						
						//Resend otp
						if (timer != 0) { //if the timer running show the countdown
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
						} else { //if the timer is 0 then show the resend otp button
							Column(
								horizontalAlignment = Alignment.CenterHorizontally,
							) {
								Text(
									text = stringResource(R.string.didnt_receive_otp),
									style = MaterialTheme.typography.titleSmall,
									color = greySecondary1,
								)
								
								// resend otp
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
					}
				}
			}
		}
		//loading indicator overlay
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
	)
}

