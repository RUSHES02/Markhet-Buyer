package enp.oneroot.marketplace.core.presentation.components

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
import enp.oneroot.marketplace.ui.theme.greyPrimary1
import enp.oneroot.marketplace.ui.theme.surfaceColor
import enp.oneroot.marketplace.R
import enp.oneroot.marketplace.ui.theme.secondaryColor1

/**
 * A custom app bar composable that provides a consistent look and feel.
 *
 * @param title The title text to display in the app bar.
 * @param onBackClick An optional callback function to be invoked when the back button is clicked.
 * If null, no back button will be displayed.
 * @param icon An optional resource ID for an icon to display on the right side of the app bar.
 * If null, no icon will be displayed.
 *
 * Example Usage:
 *
 * CustomAppBar(
 *     title = "My Screen",
 *     onBackClick = { navController.popBackStack() },
 *     icon = R.drawable.ic_customer_support
 * )
 *
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomAppBar(
	title: String,
	onBackClick: (() -> Unit)? = null,
	icon: Int? = null,
) {
	// Custom app bar layout
	TopAppBar(
		title = {
			Box(
				modifier = Modifier.fillMaxWidth(),
			) {
				if (onBackClick != null) { // Display back button if onBackClick is provided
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
				
				// tittle text
				Text(
					modifier = Modifier
						.align(Alignment.Center),
					text = title,
					color = greyPrimary1,
					style = MaterialTheme.typography.headlineMedium
				)
				// display icon at the end if provided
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