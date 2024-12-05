package com.example.markhetbuyerclient.core.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.markhetbuyerclient.ui.theme.backgroundDefault
import com.example.markhetbuyerclient.ui.theme.neutral5

@Composable
fun Tag(
	bgColor: Color = backgroundDefault,
	textColor: Color = neutral5,
	textSize: Int = 16,
	text: String
) {
	Box(
		modifier = Modifier
			.clip(RoundedCornerShape(10f))
			.background(bgColor)
			.padding(horizontal = 8.dp),
		contentAlignment = Alignment.Center,
	){
		Text(
			text = text,
			fontSize = textSize.sp,
			color = textColor,
			fontWeight = FontWeight.SemiBold,
			lineHeight = 22.sp
		)
	}
}

@Preview
@Composable
private fun TagPreview() {
	Tag(
		textSize = 16,
		text = "This Week"
	)
}