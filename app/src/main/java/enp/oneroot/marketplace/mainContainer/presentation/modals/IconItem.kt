package enp.oneroot.marketplace.mainContainer.presentation.modals

import androidx.compose.ui.graphics.vector.ImageVector

data class IconItem(
	val description: String,
	val icon: ImageVector,
	val onClick: () -> Unit
)
