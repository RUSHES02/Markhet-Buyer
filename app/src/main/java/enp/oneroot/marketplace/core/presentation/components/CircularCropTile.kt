package enp.oneroot.marketplace.core.presentation.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import enp.oneroot.marketplace.core.domain.CropTypes
import enp.oneroot.marketplace.ui.theme.colorTransparent
import enp.oneroot.marketplace.ui.theme.greyTertiary2
import enp.oneroot.marketplace.ui.theme.secondaryColor2Trans1
import enp.oneroot.marketplace.R
import enp.oneroot.marketplace.core.presentation.utils.getCropName
import enp.oneroot.marketplace.core.presentation.utils.getCropsPic

@Composable
fun CircularCropTile(
	modifier: Modifier = Modifier,
	cropType: CropTypes?,
	color: Color = colorTransparent,
	selected: Boolean = false,
	onClick: (Boolean) -> Unit = { }
) {
	
	var isSelected by remember(selected) {
		mutableStateOf(selected)
	}
	LaunchedEffect(selected) {
		isSelected = selected
	}
	Box(
		modifier = modifier
			.clip(CircleShape)
			.width(75.dp)
			.aspectRatio(1f)
			.background(
				if (isSelected) {
					secondaryColor2Trans1
				} else {
					color
				}
			)
			.border(
				1.dp,
				if (isSelected) {
					secondaryColor2Trans1
				} else {
					greyTertiary2
				},
				shape = CircleShape
			)
			.clickable {
				onClick(isSelected)
			}
			.padding(10.dp),
		contentAlignment = Alignment.Companion.Center
	) {
		Image(
			modifier = Modifier
				.fillMaxSize(),
			painter =  if (cropType != null) painterResource(id = getCropsPic(cropType))
				else painterResource(R.drawable.crop_null)
			,
			contentScale = ContentScale.Companion.Crop,
			contentDescription = if (cropType != null) getCropName(cropType)
				else "Crop Null"
		)
	}
}

@Preview
@Composable
private fun CircularCropTilePreview() {
	CircularCropTile(
		cropType = CropTypes.TENDER_COCONUT,
		selected = false,
		onClick = {  }
	)
}