package enp.oneroot.marketplace.core.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import enp.oneroot.marketplace.ui.theme.accentColor1
import enp.oneroot.marketplace.ui.theme.greyPrimary3

/**
 * A composable function that displays a tag with a specified background color and text.
 *
 * @param bgColor The background color of the tag. Defaults to `accentColor1`.
 * @param text The text content of the tag.
 *
 * Example Usage:
 * ```kotlin
 * Tag(text = "New")
 * Tag(bgColor = Color.Green, text = "Active")
 * ```
 */
@Composable
fun Tag(
	bgColor: Color = accentColor1,
	text: String
) {
	Box(
		modifier = Modifier
			.clip(RoundedCornerShape(10f))
			.background(bgColor)
			.padding(
				vertical = 4.dp,
				horizontal = 8.dp
			),
		contentAlignment = Alignment.Center,
	){
		Text(
			text = text,
			style = MaterialTheme.typography.labelMedium,
			color = greyPrimary3,
		)
	}
}

@Preview
@Composable
private fun TagPreview() {
	Tag(
		text = "This Week"
	)
}