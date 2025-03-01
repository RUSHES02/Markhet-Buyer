package enp.oneroot.marketplace.core.presentation.components

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import enp.oneroot.marketplace.ui.theme.greyPrimary1

/**
 * A composable function that displays a screen title.
 *
 * This function renders a text element styled as a headline medium, using a predefined grey color.
 * It is intended to be used as a title for a screen.
 *
 * @param text The title text to display.
 */
@Composable
fun ScreenTitle(text: String) {
	Text(
		text = text,
		style = MaterialTheme.typography.headlineMedium,
		color = greyPrimary1,
	)
}

@Preview
@Composable
private fun ScreenTitlePreview() {
	ScreenTitle("Title Preview")
}