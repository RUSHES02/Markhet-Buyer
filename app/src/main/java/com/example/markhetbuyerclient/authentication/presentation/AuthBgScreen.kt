package com.example.markhetbuyerclient.authentication.presentation

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.markhetbuyerclient.R

@Composable
fun AuthBgScreen() {
	Image(
		modifier = Modifier
			.fillMaxSize(),
		painter = painterResource(R.drawable.img_auth_bg),
		contentDescription = "",
		contentScale = ContentScale.Crop
	)
}

@Preview
@Composable
private fun AuthBgScreenPreview() {
	AuthBgScreen()
}