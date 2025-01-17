package com.example.markhetbuyerclient.spalsh.presentation

import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.navigation.NavController
import com.example.markhetbuyerclient.core.presentation.navigation.AppNavGraph
import com.example.markhetbuyerclient.core.presentation.navigation.AuthenticationGraph
import com.example.markhetbuyerclient.core.presentation.navigation.SplashScreen
import com.example.markhetbuyerclient.spalsh.presentation.state.VerifyTokenState
import com.example.markhetbuyerclient.R

@Composable
fun SplashScreen(
	verifyTokenState: VerifyTokenState,
	navController: NavController
) {
	LaunchedEffect(verifyTokenState) {
		if (!verifyTokenState.loading) {
			if (verifyTokenState.success) {
				Log.d("SplashScreen", "Navigating to AppNavGraph")
				navController.navigate(AppNavGraph) {
					popUpTo(SplashScreen) { inclusive = true }
				}
			} else {
				Log.d("SplashScreen", "Navigating to AuthenticationGraph")
				navController.navigate(AuthenticationGraph) {
					popUpTo(SplashScreen) { inclusive = true }
				}
			}
		}
	}
	
	Column(
		modifier = Modifier
			.fillMaxSize(),
		horizontalAlignment = Alignment.CenterHorizontally,
		verticalArrangement = Arrangement.Center
	) {
		Image(
			modifier = Modifier
				.fillMaxWidth(0.5f),
			painter = painterResource(R.drawable.img_markhet),
			contentDescription = "",
			contentScale = ContentScale.Crop
		)
	}
}