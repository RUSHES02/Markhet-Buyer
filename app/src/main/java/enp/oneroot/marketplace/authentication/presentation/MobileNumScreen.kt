package enp.oneroot.marketplace.authentication.presentation

import android.app.Activity
import android.app.PendingIntent
import android.content.Context
import android.util.Log
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.IntentSenderRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.core.MutableTransitionState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.ime
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.withLink
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.google.android.gms.auth.api.identity.GetPhoneNumberHintIntentRequest
import com.google.android.gms.auth.api.identity.Identity
import com.mixpanel.android.mpmetrics.MixpanelAPI
import enp.oneroot.marketplace.R
import enp.oneroot.marketplace.authentication.presentation.state.AuthenticationState
import enp.oneroot.marketplace.authentication.presentation.state.SendOtpState
import enp.oneroot.marketplace.core.presentation.components.CustomTextField
import enp.oneroot.marketplace.core.presentation.components.ImeActions
import enp.oneroot.marketplace.core.presentation.components.LoadingOverlay
import enp.oneroot.marketplace.ui.theme.greyPrimary1
import enp.oneroot.marketplace.ui.theme.greySecondary1
import enp.oneroot.marketplace.ui.theme.secondaryColor1
import enp.oneroot.marketplace.ui.theme.surfaceColor
import kotlinx.coroutines.delay
import org.json.JSONObject
import org.koin.compose.koinInject
import java.util.Locale

/**
 * @author Abhijaan Ganguly
 * This screen is to collect the mobile number of the user
 * @param onSendOtp Function invoked when the user proceeds to the next step.
 * @param onSuccess Function invoked upon successful sending of the otp.
 * @param onBackClick Function invoked when the user clicks on the back button.
 * @param sendOtpState Current send otp state.
 */
