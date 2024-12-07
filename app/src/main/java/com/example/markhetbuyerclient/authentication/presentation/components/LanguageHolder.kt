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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.markhetbuyerclient.authentication.presentation.modal.Language
import com.example.markhetbuyerclient.authentication.presentation.utils.getLanguagePic
import com.example.markhetbuyerclient.ui.theme.primaryColor

@Composable
fun LanguageHolder(
	onClick: () -> Unit,
	isSelected: Boolean = false,
	language: Language,
	width: Int = 150
) {
	Box(
		modifier = Modifier
			.width(width.dp)
			.aspectRatio(1.5f)
			.clip(RoundedCornerShape(20f))
			.border(
				if (isSelected) {
					1.dp
				}else {
					0.dp
				},
				primaryColor,
				shape = RoundedCornerShape(20f)
			)
			.clickable{
				onClick()
			},
	){
		Image(
			modifier = Modifier
				.fillMaxSize(),
			painter = painterResource(id = getLanguagePic(language.code)),
			contentScale = ContentScale.Crop,
			contentDescription = language.name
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