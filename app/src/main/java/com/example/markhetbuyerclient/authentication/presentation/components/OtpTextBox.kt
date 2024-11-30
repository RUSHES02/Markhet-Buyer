package com.example.markhetbuyerclient.authentication.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.focusable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.markhetbuyerclient.ui.theme.colorSurface
import com.example.markhetbuyerclient.ui.theme.greyLight
import com.example.markhetbuyerclient.ui.theme.primaryColor

@Composable
fun OtpTextBox(
	modifier: Modifier = Modifier,
	value: String?,
) {
	var isFocused by remember { mutableStateOf(false) }
	val focusRequester = remember { FocusRequester() }
	
	Box(
		modifier = modifier
			.size(70.dp)
			.background(
				color = when {
					isFocused -> primaryColor.copy(alpha = 0.08f)
					value != "" -> primaryColor.copy(alpha = 0.08f)
					else -> greyLight
				}, shape = CircleShape
			)
			.border(
				1.dp,
				color = when {
					isFocused -> primaryColor
					value != "" -> primaryColor
					else -> greyLight
				}, shape = CircleShape
			)
			.focusRequester(focusRequester)
			.onFocusChanged { focusState ->
				isFocused = focusState.isFocused
			}
			.focusable(),
		
		contentAlignment = Alignment.Center
	) {
		Text(
			modifier = Modifier
				.align(Alignment.Center)
				.wrapContentHeight(),
			text = value.toString(),
			fontSize = 18.sp,
			style = MaterialTheme.typography.headlineSmall,
			color = Color.Black,
			textAlign = TextAlign.Center,
		)
	}
	
}