package com.example.markhetbuyerclient.core.presentation.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.markhetbuyerclient.ui.theme.borderDefault
import com.example.markhetbuyerclient.ui.theme.greyLight
import com.example.markhetbuyerclient.ui.theme.neutral1
import com.example.markhetbuyerclient.ui.theme.neutral5

@Composable
fun CustomButton(
	text: String,
	onClick: () -> Unit,
	buttonType: ButtonType = ButtonType.PRIMARY,
	modifier: Modifier = Modifier
) {
	Button(
		onClick = onClick,
		modifier = modifier
			.fillMaxWidth()
			.padding(vertical = 8.dp),
		shape = RoundedCornerShape(20f),
		colors = ButtonDefaults.buttonColors(
			containerColor = if (buttonType == ButtonType.PRIMARY) borderDefault else neutral1,
			contentColor = Color.White
		),
		border = BorderStroke(1.dp, borderDefault)
	) {
		Text(
			text = text,
			lineHeight = 24.sp,
			fontSize = 16.sp,
			color = if (buttonType == ButtonType.PRIMARY) neutral1 else borderDefault
		)
	}
}

@Preview
@Composable
private fun CustomButtonPreview() {
	CustomButton(
		text = "Button",
		onClick = {},
		buttonType = ButtonType.ACCENT
	)
}

enum class ButtonType {
	PRIMARY,
	ACCENT
}