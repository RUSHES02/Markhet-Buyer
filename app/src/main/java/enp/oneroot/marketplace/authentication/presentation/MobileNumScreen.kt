package enp.oneroot.marketplace.authentication.presentation

import android.app.Activity
import android.app.PendingIntent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.IntentSenderRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.MutableTransitionState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withLink
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.google.android.gms.auth.api.identity.GetPhoneNumberHintIntentRequest
import com.google.android.gms.auth.api.identity.Identity
import com.mixpanel.android.mpmetrics.MixpanelAPI
import enp.oneroot.marketplace.R
import enp.oneroot.marketplace.authentication.presentation.state.SendOtpState
import enp.oneroot.marketplace.core.presentation.components.CustomButton
import enp.oneroot.marketplace.core.presentation.components.CustomTextField
import enp.oneroot.marketplace.ui.theme.greyPrimary1
import enp.oneroot.marketplace.ui.theme.greySecondary1
import enp.oneroot.marketplace.ui.theme.greySecondary4
import enp.oneroot.marketplace.ui.theme.secondaryColor1
import enp.oneroot.marketplace.ui.theme.surfaceColor
import kotlinx.coroutines.delay
import org.json.JSONObject
import org.koin.compose.koinInject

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
	sendOtpState: SendOtpState
) {
	val context = LocalContext.current
	val transitionState = remember { MutableTransitionState(false) }
	val mixPanel: MixpanelAPI = koinInject()
	
	// Delays the transition state change for animation after 4 seconds
	LaunchedEffect(Unit) {
		delay(4000)
		transitionState.targetState = true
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
					.padding(innerPadding)
			) {
				AnimatedVisibility(
					visible = transitionState.targetState,
					enter = fadeIn(
						animationSpec = tween(
							durationMillis = 3000,
							easing = LinearOutSlowInEasing
						)
					) +
						slideInVertically(
							initialOffsetY = { it },
							animationSpec = tween(
								durationMillis = 3000,
								easing = LinearOutSlowInEasing
							)
						),
					exit = fadeOut(animationSpec = tween(1000)) +
						slideOutVertically(
							targetOffsetY = { it },
							animationSpec = tween(durationMillis = 1000)
						)
				) {
					Box(
						modifier = Modifier
							.fillMaxWidth()
							.align(Alignment.BottomCenter)
							.windowInsetsPadding(WindowInsets.ime)
							.background(
								color = surfaceColor,
								shape = RoundedCornerShape(40f)
							)
					) {
						var mobileNumber by remember { mutableStateOf("") }
						val focusRequester = remember { FocusRequester() }
						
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
								onSuccess()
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
							Row(
								modifier = Modifier
									.fillMaxWidth()
							) {
								// Back button to navigate back
								IconButton(
									modifier = Modifier,
									onClick = {
										onBackClick()
									},
								) {
									Icon(
										imageVector = ImageVector.vectorResource(R.drawable.ic_back),
										contentDescription = "Back",
										tint = greyPrimary1
									)
								}
							}
							
							// Heading and subheading texts
							Column(
								verticalArrangement = Arrangement.spacedBy(
									8.dp,
									Alignment.CenterVertically
								),
							) {
								//Heading text
								Text(
									modifier = Modifier
										.fillMaxWidth(),
									text = stringResource(R.string.log_in_heading),
									style = MaterialTheme.typography.headlineMedium,
									color = greyPrimary1,
									textAlign = TextAlign.Center
								)
								
								//Subheading text
								Text(
									modifier = Modifier
										.fillMaxWidth(),
									text = stringResource(R.string.log_in_subheading),
									color = greySecondary4,
									style = MaterialTheme.typography.headlineSmall,
									textAlign = TextAlign.Center
								)
							}
							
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
								keyboardOptions = KeyboardOptions.Default.copy(
									keyboardType = KeyboardType.Number
								),
							)
							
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
							
							// Submit button
							CustomButton(
								modifier = Modifier
									.fillMaxWidth(),
								text = stringResource(R.string.submit),
								onClick = {
									//check if the mobile number is valid and invoke the onSendOtp callback
									if (mobileNumber.length < 10) errorNum =
										context.getString(R.string.error_num)
									else {
										onSendOtp(mobileNumber)
										mobileNumber = ""
									}
								}
							)
						}
					}
				}
			}
		}
	}
}

@Preview
@Composable
private fun MobileNumScreenPreview() {
	MobileNumScreen(
		onSendOtp = { },
		onSuccess = { },
		sendOtpState =  SendOtpState(),
		onBackClick = {}
	)
}