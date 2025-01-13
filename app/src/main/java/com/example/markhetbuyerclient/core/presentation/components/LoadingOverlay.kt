package com.example.markhetbuyerclient.core.presentation.components

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.markhetbuyerclient.ui.theme.secondaryColor1
import com.example.markhetbuyerclient.ui.theme.secondaryColor2

@Composable
fun LoadingOverlay(isLoading: Boolean) {
	
	val interactionSource = remember { MutableInteractionSource() }
	
	if (isLoading) {
		Log.d("Loading", "LoadingOverlay: $isLoading")
		Box(
			modifier = Modifier
				.fillMaxSize()
				.background(Color.Black.copy(alpha = 0.3f))
				.clickable(
					interactionSource = interactionSource,
					indication = null,
					onClick = { }
				)
		) {
			CircularProgressIndicator(
				modifier = Modifier
					.align(Alignment.Center),
				color = secondaryColor1,
				trackColor = secondaryColor2,
				strokeWidth = 4.dp
			)
		}
	}
}
