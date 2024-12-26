package com.example.markhetbuyerclient.profile.presentation.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.KeyboardArrowRight
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.markhetbuyerclient.ui.theme.greySecondary4

@Composable
fun ProfileOptions(
	onClick: () -> Unit = {},
	name: String
) {
	Row (
		modifier = Modifier
			.fillMaxWidth()
			.clickable {
				onClick()
			}
			.padding(
				horizontal = 8.dp,
				vertical = 8.dp
			),
		horizontalArrangement = Arrangement.SpaceBetween,
		verticalAlignment = Alignment.CenterVertically
	){
		Text(
			text = name,
			style = MaterialTheme.typography.headlineSmall,
			color = greySecondary4
		)
		
		Icon(
			imageVector = Icons.Outlined.KeyboardArrowRight,
			contentDescription = "",
			tint = greySecondary4
		)
	}
}

@Preview
@Composable
private fun ProfileOptionsPreview() {
	ProfileOptions(
		onClick = {},
		name = "Profile Options"
	)
}