package com.example.markhetbuyerclient.home.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.markhetbuyerclient.ui.theme.borderDefault
import com.example.markhetbuyerclient.ui.theme.neutral2

@Composable
fun FilterTag(
	modifier: Modifier = Modifier,
	text: String,
	active: Boolean,
) {
	Row(
		modifier = modifier
			.clip(RoundedCornerShape(20f))
			.background(
				if (active) borderDefault else neutral2
			)
			.padding(8.dp),
		horizontalArrangement = Arrangement.spacedBy(4.dp),
		verticalAlignment = Alignment.CenterVertically
	) {
		if (active) {
			Icon(
				modifier = Modifier
					.size(15.dp),
				imageVector = Icons.Default.Check,
				contentDescription = "",
				tint = Color.White
			)
		}
		Text(
			text = text,
			fontSize = 16.sp,
			lineHeight = 16.sp,
			color = Color.White
		)
	}
}

@Preview
@Composable
private fun FilterTagPreview() {
	FilterTag(
		text = "Active",
		active = true,
	)
}