package com.example.markhetbuyerclient.profile.presentation

import android.content.Intent
import android.net.Uri
import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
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
import com.example.markhetbuyerclient.BuildConfig
import com.example.markhetbuyerclient.R
import com.example.markhetbuyerclient.core.domain.CropTypes
import com.example.markhetbuyerclient.core.domain.modal.Buyer
import com.example.markhetbuyerclient.core.presentation.components.CustomAppBar
import com.example.markhetbuyerclient.home.presentation.state.GetDailyPriceState
import com.example.markhetbuyerclient.priceControl.presentation.components.PriceChangeDialog
import com.example.markhetbuyerclient.profile.presentation.components.LanguageChangeDialog
import com.example.markhetbuyerclient.profile.presentation.components.LogOutDialog
import com.example.markhetbuyerclient.profile.presentation.components.ProfileOptions
import com.example.markhetbuyerclient.profile.presentation.state.UpdateDetailState
import com.example.markhetbuyerclient.ui.theme.greyPrimary3
import com.example.markhetbuyerclient.ui.theme.greySecondary1
import com.example.markhetbuyerclient.ui.theme.greySecondary4
import com.example.markhetbuyerclient.ui.theme.primaryColor3
import com.example.markhetbuyerclient.ui.theme.secondaryColor1
import com.example.markhetbuyerclient.ui.theme.surfaceColor
import com.mixpanel.android.mpmetrics.MixpanelAPI
import org.json.JSONObject
import org.koin.compose.koinInject

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
	toBookings: () -> Unit,
	updateLanguage: (String) -> Unit = {},
	cropType: CropTypes,
	languageState: UpdateDetailState,
	dailyPriceState: GetDailyPriceState,
	updatePrice: (String, Double) -> Unit,
	updatedPriceState: UpdateDetailState,
	buyerDetails: Buyer?,
	logout: () -> Unit,
	getBuyerDetails: () -> Unit
) {
	val TAG = "ProfileScreen"
	val context = LocalContext.current
	val mixPanel: MixpanelAPI = koinInject()
	
	LaunchedEffect(Unit) {
		getBuyerDetails()
		mixPanel.track("Page", JSONObject().apply {
			put("name", "Profile")
		})
	}
	
	Log.d(TAG, "ProfileScreen: $buyerDetails")
	
	var priceEditDialog by remember {
		mutableStateOf(false)
	}
//	val focusRequester = remember { FocusRequester() }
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
//			focusRequester = focusRequester,
			cropType = cropType
		)
	}
	
	var languageEditDialog by remember {
		mutableStateOf(false)
	}
	if (languageEditDialog){
		LanguageChangeDialog(
			onDismiss = {
				languageEditDialog = false
			},
			updateLanguage = { language ->
				updateLanguage(language)
			},
			languageState = languageState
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
	
	Scaffold(
		topBar = {
			CustomAppBar(
				title = stringResource(R.string.profile)
			)
		}
	) { innerPadding ->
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
			){
				ProfileOptions(
					name = stringResource(R.string.change_language),
					onClick = {
						languageEditDialog = true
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
					.clickable{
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
	}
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
		getBuyerDetails = {},
		dailyPriceState = GetDailyPriceState(),
		updatePrice = { a, b -> },
		updatedPriceState = UpdateDetailState(),
		cropType = CropTypes.TENDER_COCONUT
	)
}