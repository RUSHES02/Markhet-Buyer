package com.example.markhetbuyerclient.core.presentation.components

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
			Text(
				modifier = Modifier,
				textAlign = TextAlign.Center,
				text = title,
				color = greyPrimary1,
				style = MaterialTheme.typography.headlineMedium
			)
		},
		navigationIcon = {
			if (onBackClick != null) {
				IconButton(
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
		},
		colors = TopAppBarDefaults.topAppBarColors(
			containerColor = surfaceColor
		),
		expandedHeight = 50.dp
	)
}