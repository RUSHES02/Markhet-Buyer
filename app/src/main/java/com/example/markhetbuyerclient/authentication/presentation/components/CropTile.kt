package com.example.markhetbuyerclient.authentication.presentation.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.markhetbuyerclient.core.presentation.utils.getCropType
import com.example.markhetbuyerclient.core.presentation.utils.getCropsPic
import com.example.markhetbuyerclient.ui.theme.primaryColor

@Composable
fun CropTile(
	onClick: () -> Unit,
	isSelected: Boolean = false,
	name: String
) {
	Box(
		modifier = Modifier
			.width(120.dp)
			.aspectRatio(1f)
			.clip(RoundedCornerShape(40f))
			.border(
				if (isSelected) {
					1.dp
				} else {
					0.dp
				},
				if (isSelected) {
					primaryColor
				} else {
					Color.Transparent
				},
				shape = RoundedCornerShape(40f)
			)
			.clickable {
				onClick()
			},
	){
		Image(
			modifier = Modifier
				.fillMaxSize(),
			painter = painterResource(id = getCropsPic(getCropType(name))),
			contentScale = ContentScale.Crop,
			contentDescription = name
		)
	}
}

@Preview
@Composable
private fun CropTilePreview() {
	CropTile(
		onClick = {  },
		isSelected = true,
		name = "dry coconut"
	)
}