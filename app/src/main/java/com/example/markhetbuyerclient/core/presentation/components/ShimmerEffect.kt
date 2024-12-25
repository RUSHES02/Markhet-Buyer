package com.example.markhetbuyerclient.core.presentation.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import com.example.markhetbuyerclient.ui.theme.greyPrimary3
import com.example.markhetbuyerclient.ui.theme.greySecondary1
import com.example.markhetbuyerclient.ui.theme.greySecondary2
import com.example.markhetbuyerclient.ui.theme.greySecondary3
import com.example.markhetbuyerclient.ui.theme.greySecondary4
import com.example.markhetbuyerclient.ui.theme.greyTertiary2
import com.example.markhetbuyerclient.ui.theme.primaryColor1
import com.example.markhetbuyerclient.ui.theme.primaryColor3
import com.example.markhetbuyerclient.ui.theme.secondaryColor1

@Composable
fun ShimmerEffect(
	modifier: Modifier = Modifier,
	travelDistance: Float = 2000f,
	shimmerAngle: Float = 20f
): Modifier {
	val infiniteTransition = rememberInfiniteTransition()
	val translateAnim = infiniteTransition.animateFloat(
		initialValue = 0f,
		targetValue = travelDistance,
		animationSpec = infiniteRepeatable(
			animation = tween(durationMillis = 1000, easing = LinearEasing),
			repeatMode = RepeatMode.Restart
		)
	)
	
	// Colors for the shimmer effect
	val shimmerColors = listOf(
		primaryColor1,
		greyTertiary2,
		greySecondary1
	)
	
	val (xOffset, yOffset) = remember(shimmerAngle) {
		val radians = Math.toRadians(shimmerAngle.toDouble())
		kotlin.math.cos(radians).toFloat() * travelDistance to
			kotlin.math.sin(radians).toFloat() * travelDistance
	}
	
	return modifier.background(
		brush = Brush.linearGradient(
			colors = shimmerColors,
			start = Offset(-xOffset + translateAnim.value, -yOffset),
			end = Offset(translateAnim.value, travelDistance)
		)
	)
}
