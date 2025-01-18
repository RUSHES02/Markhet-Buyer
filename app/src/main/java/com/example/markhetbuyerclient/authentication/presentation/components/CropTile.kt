package com.example.markhetbuyerclient.authentication.presentation.components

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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.markhetbuyerclient.core.presentation.utils.getCropName
import com.example.markhetbuyerclient.core.presentation.utils.getCropType
import com.example.markhetbuyerclient.core.presentation.utils.getCropsPic
import com.example.markhetbuyerclient.ui.theme.greySecondary1
import com.example.markhetbuyerclient.ui.theme.greyTertiary2
import com.example.markhetbuyerclient.ui.theme.secondaryColor1
import com.example.markhetbuyerclient.ui.theme.secondaryColor2Trans1

@Composable
fun CropTile(
	onClick: () -> Unit,
	isSelected: Boolean = false,
	name: String
) {
	val lngTag = AppCompatDelegate.getApplicationLocales().toLanguageTags()
	Column(
		horizontalAlignment = Alignment.CenterHorizontally,
		verticalArrangement = Arrangement.spacedBy(6.dp)
	) {
		Box(
			modifier = Modifier
				.width(77.dp)
				.aspectRatio(1f)
				.clip(RoundedCornerShape(40f))
				.background(
					if (isSelected) {
						secondaryColor2Trans1
					} else {
						Color.Transparent
					}
				)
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
					onClick()
				},
		) {
			Image(
				modifier = Modifier
					.fillMaxSize(),
				painter = painterResource(id = getCropsPic(getCropType(name))),
				contentScale = ContentScale.Crop,
				contentDescription = getCropName(getCropType(name), lngTag)
			)
		}
		
		Text(
			text = getCropName(getCropType(name), lngTag),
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
		isSelected = true,
		name = "dry coconut"
	)
}