package enp.oneroot.marketplace.authentication.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import enp.oneroot.marketplace.authentication.presentation.modal.Language
import enp.oneroot.marketplace.ui.theme.greySecondary1
import enp.oneroot.marketplace.ui.theme.primaryColor2
import enp.oneroot.marketplace.ui.theme.secondaryColor1
import enp.oneroot.marketplace.ui.theme.secondaryColor2Trans1
import enp.oneroot.marketplace.ui.theme.surfaceColor

/**
 * Composable function that displays a selectable language holder.
 *
 * This component visually represents a language option, allowing users to select or deselect it.
 * It presents the language's abbreviation inside a bordered box, with dynamic styling
 * based on its selection state.
 *
 * ### UI Behavior:
 * - **Background Color:**
 *   - **Layer 1:** Always `surfaceColor`
 *   - **Layer 2:**
 *     - `secondaryColor2Trans1` (when unselected)
 *     - `primaryColor2` (when selected)
 * - **Border Color:**
 *   - `secondaryColor1` (when unselected)
 *   - `primaryColor2` (when selected)
 * - **Text Color:**
 *   - `greySecondary1` (when unselected)
 *   - `secondaryColor1` (when selected)
 *
 * @param modifier Modifier for styling and layout adjustments.
 * @param onClick Callback function invoked when the language holder is clicked.
 * @param isSelected Boolean indicating whether the language is currently selected.
 * @param language Language object containing the language's name and code.
 */
@Composable
fun LanguageHolder(
	modifier: Modifier = Modifier,
	onClick: () -> Unit,
	isSelected: Boolean = false,
	language: Language,
) {
	Box(
		modifier = modifier
			.fillMaxWidth(0.4f)
			.aspectRatio(1.5f)
			.shadow(
				elevation = 5.dp,
				shape = RoundedCornerShape(40f), // or any other shape
				clip = true
			)
			.clip(RoundedCornerShape(40f))
			.background(
				if (isSelected) {
					secondaryColor1
				} else {
					surfaceColor
				}
			)
			.padding(8.dp )
			.clickable{
				onClick()
			},
		contentAlignment = Alignment.Center
	){
		// Display the language abbreviation
		Text(
			text = getLanguageText(language),
			// Apply text color and border based on selection state
			color = if (isSelected) {
				surfaceColor
			} else {
				secondaryColor1
			},
			style = MaterialTheme.typography.headlineLarge
				.copy(
					fontSize = 30.sp,
					lineHeight = 30.sp
				),
		)
	}
}

@Preview
@Composable
private fun LanguageHolderPreview(){
	LanguageHolder(
		onClick = {},
		isSelected = true,
		language = Language(
			name = "English",
			code = "en"
		)
	)
}

/**
 * Returns the display text for a given language.
 *
 * This function maps a language code to its corresponding display text.
 * Currently, it supports English ("en"), Hindi ("hi"), Tamil ("ta"), and Kannada ("kn").
 * For any other language code, it defaults to "English".
 *
 * @param language The Language object containing the language code.
 * @return The display text for the given language.
 */
private fun getLanguageText(language: Language): String {
	return when (language.code) {
		"en" -> "English"
		"hi" -> "हिंदी"
		"ta" -> "தமிழ்"
		"kn" -> "ಕನ್ನಡ"
		"te" -> "తెలుగు"
		else -> "English"
	}
}