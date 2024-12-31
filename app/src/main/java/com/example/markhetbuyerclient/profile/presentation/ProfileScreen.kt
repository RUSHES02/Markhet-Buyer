package com.example.markhetbuyerclient.profile.presentation

import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.markhetbuyerclient.R
import com.example.markhetbuyerclient.core.domain.modal.Buyer
import com.example.markhetbuyerclient.core.presentation.components.CustomAppBar
import com.example.markhetbuyerclient.priceControl.presentation.components.PriceChangeDialog
import com.example.markhetbuyerclient.profile.presentation.components.ChangeNumberDialog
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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
	updateMobileNumber: (String) -> Unit = {},
	mobileState: UpdateDetailState,
	updatePrice: (String, Double) -> Unit,
	priceState: UpdateDetailState,
	updateLanguage: (String) -> Unit = {},
	languageState: UpdateDetailState,
	buyerDetails: Buyer?,
	logout: () -> Unit,
	getBuyerDetails: () -> Unit
) {
	val TAG = "ProfileScreen"
	val focusRequester = remember { FocusRequester() }
	
	LaunchedEffect(Unit) {
		getBuyerDetails()
	}
	
	Log.d(TAG, "ProfileScreen: $buyerDetails")
	
	var mobileEditDialog by remember {
		mutableStateOf(false)
	}
	if (mobileEditDialog){
		ChangeNumberDialog(
			onDismissRequest = {
				mobileEditDialog = false
			},
			updateNumber = { mobile ->
				updateMobileNumber(mobile)
			},
			mobileState = mobileState,
			mobileNumber = buyerDetails!!.mobileNumber!!
		)
	}
	
	var priceEditDialog by remember {
		mutableStateOf(false)
	}
//	val focusRequester = remember { FocusRequester() }
	if(priceEditDialog){
		PriceChangeDialog(
			onDismiss = {
				priceEditDialog = false
			},
			updatePrice = {variety, price ->
				updatePrice(variety, price)
			},
			priceState = priceState,
			price = 26.3,
			focusRequester = focusRequester
		)
		LaunchedEffect(Unit) {
			focusRequester.requestFocus()
		}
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
				title = "Profile"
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
						.background(primaryColor3 )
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
							text = "Verified",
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
					name = "Change Number",
					onClick = {
						mobileEditDialog = true
					}
				)
				ProfileOptions(
					name = "Change Language",
					onClick = {
						languageEditDialog = true
					}
				)
				ProfileOptions(
					name = "Change Price",
					onClick = {
						priceEditDialog = true
					}
				)
				ProfileOptions(
					name = "Your Bookings",
					onClick = {}
				)
				ProfileOptions(
					name = "Logout",
					onClick = {
						logOutDialog = true
					}
				)
			}
			
			Spacer(modifier = Modifier.weight(1f))
			
			Row(
				horizontalArrangement = Arrangement.spacedBy(4.dp)
			) {
				Text(
					text = "Need Help?",
					style = MaterialTheme.typography.bodyMedium,
					color = greySecondary1
				)
				Text(
					text = "Call Us",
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
		updateMobileNumber = { },
		mobileState = UpdateDetailState(),
		updatePrice = {a, b -> },
		priceState = UpdateDetailState(),
		updateLanguage = { },
		languageState = UpdateDetailState(),
		buyerDetails = Buyer(
			name = "Abhijaan",
			isVerified = true
		),
		logout = {},
		getBuyerDetails = {}
	)
}