@Composable
fun MobileNumScreen(
	onSendOtp: (String) -> Unit,
	onSuccess: () -> Unit,
	onBackClick: () -> Unit,
	sendOtpState: SendOtpState,
	//otp screen
	onVerifyClick: (Context, String) -> Unit,
	authenticationState: AuthenticationState,
	onResendOtp: () -> Unit,
	onLoginSuccess: () -> Unit,
	onVerifyOtpSuccess: () -> Unit,
	onWrongUser: () -> Unit,
	clearOtpState: () -> Unit,
	otpLoadingState: Boolean,
) {
	val context = LocalContext.current
	val transitionState = remember { MutableTransitionState(false) }
	val mixPanel: MixpanelAPI = koinInject()


	var mobileNumber by remember { mutableStateOf("") }
	var otp by remember { mutableStateOf("") }
	val focusRequester = remember { FocusRequester() }

	// Delays the transition state change for animation after 4 seconds
	LaunchedEffect(Unit) {
		delay(4000)
		transitionState.targetState = true
	}

	// State variable to track loading state and display loading indicator
	var loadingIndicator by remember { mutableStateOf(false) }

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

	// if the otp is still verifying display the loading indicator
	LaunchedEffect(otpLoadingState) {
		loadingIndicator = otpLoadingState
	}
	// if the user is logging in display the loading indicator
	LaunchedEffect(authenticationState.loading) {
		loadingIndicator = authenticationState.loading
		Log.d("checkUser", "loading ${authenticationState.loading} || success ${authenticationState.success}")
	}
	LaunchedEffect(authenticationState) {
		Log.d("checkUser", "success ${authenticationState.success}")
		if (!authenticationState.success && !authenticationState.loading){
			otp = ""
			loadingIndicator = false
			Log.d("checkUser", "success2 ${authenticationState.success}")
			Toast.makeText(context, "Invalid OTP", Toast.LENGTH_SHORT).show()
		}
	}

	//countdown timer for resend otp
	var timer by rememberSaveable { mutableIntStateOf(60) }
	//decrease the timer each second
	LaunchedEffect (timer, sendOtpState.success){
		if(timer > 0 && sendOtpState.success){
			delay(1000)
			timer -= 1
		}
	}
	// reset the timer for 1 min if the otp is send successfully
	LaunchedEffect(sendOtpState) {
		if (sendOtpState.success){
			timer = 60
			focusRequester.requestFocus()
		}
	}

	//UI layout
	Scaffold { innerPadding ->
		Box(
			modifier = Modifier
				.fillMaxSize()
				.background(Color.Transparent)
		) {
			// Background screen with an image carousel
			AuthBgScreen(
				modifier = Modifier
					.fillMaxSize()
			)
			// Animated visibility for smooth transition effect
			Box (
				modifier = Modifier
					.padding(16.dp)
					.align(Alignment.BottomCenter)
					.windowInsetsPadding(WindowInsets.ime)
					.padding(innerPadding)
			) {
				Box(
					modifier = Modifier
						.fillMaxWidth()
						.align(Alignment.BottomCenter)
//						.windowInsetsPadding(WindowInsets.ime)
						.background(
							color = surfaceColor,
							shape = RoundedCornerShape(40f)
						)
				) {

					// Function to get phone number hint from Google Identity API
					val phoneNumberHintIntentResultLauncher =
						rememberLauncherForActivityResult(
							contract = ActivityResultContracts.StartIntentSenderForResult()
						) { result ->
							try {
								val phoneNumberHint = Identity
									.getSignInClient(context as Activity)
									.getPhoneNumberFromIntent(result.data)
								mobileNumber = phoneNumberHint.substring(3).takeLast(10)
								mixPanel.track("MobilePopulate", JSONObject().apply {
									put("success", true)
								})
							} catch (e: Exception) {
								println( e.message.toString())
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
										println( e.message.toString())
									}
								}
								.addOnFailureListener {
								}
						} catch (e: Exception) {
							println( e.message.toString())
						}
					}

					// Observe OTP sending state and navigate on success
					LaunchedEffect(sendOtpState) {
						if (sendOtpState.success) {
//							onSuccess()
						}
					}

					LaunchedEffect(otp) {
						if (otp.length == 4){
							onVerifyClick(context, otp)
							mixPanel.track("OtpPopulate", JSONObject().apply {
								put("success", false)
							})
						}
					}

					// Request focus and fetch phone number hint on screen launch
					LaunchedEffect(Unit) {
						focusRequester.requestFocus()
						getPhoneNumberHint()
					}
					// state variable for error message for invalid mobile number
					var errorNum by remember { mutableStateOf("") }
					Column(
						modifier = Modifier
							.fillMaxWidth()
							.padding(16.dp),
						verticalArrangement = Arrangement.spacedBy(16.dp),
						horizontalAlignment = Alignment.CenterHorizontally
					) {

						// Mobile number input field
						CustomTextField(
							modifier = Modifier
								.fillMaxWidth()
								.focusRequester(focusRequester),
							label = stringResource(R.string.label_mob),
							placeholder = stringResource(R.string.pholder_mob),
							description = stringResource(R.string.des_mob),
							value = mobileNumber,
							error = errorNum,
							onValueChange = {
								//check if the length of the phone number does not exceed 10
								if (it.length <= 10)
									mobileNumber = it
							},
							trailingIcon = R.drawable.ic_next,
							trailingIconClick = {
								//check if the mobile number is valid and invoke the onSendOtp callback
								if (mobileNumber.length < 10) errorNum =
									context.getString(R.string.error_num)
								else {
									onSendOtp(mobileNumber)
//									mobileNumber = ""
								}
							},
							keyboardOptions = KeyboardOptions.Default.copy(
								keyboardType = KeyboardType.Number
							),
							actions = ImeActions.NEXT
						)

						if (sendOtpState.success) {
							CustomTextField(
								modifier = Modifier
									.fillMaxWidth()
									.focusRequester(focusRequester),
								label = "",
								placeholder = stringResource(R.string.enter_otp),
								keyboardOptions = KeyboardOptions.Default.copy(
									keyboardType = KeyboardType.Number
								),
								value = otp,
								onValueChange = {
									//check if the length of the otp does not exceed 4
									if (it.length <= 4)
										otp = it
								},
							)

							//Resend otp
							if (timer != 0) { //if the timer running show the countdown
								Log.d("timer", timer.toString())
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
								Row(
									modifier = Modifier
										.fillMaxWidth()
										.clickable {
											onResendOtp()
										},
									horizontalArrangement = Arrangement.Center,
								) {
									Text(
										text = stringResource(R.string.resend),
										style = MaterialTheme.typography.titleSmall,
										color = greySecondary1,
									)
								}
							}
						}

						val annotatedString = buildAnnotatedString {
							withLink(
								//Hyperlink to the farmer app
								LinkAnnotation.Url(url = "https://play.google.com/store/apps/details?id=enp.oneroot.farmerMarketplace")
							) {
								withStyle(
									style = SpanStyle(
										color = greySecondary1,
									)
								) {
									append(context.getString(R.string.switch_to_farmer))
								}
								withStyle(
									style = SpanStyle(
										color = secondaryColor1,
									)
								) {
									append(context.getString(R.string.click_here))
								}
							}
						}

						//Text to navigate to the farmer app if downloaded by mistake
						Row(
							horizontalArrangement = Arrangement.spacedBy(4.dp)
						) {
							Text(
								text = annotatedString,
								style = MaterialTheme.typography.bodyMedium,
								color = greySecondary1
							)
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
private fun MobileNumScreenPreview() {
}