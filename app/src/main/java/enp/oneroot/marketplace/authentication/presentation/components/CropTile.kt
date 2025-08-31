package enp.oneroot.marketplace.authentication.presentation.components

import androidx.appcompat.app.AppCompatDelegate
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import enp.oneroot.marketplace.core.domain.CropTypes
import enp.oneroot.marketplace.core.presentation.utils.getCropName
import enp.oneroot.marketplace.core.presentation.utils.getCropType
import enp.oneroot.marketplace.core.presentation.utils.getCropsPic
import enp.oneroot.marketplace.ui.theme.greySecondary1
import enp.oneroot.marketplace.ui.theme.greyTertiary2
import enp.oneroot.marketplace.ui.theme.secondaryColor1
import enp.oneroot.marketplace.ui.theme.secondaryColor2Trans1

/**
 * Composable function for displaying a selectable crop.
 *
 * This component visually represents a crop item, allowing users to select or deselect it.
 * It displays the crop's image and name, with dynamic styling based on selection status.
 *
 * ### UI Behavior:
 * - **Background Color:**
 *   - `secondaryColor2Trans1` (when unselected)
 *   - `primaryColor2` (when selected)
 * - **Border Color:**
 *   - `greyTertiary2` (when unselected)
 *   - `secondaryColor1` (when selected)
 * - **Text Color:**
 *   - `greySecondary1` (when unselected)
 *   - `secondaryColor1` (when selected)
 *
 * @param onClick Callback function invoked when the crop is clicked.
 * @param selected Boolean indicating whether the crop is currently selected.
 * @param cropType String representing the crop's name.
 */
@Composable
fun CropTile(
	onClick: (Boolean) -> Unit,
	selected: Boolean = false,
	cropType: CropTypes
) {

	var isSelected by remember(selected) {
		mutableStateOf(selected)
	}
	val lngTag = AppCompatDelegate.getApplicationLocales().toLanguageTags()
	// Column layout for displaying the crop image and name
	Column(
		horizontalAlignment = Alignment.CenterHorizontally,
		verticalArrangement = Arrangement.spacedBy(6.dp)
	) {
		// Box for displaying the crop image with rounded corners
		Box(
			modifier = Modifier
				.width(77.dp)
				.aspectRatio(1f)
				.clip(RoundedCornerShape(40f))
				// Apply background color based on selection state
				.background(
					if (isSelected) {
						secondaryColor2Trans1
					} else {
						Color.Transparent
					}
				)
				// Apply border color based on selection state
				.border(
					1.dp,
					if (isSelected) {
						secondaryColor1
					} else {
						greyTertiary2
					},
					shape = RoundedCornerShape(40f)
				)
				.clickable {
					isSelected = !isSelected
					onClick(isSelected)
				},
		) {
			// Display the crop image
			Image(
				modifier = Modifier
					.fillMaxSize(),
				// get the crop image resource based on the crop name
				painter = painterResource(id = getCropsPic(cropType)),
				contentScale = ContentScale.Crop,
				contentDescription = cropType.toString()
			)
		}
		// Text displaying the crop name
		Text(
			text = getCropName(cropType, lngTag),
			// Apply text color based on selection state
			color = if (isSelected) {
				secondaryColor1
			} else {
				greySecondary1
			}
		)
	}
}

@Preview
@Composable
private fun CropTilePreview() {
	CropTile(
		onClick = {  },
		selected = true,
		cropType = CropTypes.DRY_COCONUT
	)
}