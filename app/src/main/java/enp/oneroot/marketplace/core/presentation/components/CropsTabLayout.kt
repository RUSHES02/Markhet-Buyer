package enp.oneroot.marketplace.core.presentation.components

import android.util.Log
import androidx.appcompat.app.AppCompatDelegate
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import enp.oneroot.marketplace.core.domain.CropTypes
import enp.oneroot.marketplace.core.presentation.modal.CropTabIUi
import enp.oneroot.marketplace.core.presentation.utils.getCropName
import enp.oneroot.marketplace.home.domain.modal.Crop
import enp.oneroot.marketplace.ui.theme.greySecondary1
import enp.oneroot.marketplace.ui.theme.secondaryColor1
import enp.oneroot.marketplace.ui.theme.surfaceColor

@Composable
fun CropsTabLayout(
	modifier: Modifier = Modifier,
	cropList: List<CropTypes>,
	onClick: (CropTypes) -> Unit,
	selectedCrop: CropTypes
) {
	
	var selectedTab by remember {
		mutableStateOf(selectedCrop)
	}
	var selectedIndex by remember {
		mutableIntStateOf(0)
	}
	val scrollState = rememberScrollState()
	Log.d("cropList", cropList.toString())
	val lngTag = AppCompatDelegate.getApplicationLocales().toLanguageTags()
	Box(
		modifier = Modifier
		
	) {
		Column(
			modifier = modifier
				.fillMaxWidth()
				.height(IntrinsicSize.Min)
				.background(surfaceColor)
				.padding(8.dp)
		) {
			Row(
				modifier = modifier
					.fillMaxWidth()
					.height(IntrinsicSize.Min)
					.horizontalScroll(scrollState)
					.padding(horizontal = 4.dp),
				verticalAlignment = Alignment.CenterVertically,
				horizontalArrangement = Arrangement.spacedBy(8.dp)
			) {
				cropList.forEachIndexed { i, crop ->
					CropTab(
						modifier = Modifier
							.padding(start = 0.dp),
						tabUi = CropTabIUi(
							cropType = crop,
							selected = selectedTab == crop,
						),
						onClick = { isSelected ->
							selectedTab = crop
							selectedIndex = i
							onClick(crop)
						},
						lngTag = lngTag
					)
				}
				
				Spacer(
					modifier = Modifier
						.weight(1f)
						.fillMaxHeight()
						.background(surfaceColor)
				)
			}
		}
	}
}

@Composable
private fun CropTab(
	modifier: Modifier = Modifier,
	tabUi: CropTabIUi,
	onClick: (Boolean) -> Unit,
	lngTag: String
) {
	var isSelected by remember(tabUi.selected) {
		mutableStateOf(tabUi.selected)
	}
	
	Column(
		modifier = modifier
			.width(IntrinsicSize.Min)
			.padding(5.dp)
			.pointerInput(Unit) {
				detectTapGestures(onTap = {
					isSelected = true
					onClick(isSelected)
				})
			},
		verticalArrangement = Arrangement.spacedBy(4.dp),
		horizontalAlignment = Alignment.CenterHorizontally
	) {
		CircularCropTile(
			modifier = Modifier,
			cropType = tabUi.cropType,
			selected = isSelected,
			onClick = { selected ->
				isSelected = true
				onClick(isSelected)
			}
		)
		Text(
			text = getCropName(tabUi.cropType,lngTag),
			color = if (isSelected) secondaryColor1
					else greySecondary1,
			maxLines = 1,
			overflow = TextOverflow.Ellipsis
		)
	}
}

@Preview
@Composable
private fun BookingsTabLayoutPreview() {
	CropsTabLayout(
		cropList = listOf(
            CropTypes.TENDER_COCONUT,
			CropTypes.DRY_COCONUT,
        ),
		onClick = {},
		selectedCrop = CropTypes.TENDER_COCONUT
	)
}

@Composable
fun Int.toDp(): Dp {
	return with(LocalDensity.current) { this@toDp.toDp() }
}