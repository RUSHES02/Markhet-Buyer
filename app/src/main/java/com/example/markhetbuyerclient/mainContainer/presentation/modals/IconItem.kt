package com.example.markhetbuyerclient.mainContainer.presentation.modals

import androidx.compose.ui.graphics.vector.ImageVector

data class IconItem(
	val description: String,
	val icon: ImageVector,
	val onClick: () -> Unit
)
