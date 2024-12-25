package com.example.markhetbuyerclient.core.presentation.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.markhetbuyerclient.ui.theme.greyPrimary1
import com.example.markhetbuyerclient.ui.theme.surfaceColor

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomAppBar(
	title: String,
	onBackClick: (() -> Unit)? = null
) {
	TopAppBar(
		title = {
			Box(
				modifier = Modifier.fillMaxWidth(),
			) {
				if (onBackClick != null) {
					IconButton(
						modifier = Modifier
							.align(Alignment.CenterStart),
						onClick = {
							onBackClick()
						}
					) {
						Icon(
							imageVector = Icons.Default.ArrowBackIosNew,
							contentDescription = "Back"
						)
					}
				}
				Text(
					modifier = Modifier
						.align(Alignment.Center),
					text = title,
					color = greyPrimary1,
					style = MaterialTheme.typography.headlineMedium
				)
			}
		},
		colors = TopAppBarDefaults.topAppBarColors(
			containerColor = surfaceColor
		),
		expandedHeight = 50.dp
	)
}