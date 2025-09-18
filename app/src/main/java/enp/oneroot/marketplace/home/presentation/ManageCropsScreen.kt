package enp.oneroot.marketplace.home.presentation

import androidx.appcompat.app.AppCompatDelegate
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.clevertap.android.sdk.CleverTapAPI
import com.mixpanel.android.mpmetrics.MixpanelAPI
import enp.oneroot.marketplace.R
import enp.oneroot.marketplace.core.domain.CropTypes
import enp.oneroot.marketplace.core.presentation.components.CircularCropTile
import enp.oneroot.marketplace.core.presentation.components.CustomAppBar
import enp.oneroot.marketplace.core.presentation.components.LoadingOverlay
import enp.oneroot.marketplace.core.presentation.utils.getCropName
import enp.oneroot.marketplace.home.presentation.state.CropState
import enp.oneroot.marketplace.ui.theme.dangerColor
import enp.oneroot.marketplace.ui.theme.greyPrimary1
import enp.oneroot.marketplace.ui.theme.greyPrimary3
import enp.oneroot.marketplace.ui.theme.primaryColor1
import enp.oneroot.marketplace.ui.theme.secondaryColor1
import enp.oneroot.marketplace.ui.theme.secondaryColor2Trans1
import enp.oneroot.marketplace.ui.theme.surfaceColor
import org.json.JSONObject
import org.koin.compose.koinInject

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ManageCropsScreen(
	savedCropList: List<CropTypes> = emptyList(),
	onDelete: (CropTypes) -> Unit,
	addCrop: (CropTypes) -> Unit,
	navController: NavController,
	createCropState: CropState,
) {
	val mixPanel: MixpanelAPI = koinInject()
	val cleverTap: CleverTapAPI = koinInject()
	val cropList = listOf(
		CropTypes.TENDER_COCONUT,
		CropTypes.DRY_COCONUT,
		CropTypes.BANANA,
		CropTypes.TURMERIC,
		CropTypes.MAIZE,
		CropTypes.SUNFLOWER,
	)
	val cropsNotAdded = cropList.filterNot { it in savedCropList }
	var loadingIndicator by remember {
		mutableStateOf(false)
	}
	LaunchedEffect(Unit) {
		mixPanel.track("CropManagementPage")
		cleverTap.pushEvent("CropManagementPage")
	}
	LaunchedEffect(createCropState.loading) {
		loadingIndicator = createCropState.loading
	}
	Scaffold(
		topBar = {
			CustomAppBar(
				title = stringResource(R.string.your_crops),
				onBackClick = {
					navController.popBackStack()
				},
			)
		}
	){innerPadding ->
		Box {
			Column(
				modifier = Modifier
					.fillMaxSize()
					.background(surfaceColor)
					.padding(innerPadding)
					.padding(16.dp)
					.verticalScroll(rememberScrollState()),
				horizontalAlignment = Alignment.CenterHorizontally,
				verticalArrangement = Arrangement.spacedBy(16.dp)
			) {
				if (cropsNotAdded.isNotEmpty()) {
					Text(
						modifier = Modifier
							.fillMaxWidth(),
						text = stringResource(R.string.add_more_crops),
						style = MaterialTheme.typography.labelMedium,
						color = greyPrimary1
					)
					cropsNotAdded.forEach { crop ->
						AddCropItem(
							cropType = crop,
							onAdd = { newCrop ->
								addCrop(newCrop)
								mixPanel.track("CropAdded", JSONObject().apply {
									put("source", "CropManagement")
									put("crop", crop)
								})
								cleverTap.pushEvent("CropAdded", mapOf(
									"source" to "CropManagement",
									"crop" to crop
								))
							}
						)
					}
				}
				
				if (savedCropList.isNotEmpty()) {
					Text(
						modifier = Modifier
							.fillMaxWidth(),
						text = stringResource(R.string.crops_you_re_growing),
						style = MaterialTheme.typography.labelMedium,
						color = greyPrimary1
					)
					savedCropList.forEach { crop ->
						SavedCropItem(
							modifier = Modifier
								.fillMaxWidth(),
							cropType = crop,
							onDelete = { cropType,  ->
								onDelete(cropType)
								mixPanel.track("CropDeleted", JSONObject().apply {
									put("crop", crop)
								})
								cleverTap.pushEvent("CropDeleted", mapOf(
									"crop" to crop
								))
							}
						)
					}
				}
			}
			
			LoadingOverlay(loadingIndicator)
		}
	}
}

@Composable
private fun SavedCropItem(
	cropType: CropTypes,
	onDelete: (CropTypes) -> Unit,
	modifier: Modifier = Modifier
){
	val lngTag = AppCompatDelegate.getApplicationLocales().toLanguageTags()
	Row (
		modifier = modifier
			.clip(RoundedCornerShape(20f))
			.background(primaryColor1)
			.padding(
				horizontal = 16.dp,
				vertical = 8.dp
			),
		horizontalArrangement = Arrangement.spacedBy(8.dp),
		verticalAlignment = Alignment.CenterVertically
	){
		CircularCropTile(
			cropType = cropType,
		)
		Text(
			text = getCropName(cropType, lngTag),
			modifier = Modifier.weight(1f),
			style = MaterialTheme.typography.labelMedium,
			color = greyPrimary3,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
		)
		
		IconButton(
			modifier = Modifier
				.clip(CircleShape)
				.background(dangerColor.copy(alpha = 0.2f)),
			onClick = {
				onDelete(cropType)
			}
		) {
			Icon(
				imageVector = ImageVector.vectorResource(id = R.drawable.ic_delete),
				contentDescription = "Call",
				tint = dangerColor
			)
		}
	}
}

@Composable
private fun AddCropItem(
	cropType: CropTypes,
	onAdd: (CropTypes) -> Unit,
	modifier: Modifier = Modifier
){
	val lngTag = AppCompatDelegate.getApplicationLocales().toLanguageTags()
	Row (
		modifier = modifier
			.clip(RoundedCornerShape(20f))
			.background(primaryColor1)
			.padding(
				horizontal = 16.dp,
				vertical = 8.dp
			),
		horizontalArrangement = Arrangement.spacedBy(8.dp),
		verticalAlignment = Alignment.CenterVertically
	){
		CircularCropTile(
			cropType = cropType,
		)
		Text(
			text = getCropName(cropType, lngTag),
			modifier = Modifier.weight(1f),
			style = MaterialTheme.typography.labelMedium,
			color = greyPrimary3
		)
		
		IconButton(
			modifier = Modifier
				.clip(CircleShape)
				.background(secondaryColor2Trans1),
			onClick = {
				onAdd(cropType)
			}
		) {
			Icon(
				imageVector = ImageVector.vectorResource(id = R.drawable.ic_add),
				contentDescription = "Call",
				tint = secondaryColor1
			)
		}
	}
}