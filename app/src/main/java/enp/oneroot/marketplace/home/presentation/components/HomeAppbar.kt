package enp.oneroot.marketplace.home.presentation.components

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import enp.oneroot.marketplace.R
import enp.oneroot.marketplace.core.data.local.mapper.toBuyerEntity
import enp.oneroot.marketplace.core.domain.CropTypes
import enp.oneroot.marketplace.core.domain.modal.UserPlan
import enp.oneroot.marketplace.core.presentation.components.CircularCropTile
import enp.oneroot.marketplace.home.presentation.state.FiltersState
import enp.oneroot.marketplace.home.presentation.state.TenderCoconutFilterState
import enp.oneroot.marketplace.ui.theme.colorGolden
import enp.oneroot.marketplace.ui.theme.greyPrimary3
import enp.oneroot.marketplace.ui.theme.greySecondary2
import enp.oneroot.marketplace.ui.theme.greySecondary3
import enp.oneroot.marketplace.ui.theme.infoColor
import enp.oneroot.marketplace.ui.theme.primaryColor3
import enp.oneroot.marketplace.ui.theme.secondaryColor1
import enp.oneroot.marketplace.ui.theme.secondaryColor2Trans2
import enp.oneroot.marketplace.ui.theme.surfaceColor

/**
 * Custom app bar for the home tab screen.
 *
 * @param modifier Modifier to be applied to the layout.
 * @param cropType Type of crop being displayed.
 * @param priceChange Callback to be invoked when the price changes.
 * @param onHarvestFilter Callback to be invoked when the harvest filter changes.
 * @param onVerifiedFilter Callback to be invoked when the verified filter changes.
 * @param toFilterPage Callback to be invoked when the filter page is to be displayed.
 * @param filterState State object containing the filter information.
 */
@Composable
fun HomeAppbar(
	modifier: Modifier = Modifier,
	changeCrop: (CropTypes) -> Unit,
	cropType: CropTypes,
	cropList: List<CropTypes>,
	priceChange: () -> Unit,
	onHarvestFilter: (Boolean) -> Unit,
	onVerifiedFilter: (Boolean) -> Unit,
	toFilterPage: () -> Unit,
	filterState: FiltersState,
	userPlan: UserPlan = UserPlan.FREE,
	toManageCrops: () -> Unit
) {
	var crop by remember {
		mutableStateOf(cropType)
	}
	LaunchedEffect(cropType) {
		crop = cropType
		Log.d("homeAppBar", "CropType: $cropType")
	}
	var switchCropDialog by remember {
		mutableStateOf(false)
	}

    var userPlanState by remember(userPlan) {
        mutableStateOf(userPlan)
    }
    LaunchedEffect(userPlan) {
        Log.d("homeRepository", "HomeAppBar: ${userPlan}")
        userPlanState = userPlan
    }

	var proPlanDialog by remember {
		mutableStateOf(false)
	}
	if (proPlanDialog){
		ProPlanDialog(
            onDismiss = {
				proPlanDialog = false
			},
        )
	}

	if (switchCropDialog){
		SwitchCropDialog(
			onDismiss = {
				switchCropDialog = false
			},
			changeCrop = { cropType ->
				changeCrop(cropType)
				switchCropDialog = false
			},
			selectedCrop = cropType,
			cropList = cropList,
			toManageCrops = {
				toManageCrops()
			}
		)
	}

	Column(
		modifier = modifier
			.fillMaxWidth()
			.background(surfaceColor)
			.padding(
				horizontal = 16.dp,
				vertical = 8.dp
			),
		verticalArrangement = Arrangement.spacedBy(16.dp)
	) {
		Row(
			modifier = Modifier
				.fillMaxWidth(),
			horizontalArrangement = Arrangement.SpaceBetween,
			verticalAlignment = Alignment.CenterVertically
		) {
			when (userPlanState) {
                UserPlan.FREE -> {
					FreePlanIndicator(
						onClick = {
							proPlanDialog = true
						}
					)
				}
                UserPlan.PREMIUM -> {
					PaidIndicator()
				}
            }
			
			Spacer(modifier = Modifier.weight(1f))

			Row(
				modifier = Modifier
					.clip(RoundedCornerShape(80f))
					.background(secondaryColor2Trans2)
					.clickable {
						switchCropDialog = true
					}
					.padding(4.dp),
				verticalAlignment = Alignment.CenterVertically,
				horizontalArrangement = Arrangement.spacedBy(4.dp)
			){
				CircularCropTile(
                    cropType = crop,
					color = primaryColor3,
					modifier = Modifier
						.size(40.dp),
					onClick = {
						switchCropDialog = true
					}
                )
				Icon(
					imageVector = ImageVector.vectorResource(id = R.drawable.ic_switch),
					tint = secondaryColor1,
					contentDescription = "",
				)
			}

		}
		// Row related to filters

	}
}

@Preview
@Composable
fun FreePlanIndicator(
	onClick: () -> Unit = {}
) {
	// Indicator to show the user is on the free plan
	Column(
		modifier = Modifier
			.clip(RoundedCornerShape(20f))
			.background(infoColor)
//			.clickable { onClick() }
			.padding(
				vertical = 4.dp,
				horizontal = 8.dp
			),
				horizontalAlignment = Alignment.CenterHorizontally
			) {
				Text(
					text = stringResource(R.string.you_re_on),
					color = greySecondary3,
					style = MaterialTheme.typography.labelSmall
				)
				Text(
					text = stringResource(R.string.free_plan),
					color = greySecondary2,
					style = MaterialTheme.typography.titleLarge
				)
			}
}

@Preview
@Composable
fun PaidIndicator() {
	// Indicator to show the user is on the free plan
	Column(
		modifier = Modifier
			.clip(RoundedCornerShape(20f))
			.background(
				brush = Brush.horizontalGradient(
					colors = listOf(
						colorGolden.copy(alpha = 0.9f), // left side
						primaryColor3,                        // middle
						colorGolden                       // right side
					)
				)
			)
			.padding(
				vertical = 4.dp,
				horizontal = 8.dp
			),
		horizontalAlignment = Alignment.CenterHorizontally
	) {
		Text(
			text = stringResource(R.string.you_re_on),
			color = greyPrimary3,
			style = MaterialTheme.typography.labelSmall
		)
		Text(
			text = stringResource(R.string.paid_plan),
			color = greyPrimary3,
			style = MaterialTheme.typography.titleLarge
		)
	}
}

@Preview
@Composable
private fun HomeAppbarPreview() {
	HomeAppbar(
		priceChange = { },
		changeCrop = {},
		onHarvestFilter = { },
		onVerifiedFilter = { },
		toFilterPage = { },
		modifier = Modifier,
		filterState = TenderCoconutFilterState(),
		cropType = CropTypes.TENDER_COCONUT,
		userPlan = UserPlan.PREMIUM,
		cropList = listOf(
			CropTypes.TENDER_COCONUT,
		),
		toManageCrops = {}
	)
}