package com.example.markhetbuyerclient.profile.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.example.markhetbuyerclient.ui.theme.neutral1
import com.example.markhetbuyerclient.R
import com.example.markhetbuyerclient.core.presentation.components.CustomButton
import com.example.markhetbuyerclient.profile.presentation.components.ProfileOptions
import com.example.markhetbuyerclient.ui.theme.neutral4
import com.example.markhetbuyerclient.ui.theme.neutral5

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(

) {
	Scaffold(
		topBar = {
			TopAppBar(
				modifier = Modifier,
				title = {
					Text(
						modifier = Modifier
							.fillMaxWidth(),
						text = "Profile",
						fontSize = 18.sp,
						textAlign = TextAlign.Center
					)
				},
				
				)
		}
	) { innerPadding ->
		Column(
			modifier = Modifier
				.fillMaxSize()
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
				Box(
					modifier = Modifier
						.size(80.dp)
						.clip(RoundedCornerShape(20f))
				) {
					AsyncImage(
						modifier = Modifier
							.clip(RoundedCornerShape(20f))
							.align(Alignment.Center)
							.background(neutral1)
							.fillMaxSize(),
						model = "",
//                        model = "https://mrwallpaper.com/images/hd/cool-profile-pictures-panda-man-gsl2ntkjj3hrk84s.jpg",
						contentDescription = "",
						placeholder = painterResource(id = R.drawable.ic_profile),
						contentScale = ContentScale.Crop
					)
				}
				
				Text(
					text = "Buyer Name",
					lineHeight = 24.sp,
					fontSize = 16.sp,
					color = neutral5
				)
				
				Row(
					verticalAlignment = Alignment.CenterVertically,
					horizontalArrangement = Arrangement.spacedBy(2.dp)
				) {
					Text(
						text = "Verified",
						lineHeight = 24.sp,
						fontSize = 14.sp,
						color = neutral5
					)
					
					Icon(
						modifier = Modifier
							.size(17.dp),
						imageVector = ImageVector.vectorResource(id = R.drawable.ic_verify),
						contentDescription = "Verified",
						tint = neutral5
					)
				}
			}
			
			Column(
				verticalArrangement = Arrangement.spacedBy(4.dp)
			){
				ProfileOptions(
					name = "Change Number",
					onClick = {}
				)
				ProfileOptions(
					name = "Change Language",
					onClick = {}
				)
				ProfileOptions(
					name = "Change Price",
					onClick = {}
				)
				ProfileOptions(
					name = "Your Bookings",
					onClick = {}
				)
			}
			
			CustomButton(
				modifier = Modifier
					,
				text = "Logout",
				onClick = {}
			)
			
			Row(
				horizontalArrangement = Arrangement.spacedBy(4.dp)
			) {
				Text(
					text = "Need Help?",
					fontSize = 16.sp,
					color = neutral4
				)
				Text(
					text = "Call Us",
					fontSize = 16.sp,
					fontWeight = FontWeight.SemiBold,
					color = Color.Black
				)
			}
		}
	}
}

@Preview
@Composable
private fun ProfileScreenPreview() {
	ProfileScreen()
}