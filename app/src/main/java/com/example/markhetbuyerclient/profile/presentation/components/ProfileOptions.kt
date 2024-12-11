package com.example.markhetbuyerclient.profile.presentation.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.KeyboardArrowRight
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.markhetbuyerclient.ui.theme.neutral4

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
			.padding(4.dp),
		horizontalArrangement = Arrangement.SpaceBetween,
		verticalAlignment = Alignment.CenterVertically
	){
		Text(
			text = name,
			fontSize = 16.sp,
			color = neutral4
		)
		
		Icon(
			imageVector = Icons.Outlined.KeyboardArrowRight,
			contentDescription = ""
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