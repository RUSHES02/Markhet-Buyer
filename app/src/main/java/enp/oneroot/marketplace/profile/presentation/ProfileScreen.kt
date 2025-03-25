package enp.oneroot.marketplace.profile.presentation

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.clevertap.android.sdk.CleverTapAPI
import com.mixpanel.android.mpmetrics.MixpanelAPI
import enp.oneroot.marketplace.BuildConfig
import enp.oneroot.marketplace.R
import enp.oneroot.marketplace.core.domain.CropTypes
import enp.oneroot.marketplace.core.domain.modal.Buyer
import enp.oneroot.marketplace.core.presentation.components.CustomAppBar
import enp.oneroot.marketplace.core.presentation.components.LoadingOverlay
import enp.oneroot.marketplace.home.presentation.state.GetDailyPriceState
import enp.oneroot.marketplace.priceControl.presentation.components.PriceChangeDialog
import enp.oneroot.marketplace.profile.presentation.components.CropChangeDialog
import enp.oneroot.marketplace.profile.presentation.components.LanguageChangeDialog
import enp.oneroot.marketplace.profile.presentation.components.LogOutDialog
import enp.oneroot.marketplace.profile.presentation.components.ProfileOptions
import enp.oneroot.marketplace.profile.presentation.state.LogoutState
import enp.oneroot.marketplace.profile.presentation.state.UpdateDetailState
import enp.oneroot.marketplace.ui.theme.greyPrimary3
import enp.oneroot.marketplace.ui.theme.greySecondary1
import enp.oneroot.marketplace.ui.theme.greySecondary2
import enp.oneroot.marketplace.ui.theme.greySecondary4
import enp.oneroot.marketplace.ui.theme.primaryColor3
import enp.oneroot.marketplace.ui.theme.secondaryColor1
import enp.oneroot.marketplace.ui.theme.surfaceColor
import org.json.JSONObject
import org.koin.compose.koinInject

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
	toBookings: () -> Unit,
	cropType: CropTypes,
	updateLanguage: (String) -> Unit = {},
	languageState: UpdateDetailState,
	clearLanguageState: () -> Unit,
	dailyPriceState: GetDailyPriceState,
	updatePrice: (String, Double) -> Unit,
	updatedPriceState: UpdateDetailState,
	buyerDetails: Buyer?,
	logout: () -> Unit,
	logoutState: LogoutState,
	getBuyerDetails: () -> Unit
) {
	val context = LocalContext.current
	val mixPanel: MixpanelAPI = koinInject()
	val cleverTap: CleverTapAPI = koinInject()
	
	var loadingIndicator by remember {
		mutableStateOf(false)
	}
	LaunchedEffect(Unit) {
		getBuyerDetails()
		mixPanel.track("ProfilePage")
		cleverTap.pushEvent("ProfilePage", mapOf(
			"Identity" to "BUYER",
		))
	}
	
	var priceEditDialog by remember {
		mutableStateOf(false)
	}
	if(priceEditDialog){
		PriceChangeDialog(
			onDismiss = {
				priceEditDialog = false
			},
			updatePrice = { variety, price ->
				updatePrice(variety, price)
			},
			priceState = updatedPriceState,
			priceObjectList = dailyPriceState.priceList,
			cropType = cropType,
			buyerId = buyerDetails?.id ?: ""
		)
	}
	LaunchedEffect(updatedPriceState) {
		loadingIndicator = updatedPriceState.loading
		Log.d("ProfileScreen", "Price: ${updatedPriceState.loading}")
	}
	
	var languageEditDialog by remember {
		mutableStateOf(false)
	}
	if (languageEditDialog){
		LanguageChangeDialog(
			onDismiss = {
				languageEditDialog = false
				clearLanguageState()
			},
			updateLanguage = { language ->
				updateLanguage(language)
			},
			languageState = languageState
		)
	}
	LaunchedEffect(languageState) {
		loadingIndicator = languageState.loading
		Log.d("ProfileScreen", "Language: ${languageState.loading}")
	}
	
	var cropEditDialog by remember {
		mutableStateOf(false)
	}
	if (cropEditDialog){
		CropChangeDialog(
			onDismiss = {
				cropEditDialog = false
			},
			changeCrop = {
				mixPanel.track("CustomerService", JSONObject().apply {
					put("source", "CropChange")
				})
				cleverTap.pushEvent("CustomerService", mapOf(
					"Identity" to "BUYER",
					"source" to "CropChange"
				))
				val dialIntent = Intent(Intent.ACTION_DIAL).apply {
					data = Uri.parse("tel:${BuildConfig.CUS_SER}")
				}
				context.startActivity(dialIntent)
			},
		)
	}
	
	var logOutDialog by remember {
		mutableStateOf(false)
	}
	if (logOutDialog){
		LogOutDialog(
			onDismiss = {
				logOutDialog = false
			},
			logout = {
				logout()
			}
		)
	}
	LaunchedEffect(logoutState) {
		if (logoutState.success){
			restartActivity(context)
		}
	}
	Scaffold(
		topBar = {
			CustomAppBar(
				title = stringResource(R.string.profile)
			)
		}
	) { innerPadding ->
		Box {
			Column(
				modifier = Modifier
					.fillMaxSize()
					.background(surfaceColor)
					.padding(innerPadding)
					.padding(16.dp)
					.verticalScroll(rememberScrollState()),
				horizontalAlignment = Alignment.CenterHorizontally,
				verticalArrangement = Arrangement.spacedBy(16.dp)
			) {
				Column(
					modifier = Modifier
						.fillMaxWidth(),
					horizontalAlignment = Alignment.CenterHorizontally,
					verticalArrangement = Arrangement.spacedBy(4.dp)
				) {
					Image(
						modifier = Modifier
							.size(80.dp)
							.clip(RoundedCornerShape(20f))
							.background(primaryColor3)
							.fillMaxSize(),
						painter = painterResource(R.drawable.img_user),
						contentDescription = "",
						contentScale = ContentScale.Crop
					)
					
					Text(
						text = buyerDetails?.name ?: "",
						style = MaterialTheme.typography.labelLarge,
						color = greyPrimary3
					)
					Text(
						text = buyerDetails?.mobileNumber ?: "",
						style = MaterialTheme.typography.bodyMedium,
						color = greySecondary2
					)
					Text(
						text = buyerDetails?.village ?: "",
						style = MaterialTheme.typography.bodyMedium,
						color = greySecondary2
					)
					if (buyerDetails?.isVerified == true) {
						Row(
							modifier = Modifier
								.height(IntrinsicSize.Min),
							verticalAlignment = Alignment.CenterVertically,
							horizontalArrangement = Arrangement.spacedBy(2.dp)
						) {
							Text(
								text = stringResource(R.string.verified),
								style = MaterialTheme.typography.titleSmall,
								color = greySecondary4
							)
							
							Icon(
								modifier = Modifier
									.size(20.dp),
								imageVector = ImageVector.vectorResource(id = R.drawable.ic_verify),
								contentDescription = "Verified",
								tint = secondaryColor1
							)
						}
					}
				}
				
				Column(
					verticalArrangement = Arrangement.spacedBy(4.dp)
				) {
					ProfileOptions(
						name = stringResource(R.string.change_language),
						onClick = {
							languageEditDialog = true
						}
					)
					ProfileOptions(
						name = "Change Crop",
						onClick = {
							cropEditDialog = true
						}
					)
					ProfileOptions(
						name = stringResource(R.string.change_price),
						onClick = {
							priceEditDialog = true
						}
					)
					ProfileOptions(
						name = stringResource(R.string.your_bookings),
						onClick = {
							toBookings()
						}
					)
					ProfileOptions(
						name = stringResource(R.string.logout),
						onClick = {
							logOutDialog = true
						}
					)
				}
				
				Spacer(modifier = Modifier.weight(1f))
				
				Row(
					modifier = Modifier
						.clickable {
							mixPanel.track("CustomerService", JSONObject().apply {
								put("source", "ProfilePage")
							})
							cleverTap.pushEvent("CustomerService", mapOf(
								"Identity" to "BUYER",
								"source" to "ProfilePage"
							))
							val dialIntent = Intent(Intent.ACTION_DIAL).apply {
								data = Uri.parse("tel:${BuildConfig.CUS_SER}")
							}
							context.startActivity(dialIntent)
						},
					horizontalArrangement = Arrangement.spacedBy(4.dp)
				) {
					Text(
						text = stringResource(R.string.need_help),
						style = MaterialTheme.typography.bodyMedium,
						color = greySecondary1
					)
					Text(
						text = stringResource(R.string.call_us),
						style = MaterialTheme.typography.bodyMedium,
						fontWeight = FontWeight.SemiBold,
						color = secondaryColor1
					)
				}
			}
			
			LoadingOverlay(loadingIndicator)
		}
	}
}

fun restartActivity(context: Context) {
	val activity = context as? Activity
	val intent = activity?.intent
	activity?.finish()
//	activity?.startActivity(intent)
}

@Preview
@Composable
private fun ProfileScreenPreview() {
	ProfileScreen(
		toBookings = {},
		updateLanguage = { },
		languageState = UpdateDetailState(),
		buyerDetails = Buyer(
			name = "Abhijaan",
			isVerified = true
		),
		logout = {},
		logoutState = LogoutState(),
		getBuyerDetails = {},
		dailyPriceState = GetDailyPriceState(),
		updatePrice = { a, b -> },
		updatedPriceState = UpdateDetailState(),
		cropType = CropTypes.TENDER_COCONUT,
		clearLanguageState = {  },
	)
}