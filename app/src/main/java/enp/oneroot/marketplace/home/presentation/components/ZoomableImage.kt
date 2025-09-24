package enp.oneroot.marketplace.home.presentation.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.calculatePan
import androidx.compose.foundation.gestures.calculateZoom
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.unit.IntSize
import coil3.compose.AsyncImage

@Composable
fun ZoomableImage(
    imageUrl: String?,
    onZoomChanged: (Boolean) -> Unit,
    minScale: Float = 1f,
    maxScale: Float = 5f,
    onDismiss: () -> Unit
) {
    var scale by remember { mutableFloatStateOf(1f) }
    var offset by remember { mutableStateOf(Offset.Zero) }
    var imageSize by remember { mutableStateOf(IntSize.Zero) }

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .clickable{
                onDismiss()
            },
        contentAlignment = Alignment.Center
    ) {

        val maxWidthPx = constraints.maxWidth.toFloat()
        val maxHeightPx = constraints.maxHeight.toFloat()

        AsyncImage(
            model = imageUrl,
            contentDescription = null,
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .onSizeChanged { imageSize = it } // capture displayed image size
                .graphicsLayer(
                    scaleX = scale,
                    scaleY = scale,
                    translationX = offset.x,
                    translationY = offset.y
                )
                .pointerInput(Unit) {
                    detectTapGestures(
                        onDoubleTap = { tapOffset ->
                            if (imageSize.width == 0 || imageSize.height == 0) return@detectTapGestures

                            val targetScale = if (scale > minScale + 0.01f) minScale else 2f
                            val scaleFactor = targetScale / scale
                            scale = targetScale

                            // Adjust offset relative to image
                            val centerX = imageSize.width / 2f
                            val centerY = imageSize.height / 2f
                            val newOffsetX =
                                (offset.x - (tapOffset.x - centerX) * (scaleFactor - 1))
                                    .coerceIn(-((scale - 1) * imageSize.width / 2), ((scale - 1) * imageSize.width / 2))
                            val newOffsetY =
                                (offset.y - (tapOffset.y - centerY) * (scaleFactor - 1))
                                    .coerceIn(-((scale - 1) * imageSize.height / 2), ((scale - 1) * imageSize.height / 2))
                            offset = Offset(newOffsetX, newOffsetY)

                            onZoomChanged(scale > minScale)
                        }
                    )
                }
                .pointerInput(Unit) {
                    awaitPointerEventScope {
                        while (true) {
                            val event = awaitPointerEvent()
                            val zoom = event.calculateZoom()
                            val pan = event.calculatePan()

                            if (scale > minScale || zoom != 1f) {
                                event.changes.forEach { it.consume() }

                                val newScale = (scale * zoom).coerceIn(minScale, maxScale)
                                scale = newScale

                                if (imageSize.width > 0 && imageSize.height > 0) {
                                    val maxX = (scale - 1) * imageSize.width / 2
                                    val maxY = (scale - 1) * imageSize.height / 2

                                    offset = Offset(
                                        x = (offset.x + pan.x * scale).coerceIn(-maxX, maxX),
                                        y = (offset.y + pan.y * scale).coerceIn(-maxY, maxY)
                                    )
                                }

                                onZoomChanged(scale > minScale + 0.01f)
                            } else {
                                onZoomChanged(false)
                            }
                        }
                    }
                }
        )
    }
}