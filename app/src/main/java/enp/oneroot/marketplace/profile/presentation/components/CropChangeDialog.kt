package enp.oneroot.marketplace.profile.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import enp.oneroot.marketplace.R
import enp.oneroot.marketplace.authentication.presentation.components.CropTile
import enp.oneroot.marketplace.core.domain.CropTypes
import enp.oneroot.marketplace.core.presentation.components.ButtonType
import enp.oneroot.marketplace.core.presentation.components.CustomButton
import enp.oneroot.marketplace.core.presentation.utils.getCropName
import enp.oneroot.marketplace.profile.presentation.state.UpdateDetailState
import enp.oneroot.marketplace.ui.theme.greyPrimary1
import enp.oneroot.marketplace.ui.theme.greySecondary4
import enp.oneroot.marketplace.ui.theme.surfaceColor

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun CropChangeDialog(
	onDismiss: () -> Unit,
	selectedCrop: CropTypes,
	changeCrop: (CropTypes) -> Unit,
	cropState: UpdateDetailState
) {
	var cropList = listOf(
		CropTypes.TENDER_COCONUT,
		CropTypes.TURMERIC,
		CropTypes.BANANA,
		CropTypes.DRY_COCONUT
	)

	var selectCropIndex by remember {
		mutableIntStateOf(
			cropList.indexOf(selectedCrop)
		)
	}
	
	LaunchedEffect(cropState) {
		if (cropState.success) {
			onDismiss()
		}
	}
	
	Dialog(
		onDismissRequest = {
			onDismiss()
		},
	) {
		Column(
			modifier = Modifier
				.fillMaxWidth()
				.clip(RoundedCornerShape(40f))
				.background(surfaceColor)
				.padding(
					horizontal = 16.dp,
					vertical = 8.dp
				),
			horizontalAlignment = Alignment.CenterHorizontally,
			verticalArrangement = Arrangement.spacedBy(8.dp)
		) {
			Row {
				Spacer(modifier = Modifier.weight(1f))
				
				Icon(
					modifier = Modifier
						.clickable {
							onDismiss()
						},
					imageVector = Icons.Default.Close,
					contentDescription = "Close"
				)
			}
			
			Text(
				modifier = Modifier
					.fillMaxWidth(),
				text = stringResource(R.string.crop_chnage_head),
				style = MaterialTheme.typography.headlineMedium,
				color = greyPrimary1,
				textAlign = TextAlign.Left
			)
			
			Text(
				modifier = Modifier
					.fillMaxWidth(),
				text = stringResource(R.string.crop_change_subhead),
				color = greySecondary4,
				style = MaterialTheme.typography.headlineSmall
			)
		
			FlowRow(
				modifier = Modifier
					.fillMaxWidth(),
				horizontalArrangement = Arrangement.SpaceBetween,
				verticalArrangement = Arrangement.spacedBy(20.dp)
			) {
				cropList.forEachIndexed { i, crop ->
					CropTile(
						onClick = {
//							selectedCrop = crop
							selectCropIndex = i
						},
						isSelected = i == selectCropIndex,
						name = getCropName(crop),
					)
				}
			}
			
			Row(
				horizontalArrangement = Arrangement.spacedBy(16.dp)
			) {
				CustomButton(
					text = stringResource(R.string.cancel),
					onClick = {
						onDismiss()
					},
					buttonType = ButtonType.SECONDARY,
					modifier = Modifier
						.weight(1f)
				)
				
				CustomButton(
					text = stringResource(R.string.confirm),
					onClick = {
						changeCrop(cropList[selectCropIndex])
					},
					modifier = Modifier
						.weight(1f)
				)
			}
		}
	}
}

@Preview
@Composable
private fun CropChangeDialogPreview(){
	CropChangeDialog (
		onDismiss = {},
		changeCrop = {},
		selectedCrop = CropTypes.TENDER_COCONUT,
		cropState = UpdateDetailState()
	)
}