package enp.oneroot.marketplace.marketPrices.presentation.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.unit.dp
import enp.oneroot.marketplace.R
import enp.oneroot.marketplace.ui.theme.greyPrimary3
import enp.oneroot.marketplace.ui.theme.secondaryColor2Trans1
import enp.oneroot.marketplace.ui.theme.secondaryColor2Trans2
import kotlinx.coroutines.delay


@Composable
fun MarketPriceButton(
    onClick: () -> Unit,
){
    var alpha by remember { mutableFloatStateOf(1f) } // Controls transparency
    val animatedAlpha by animateFloatAsState(
        targetValue = alpha,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 500, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ), label = "Flashing Alpha"
    )

    LaunchedEffect(Unit) {
        while (true) {
            alpha = if (alpha == 1f) 0.3f else 1f // Switch between full and dim brightness
            delay(500) // Adjust speed of blinking
        }
    }
    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(20f))
            .background(secondaryColor2Trans1)
            .clickable {
                onClick()
            }
            .border(
                width = 1.dp,
                color = secondaryColor2Trans2,
                shape = RoundedCornerShape(20f)
            )
            .padding(8.dp)
            .graphicsLayer(alpha = animatedAlpha),
        horizontalArrangement = Arrangement.spacedBy(4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            modifier = Modifier
                .size(20.dp),
            painter = painterResource(R.drawable.ic_rupees),
            contentDescription = "Rupees",
            contentScale = ContentScale.Fit,
        )

        Text(
            text = stringResource(R.string.mandi_prices),
            style = MaterialTheme.typography.titleLarge,
            color = greyPrimary3,
        )

        Icon(
            modifier = Modifier
                .size(10.dp),
            imageVector = ImageVector.vectorResource(R.drawable.ic_arrow_right),
            contentDescription = "Right Arrow",
        )
    }
}