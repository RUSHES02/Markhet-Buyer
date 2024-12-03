package com.example.markhetbuyerclient.mainContainer.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.markhetbuyerclient.mainContainer.presentation.modals.IconItem
import com.example.markhetbuyerclient.ui.theme.primaryColor

@Composable
fun NavigationIcon(
	modifier: Modifier = Modifier,
	selected: Boolean = false,
	icon: IconItem,
	onClick: () -> Unit
){
	IconButton(
		modifier = modifier
			.size(70.dp)
			.clip(CircleShape)
			.background(
				if (selected) {
					primaryColor
				} else {
					Color.Transparent
				}
			),
		onClick = { onClick() }
	){
		Icon(
			imageVector = icon.icon,
			contentDescription = icon.description,
			tint = if (selected) {
				primaryColor
			} else {
				primaryColor
			}
		)
	}
}
