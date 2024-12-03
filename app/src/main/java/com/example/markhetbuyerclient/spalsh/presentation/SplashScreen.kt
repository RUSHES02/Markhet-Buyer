package com.example.markhetbuyerclient.spalsh.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import com.example.markhetbuyerclient.core.data.local.TokenManager
import com.example.markhetbuyerclient.core.presentation.navigation.AppNavGraph
import com.example.markhetbuyerclient.core.presentation.navigation.AuthenticationGraph
import org.koin.compose.koinInject

@Composable
fun SplashScreen(
	navController: NavController
) {
	val tokenManager: TokenManager = koinInject()
	if (tokenManager.getAccessToken() != null){
		navController.navigate(AppNavGraph)
	}else {
		navController.navigate(AuthenticationGraph)
	}
	Column(
		modifier = Modifier
			.fillMaxSize(),
		horizontalAlignment = Alignment.CenterHorizontally,
		verticalArrangement = Arrangement.Center
	) {
		Text(text = "Splash Screen")
	}
}