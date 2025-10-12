package enp.oneroot.marketplace.core.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.SliderState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import enp.oneroot.marketplace.ui.theme.colorTransparent
import enp.oneroot.marketplace.ui.theme.greyPrimary2
import enp.oneroot.marketplace.ui.theme.secondaryColor1
import enp.oneroot.marketplace.ui.theme.secondaryColor2
import enp.oneroot.marketplace.ui.theme.secondaryColor2Trans2
import kotlin.math.roundToInt

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomSlider(
    tickValues: List<Int>,
    value: Int,
    onValueChange: (Int) -> Unit,
    modifier: Modifier = Modifier,
    showIndicator: Boolean = false,
    showLabel: Boolean = false,
    enabled: Boolean = true,
    thumb: @Composable (thumbValue: String) -> Unit = {
        CustomSliderDefaults.Thumb(it)
    },
    track: @Composable (sliderState: SliderState) -> Unit = { sliderState ->
        CustomSliderDefaults.Track(sliderState)
    },
    indicator: @Composable (indicatorValue: Int) -> Unit = {
        CustomSliderDefaults.Indicator(indicatorValue = it)
    },
    label: @Composable (labelValue: Int) -> Unit = {
        CustomSliderDefaults.Label(labelValue = it)
    }
) {
    require(tickValues.isNotEmpty()) { "tickValues must not be empty" }

    // Map actual value → index
    val currentIndex = tickValues.indexOf(value).coerceAtLeast(0)
    var sliderIndex by remember { mutableFloatStateOf(currentIndex.toFloat()) }

    Column(modifier = modifier) {
        // Optional label above thumb
        if (showLabel) {
            Box(
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .padding(bottom = 4.dp),
                contentAlignment = Alignment.Center
            ) {
                    label(tickValues[sliderIndex.roundToInt()])
            }
        }

        // Slider over indices
        Slider(
            value = sliderIndex,
            onValueChange = { newIndex ->
                sliderIndex = newIndex
                val nearestIndex = newIndex.roundToInt().coerceIn(tickValues.indices)
                onValueChange(tickValues[nearestIndex])
            },
            valueRange = 0f..(tickValues.lastIndex.toFloat()),
            steps = tickValues.size - 2,
            enabled = enabled,
            thumb = {
                if (tickValues[sliderIndex.roundToInt()] > 0) {
                    thumb(tickValues[sliderIndex.roundToInt()].toString())
                }else {
                    thumb("")
                }
            },
            track = { sliderState ->
                track(sliderState)
            }
        )

        // Optional indicators under track
        if (showIndicator) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                tickValues.forEach { tick ->
                    indicator(tick)
                }
            }
        }
    }
}

object CustomSliderDefaults {
    @Composable
    fun Thumb(text: String) {
        Box(
            modifier = Modifier
                .clip(CircleShape)
                .size(28.dp)
                .background(secondaryColor2, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = text,
                color = secondaryColor1,
                style = MaterialTheme.typography.labelSmall
            )
        }
    }

    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    fun Track(sliderState: SliderState) {
        SliderDefaults.Track(
            modifier = Modifier
                .height(4.dp),
            sliderState = sliderState,
            colors = SliderDefaults.colors(
                activeTrackColor = secondaryColor1,
                inactiveTrackColor = secondaryColor2Trans2,
                activeTickColor = secondaryColor2Trans2,
                inactiveTickColor = secondaryColor1,
            ),
            thumbTrackGapSize = 1.dp
        )
    }

    @Composable
    fun Indicator(indicatorValue: Int) {
        Text(
            text = if (indicatorValue > 0) "$indicatorValue km" else "",
            style = MaterialTheme.typography.labelSmall
        )
    }

    @Composable
    fun Label(labelValue: Int) {
        Text(
            text = "$labelValue km",
            style = MaterialTheme.typography.bodySmall,
            color = if (labelValue > 0) greyPrimary2 else colorTransparent
        )
    }
}
