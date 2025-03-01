package enp.oneroot.marketplace.core.presentation.components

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
import enp.oneroot.marketplace.ui.theme.greySecondary1
import enp.oneroot.marketplace.ui.theme.greyTertiary2
import enp.oneroot.marketplace.ui.theme.primaryColor1

/**
 * Creates a shimmer effect modifier for composable elements.
 *
 * This function generates a shimmering, animated gradient effect that can be applied
 * for the loading effect for holder. The shimmer effect moves diagonally across the
 * composable, creating a visual loading or placeholder effect.
 *
 * @param modifier The base modifier to which the shimmer effect will be applied.
 * @param travelDistance The distance the shimmer animation travels. A larger value
 *                       results in a wider shimmer sweep. Defaults to 2000f.
 * @param shimmerAngle The angle (in degrees) of the shimmer's diagonal movement.
 *                     0 degrees is horizontal, 90 is vertical. Defaults to 20f.
 * @return A [Modifier] with the shimmer effect applied.
 *
 * @sample
 *  ```kotlin
 *  Box(modifier = Modifier
 *      .fillMaxWidth()
 *      .height(100.dp)
 *      .shimmerEffect()
 *  )
 *  ```
 *
 * Example Usage:
 * ```kotlin
 * @Composable
 * fun MyShimmeringComposable() {
 *     Column {
 *         Box(modifier = Modifier
 *             .fillMaxWidth()
 *             .height(50.dp)
 *             .shimmerEffect(travelDistance = 1500f, shimmerAngle = 30f)
 *         )
 *         Spacer(modifier = Modifier.height(16.dp))
 *         Text("Content Loaded", modifier = Modifier.fillMaxWidth())
 *     }
 * }
 *
 * //Colors needed for this specific implementation
 * val primaryColor1 = Color.LightGray
 * val greyTertiary2 = Color.Gray
 * val greySecondary1 = Color.DarkGray
 * ```
 */
@Composable
fun shimmerEffect(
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
