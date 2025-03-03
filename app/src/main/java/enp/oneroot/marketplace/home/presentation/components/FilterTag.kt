package enp.oneroot.marketplace.home.presentation.components

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import enp.oneroot.marketplace.home.domain.modal.FilterCategory
import enp.oneroot.marketplace.home.presentation.modals.FilterTagUi
import enp.oneroot.marketplace.ui.theme.greySecondary3
import enp.oneroot.marketplace.ui.theme.greyTertiary2
import enp.oneroot.marketplace.ui.theme.secondaryColor1
import enp.oneroot.marketplace.ui.theme.secondaryColor2
import enp.oneroot.marketplace.ui.theme.secondaryColor2Trans2

/**
 * Custom composable to show filter tags
 *
 * @param modifier Modifier for the composable
 * @param filterTag FilterTagUi object to show
 * @param onClick Callback to be invoked when the tag is clicked-
 */
@Composable
fun FilterTag(
	modifier: Modifier = Modifier,
	filterTag: FilterTagUi,
	onClick: (Boolean) -> Unit
) {
	// Remember the selected state of the tag, change the state if the filterTag.isSelected is changes
	var isSelected by remember(filterTag.isSelected) { mutableStateOf(filterTag.isSelected) }
	Log.d("FilterTag", "${filterTag.name} || ${filterTag.isSelected}")
	Row(
		modifier = modifier
			.clip(RoundedCornerShape(20f))
			// Set the background color of the tag based on the selected state
			.background(
				if (isSelected) secondaryColor2Trans2 else greyTertiary2
			)
			// Set the border of the tag based on the selected state
			.border(
				1.dp,
				if (isSelected) secondaryColor2 else greyTertiary2,
				RoundedCornerShape(20f)
			)
			.clickable {
				isSelected = !isSelected
				onClick(isSelected)
			}
			.padding(8.dp),
		horizontalArrangement = Arrangement.spacedBy(4.dp),
		verticalAlignment = Alignment.CenterVertically
	) {
		// Show the check icon if the tag is selected
		if (isSelected) {
			Icon(
				modifier = Modifier
					.size(15.dp),
				imageVector = Icons.Default.Check,
				contentDescription = "",
				tint = secondaryColor1
			)
		}
		// Show the label of the tag
		Text(
			text = filterTag.name,
			style = MaterialTheme.typography.labelMedium,
			// Set the color of the label based on the selected state
			color = if (isSelected) secondaryColor1 else greySecondary3
		)
	}
}

@Preview
@Composable
private fun FilterTagPreview() {
	FilterTag(
		filterTag = FilterTagUi(
			name = "Abhijaan",
			category = FilterCategory.TALUK,
			isSelected = false
		),
		onClick = {},
	)
}