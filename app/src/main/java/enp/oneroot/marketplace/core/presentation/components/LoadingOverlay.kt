package enp.oneroot.marketplace.core.presentation.components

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
import enp.oneroot.marketplace.ui.theme.secondaryColor1
import enp.oneroot.marketplace.ui.theme.secondaryColor2

/**
 * Displays a semi-transparent loading overlay with a circular progress indicator.
 *
 * This composable provides a full-screen overlay that dims the underlying content
 * and displays a circular progress indicator in the center. It's typically used to
 * indicate that an operation is in progress and to prevent user interaction with
 * the underlying UI.
 *
 * @param isLoading A boolean flag indicating whether the loading overlay should be visible.
 *                  If `true`, the overlay is shown; otherwise, it's hidden.
 *
 * Example Usage:
 * ```
 *  var loading by remember { mutableStateOf(false) }
 *
 *  Column {
 *      Button(onClick = { loading = true }) {
 *          Text("Start Loading")
 *      }
 *      LoadingOverlay(isLoading = loading)
 *
 *      // other composable UI
 *  }
 * ```
 */
@Composable
fun LoadingOverlay(isLoading: Boolean) {
	
	val interactionSource = remember { MutableInteractionSource() }
	
	if (isLoading) {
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
