package com.example.markhetbuyerclient.authentication.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.markhetbuyerclient.authentication.presentation.modal.Language
import com.example.markhetbuyerclient.ui.theme.greySecondary1
import com.example.markhetbuyerclient.ui.theme.primaryColor2
import com.example.markhetbuyerclient.ui.theme.secondaryColor1
import com.example.markhetbuyerclient.ui.theme.secondaryColor2Trans1
import com.example.markhetbuyerclient.ui.theme.surfaceColor
import kotlinx.coroutines.flow.Flow

@Composable
fun LanguageHolder(
	modifier: Modifier = Modifier,
	onClick: () -> Unit,
	isSelected: Boolean = false,
	language: Language,
	width: Float = 150f
) {
	Box(
		modifier = modifier
			.width(width.dp)
			.aspectRatio(1f)
			.clip(RoundedCornerShape(40f))
			.background(surfaceColor)
			.border(
				1.dp,
				if (isSelected) {
					secondaryColor1
				} else {
					primaryColor2
				},
				shape = RoundedCornerShape(40f)
			)
			.padding(if (isSelected) 8.dp else 0.dp)
			.background(
				if (isSelected) {
					secondaryColor2Trans1
				} else {
					primaryColor2
				},
				RoundedCornerShape(40f)
			)
			.clickable{
				onClick()
			},
		contentAlignment = Alignment.Center
	){
		Text(
			text = getLanguageText(language),
			color = if (isSelected) {
				secondaryColor1
			} else {
				greySecondary1
			},
			style = MaterialTheme.typography.headlineLarge.copy(fontSize = 42.sp),
		)
	}
}

@Preview
@Composable
private fun LanguageHolderPreview(){
	LanguageHolder(
		onClick = {},
		isSelected = false,
		language = Language(
			name = "English",
			code = "en"
		)
	)
}

fun getLanguageText(language: Language): String {
	return when (language.code) {
		"en" -> "En"
		"hi" -> "हिं"
		"ta" -> "த"
		"kn" -> "ಕ"
		else -> "English"
	}
}