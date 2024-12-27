package com.example.markhetbuyerclient.home.presentation.components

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
import com.example.markhetbuyerclient.home.domain.modal.FilterCategory
import com.example.markhetbuyerclient.home.presentation.modals.FilterTagUi
import com.example.markhetbuyerclient.ui.theme.greySecondary3
import com.example.markhetbuyerclient.ui.theme.greyTertiary1
import com.example.markhetbuyerclient.ui.theme.greyTertiary2
import com.example.markhetbuyerclient.ui.theme.secondaryColor1
import com.example.markhetbuyerclient.ui.theme.secondaryColor2
import com.example.markhetbuyerclient.ui.theme.secondaryColor2Trans2

@Composable
fun FilterTag(
	modifier: Modifier = Modifier,
	filterTag: FilterTagUi,
	onClick: (Boolean) -> Unit
) {
	var isSelected by remember(filterTag.isSelected) {
		mutableStateOf(filterTag.isSelected)
	}
	Log.d("FilterTag", "${filterTag.name} || ${filterTag.isSelected}")
	Row(
		modifier = modifier
			.clip(RoundedCornerShape(20f))
			.background(
				if (isSelected) secondaryColor2Trans2 else greyTertiary2
			)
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
		if (isSelected) {
			Icon(
				modifier = Modifier
					.size(15.dp),
				imageVector = Icons.Default.Check,
				contentDescription = "",
				tint = secondaryColor1
			)
		}
		Text(
			text = filterTag.name,
			style = MaterialTheme.typography.labelMedium,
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