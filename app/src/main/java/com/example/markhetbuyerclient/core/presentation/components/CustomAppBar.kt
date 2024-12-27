package com.example.markhetbuyerclient.core.presentation.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.unit.dp
import com.example.markhetbuyerclient.ui.theme.greyPrimary1
import com.example.markhetbuyerclient.ui.theme.surfaceColor
import com.example.markhetbuyerclient.R
import com.example.markhetbuyerclient.ui.theme.secondaryColor1

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomAppBar(
	title: String,
	onBackClick: (() -> Unit)? = null,
	icon: Int? = null,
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
							imageVector = ImageVector.vectorResource(R.drawable.ic_back),
							contentDescription = "Back",
							tint = greyPrimary1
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
				if (icon != null) {
					Icon(
						modifier = Modifier
							.align(Alignment.CenterEnd),
						imageVector = ImageVector.vectorResource(icon),
						contentDescription = "Customer Support",
						tint = secondaryColor1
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