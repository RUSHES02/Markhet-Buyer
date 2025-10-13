package enp.oneroot.marketplace.home.presentation

import android.content.Intent
import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.core.net.toUri
import coil3.compose.AsyncImage
import coil3.request.ImageRequest
import enp.oneroot.marketplace.R
import enp.oneroot.marketplace.analytics.Analytics
import enp.oneroot.marketplace.analytics.CallAnalytics
import enp.oneroot.marketplace.calls.presentation.state.CreateCallState
import enp.oneroot.marketplace.core.domain.CropTypes
import enp.oneroot.marketplace.core.presentation.components.ButtonType
import enp.oneroot.marketplace.core.presentation.components.CustomButton
import enp.oneroot.marketplace.core.presentation.components.LoadingOverlay
import enp.oneroot.marketplace.core.presentation.components.Tag
import enp.oneroot.marketplace.core.presentation.utils.getPriceUnit
import enp.oneroot.marketplace.home.domain.modal.Banana
import enp.oneroot.marketplace.home.domain.modal.Crop
import enp.oneroot.marketplace.home.domain.modal.CropReportedType
import enp.oneroot.marketplace.home.domain.modal.DryCoconut
import enp.oneroot.marketplace.home.domain.modal.Maize
import enp.oneroot.marketplace.home.domain.modal.Sunflower
import enp.oneroot.marketplace.home.domain.modal.TenderCoconut
import enp.oneroot.marketplace.home.domain.modal.Turmeric
import enp.oneroot.marketplace.home.domain.modal.toCropHolderUi
import enp.oneroot.marketplace.home.presentation.components.CropDetailHolder
import enp.oneroot.marketplace.home.presentation.components.CropDetailsLoading
import enp.oneroot.marketplace.home.presentation.components.ZoomableImage
import enp.oneroot.marketplace.home.presentation.modals.CropDetail
import enp.oneroot.marketplace.home.presentation.state.GetCropState
import enp.oneroot.marketplace.ui.theme.accentColor1
import enp.oneroot.marketplace.ui.theme.colorTransparent
import enp.oneroot.marketplace.ui.theme.farmerSaidColor
import enp.oneroot.marketplace.ui.theme.greyPrimary3
import enp.oneroot.marketplace.ui.theme.greySecondary2
import enp.oneroot.marketplace.ui.theme.greyTertiary2
import enp.oneroot.marketplace.ui.theme.secondaryColor1
import enp.oneroot.marketplace.ui.theme.secondaryColor2
import org.koin.compose.koinInject

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun FarmPage(
	modifier: Modifier = Modifier,
	id: String,
	cropType: CropTypes,
	getCropById: (String, CropTypes) -> Unit,
	cropState: GetCropState<Crop>,
	callState: CreateCallState,
	createCall: (String, String) -> Unit,
	clearCallState: () -> Unit,
	analytics: Analytics = koinInject()
) {
	val context = LocalContext.current

	var crop by remember(cropState) {
		mutableStateOf(cropState.crop)
	}
	LaunchedEffect(Unit) {
        Log.d("FarmPage", "getCropById:  $id || $cropType")
		getCropById(id, cropType)
	}
	var isLoading by remember {
		mutableStateOf(true)
	}
	
	LaunchedEffect(cropState.loading) {
		isLoading = cropState.loading
	}
	
	var loadingIndicator by remember {
		mutableStateOf(false)
	}
	var serviceNumber by remember(callState) {
		mutableStateOf(callState.phoneNumber)
	}
	LaunchedEffect(callState) {
		if (callState.success) {
			serviceNumber = callState.phoneNumber
			val dialIntent = Intent(Intent.ACTION_DIAL).apply {
                data = "tel:$serviceNumber".toUri()
            }
			context.startActivity(dialIntent)
			clearCallState()
		}
	}
	val farmUi = crop?.toCropHolderUi(context)

    var selectedImage by remember { mutableIntStateOf(-1) }
    if (selectedImage >= 0) {
        Dialog(onDismissRequest = { selectedImage = -1 }) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(colorTransparent)
            ) {
                val pagerState = rememberPagerState(
                    initialPage = selectedImage,
                    pageCount = { crop?.images?.size ?: 0 },
                )
                var isZoomed by remember { mutableStateOf(false) }

                Column {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Spacer(modifier = Modifier.weight(1f))

                        Icon(
                            modifier = Modifier
                                .clickable { selectedImage = -1 },
                            imageVector = Icons.Default.Close,
                            contentDescription = "Close",
                            tint = Color.White
                        )
                    }
                    HorizontalPager(
                        state = pagerState,
                        modifier = Modifier.fillMaxSize(),
                        userScrollEnabled = !isZoomed
                    ) { page ->
                        ZoomableImage(
                            imageUrl = crop?.images?.getOrNull(page),
                            onZoomChanged = { zoomed ->
                                Log.d("PagerDebug", "ZoomableImage onZoomChanged: $zoomed") // Log here too
                                isZoomed = zoomed
                            },
                            onDismiss = { selectedImage = -1 }
                        )
                    }

                }
            }
        }
    }

	Box(
		modifier = Modifier
			.fillMaxSize()
	){
		if (isLoading) {
			CropDetailsLoading(
				modifier = modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp)
			)
		} else {
			if (farmUi != null) {
				Column(
					modifier = modifier
                        .fillMaxSize()
                        .padding(horizontal = 16.dp)
                        .verticalScroll(rememberScrollState()),
					verticalArrangement = Arrangement.spacedBy(8.dp)
				) {
					Column(
						modifier = Modifier
                            .fillMaxWidth()
                            .padding(
                                vertical = 8.dp
                            ),
						verticalArrangement = Arrangement.spacedBy(8.dp),
						 horizontalAlignment = Alignment.CenterHorizontally
					) {
						AsyncImage(
                            model = ImageRequest.Builder(LocalContext.current)
                                .data(crop?.farmer?.profileImage)
                                .build(),
                            placeholder = painterResource(R.drawable.ic_outline_me), // local drawable
                            error = painterResource(R.drawable.ic_outline_me),
                            modifier = Modifier
                                .size(100.dp)
                                .clip(CircleShape)
                                .border(2.dp, greyTertiary2, CircleShape)
                                .background(greyTertiary2),
                            contentScale = ContentScale.Fit,
                            contentDescription = ""
                        )

						Row(
							modifier = Modifier,
							horizontalArrangement = Arrangement.spacedBy(4.dp),
							verticalAlignment = Alignment.CenterVertically
						) {
							// Name of the farmer
							Text(
								text = farmUi.crop.name,
								style = MaterialTheme.typography.titleMedium,
								color = greySecondary2
							)
							if (farmUi.crop.isVerified) { // if the farmer is verified
								Icon(
									imageVector = ImageVector.vectorResource(id = R.drawable.ic_verify),
									contentDescription = "Verified Farmer",
									tint = greySecondary2
								)
							}
						}

						if (farmUi.crop.qty != null) {
							Text(
								text = farmUi.crop.qty,
								style = MaterialTheme.typography.labelLarge,
								color = greyPrimary3
							)
						}

						when (farmUi.crop.cropReportedType) {
							CropReportedType.MAYBE_READY -> {
								Tag(
									bgColor = accentColor1,
									text = stringResource(R.string.may_be_ready)
								)
							}

							CropReportedType.PAKKA_READY -> {
								Tag(
									bgColor = secondaryColor2,
									text = stringResource(R.string.pakka_ready)
								)
							}

							CropReportedType.FARMER_REPORTED -> {
								Tag(
									bgColor = farmerSaidColor,
									text = stringResource(R.string.farmer_reported)
								)
							}

							null -> {}
						}

						Row(
							modifier = Modifier
								.height(IntrinsicSize.Min),
							horizontalArrangement = Arrangement.spacedBy(4.dp),
							verticalAlignment = Alignment.CenterVertically
						) {
							Icon(
								imageVector = ImageVector.vectorResource(id = R.drawable.ic_location),
								contentDescription = "Location",
								tint = secondaryColor1
							)
							// village text
							Text(
								text = farmUi.crop.location,
								style = MaterialTheme.typography.titleMedium,
								color = greySecondary2
							)
						}
					}
					
					Row(
						horizontalArrangement = Arrangement.spacedBy(16.dp)
					) {
						CustomButton(
							text = stringResource(R.string.call),
							icon = R.drawable.ic_outline_call,
							onClick = {
								createCall(
									crop!!.farmer.farmerId,
									crop!!.cropId
								)
								val cropType = when(crop){
									is TenderCoconut -> CropTypes.TENDER_COCONUT
									is DryCoconut -> CropTypes.DRY_COCONUT
									is Turmeric -> CropTypes.TURMERIC
									is Banana -> CropTypes.BANANA
									else -> CropTypes.TENDER_COCONUT
								}
								analytics.call.trackCallSource(
									source = CallAnalytics.CallSource.FARM_PAGE,
									farmerId = crop!!.farmer.farmerId,
									cropType = cropType
								)
							},
							buttonType = ButtonType.PRIMARY,
							modifier = Modifier
								.weight(1f)
						)
					}
					
					HorizontalDivider()

					if (crop?.images?.isNotEmpty() == true && crop?.isImageVarified ?: false) {
						Text(
							text = stringResource(R.string.photos),
							lineHeight = 24.sp,
							fontSize = 16.sp,
							color = greySecondary2
						)
						LazyRow(
							modifier = Modifier
								.fillMaxWidth(),
							horizontalArrangement = Arrangement.spacedBy(2.dp)
						) {
							itemsIndexed(crop?.images ?: emptyList()) { i, image ->
								AsyncImage(
									model = ImageRequest.Builder(LocalContext.current)
										.data(image)
										.build(),
									placeholder = painterResource(R.drawable.ic_outline_me), // local drawable
									error = painterResource(R.drawable.ic_outline_me),
									modifier = Modifier
                                        .height(130.dp)
                                        .aspectRatio(0.5f)
//										.border(1.dp, secondaryColor2,)
										.clickable { selectedImage = i },
									contentScale = ContentScale.Fit,
									contentDescription = ""
								)
							}

//							crop?.images?.forEach { image ->
//								AsyncImage(
//									model = ImageRequest.Builder(LocalContext.current)
//										.data(image)
//										.build(),
//									placeholder = painterResource(R.drawable.ic_outline_me), // local drawable
//									error = painterResource(R.drawable.ic_outline_me),
//									modifier = Modifier
//										.height(130.dp)
//										.aspectRatio(1.5f)
//										.clickable { selectedImage = image },
//									contentScale = ContentScale.Fit,
//									contentDescription = ""
//								)
//							}
						}
					}

					Column {
						Text(
							text = stringResource(R.string.about_farm),
							lineHeight = 24.sp,
							fontSize = 16.sp,
							color = greySecondary2
						)
						
						when (crop) {
							is TenderCoconut -> {
								TenderCoconutDetails(tenderCoconut = crop as TenderCoconut)
							}
							
							is DryCoconut -> {
								DryCoconutDetails(dryCoconut = crop as DryCoconut)
							}
							
							is Turmeric -> {
								TurmericDetails(turmeric = crop as Turmeric)
							}
							
							is Banana -> {
								BananaDetails(banana = crop as Banana)
							}
							
							is Maize -> {
								MaizeDetails(maize = crop as Maize)
							}

							is Sunflower -> {
								SunflowerDetails(sunflower = crop as Sunflower)
							}

							else -> {}
						}
					}
					
					Column {
						if ((crop?.farmer?.knownLanguages?.isNotEmpty() == true)) {
							Text(
								text = "About farmer",
								lineHeight = 24.sp,
								fontSize = 16.sp,
								color = greySecondary2
							)
							crop?.farmer?.knownLanguages?.let {
								if (it.isEmpty()) {
									CropDetailHolder(
										cropDetail = CropDetail(
											label = crop?.farmer?.knownLanguages.toString(),
											subHeading = stringResource(R.string.no_of_coconut_trees)
										)
									)
								}
							}
						}
						if (crop?.farmer?.preferredPaymentModes?.isNotEmpty() == true) {
							crop?.farmer?.preferredPaymentModes?.let {
								if (it.isEmpty()) {
									CropDetailHolder(
										cropDetail = CropDetail(
											label = crop?.farmer?.preferredPaymentModes.toString(),
											subHeading = stringResource(R.string.preferred_payment_mode)
										)
									)
								}
							}
						}
					}
				}
			}
		}
		LoadingOverlay(loadingIndicator)
	}
}

@Composable
private fun TenderCoconutDetails(tenderCoconut: TenderCoconut){
	Column {
//		if (tenderCoconut.numberOfTrees != null) {
//			CropDetailHolder(
//				cropDetail = CropDetail(
//					label = "${tenderCoconut.numberOfTrees} " + stringResource(R.string.trees),
//					subHeading = stringResource(R.string.no_of_coconut_trees)
//				)
//			)
//		}
		
		if (!tenderCoconut.variety.isNullOrBlank()) {
			CropDetailHolder(
				cropDetail = CropDetail(
					label = tenderCoconut.variety,
					subHeading = stringResource(R.string.variety_of_tc)
				)
			)
		}
		
		if (!tenderCoconut.lastHarvestDate.isNullOrBlank()) {
			CropDetailHolder(
				cropDetail = CropDetail(
					label = tenderCoconut.lastHarvestDate,
					subHeading = stringResource(R.string.last_harvest_date)
				)
			)
		}
		
		if (tenderCoconut.nutsFromLastHarvest != null){
			CropDetailHolder(
				cropDetail = CropDetail(
					label = "${tenderCoconut.nutsFromLastHarvest} " + stringResource(R.string.nuts),
					subHeading = stringResource(R.string.nuts_from_last_harvest)
				)
			)
		}
		
		if (tenderCoconut.heightOfTree != null){
			CropDetailHolder(
				cropDetail = CropDetail(
					label = "${tenderCoconut.heightOfTree} ft",
					subHeading = stringResource(R.string.average_height_of_trees)
				)
			)
		}

		if (tenderCoconut.price != null){
			CropDetailHolder(
				cropDetail = CropDetail(
					label = "₹${tenderCoconut.price} / ${getPriceUnit(CropTypes.TENDER_COCONUT)}",
					subHeading = stringResource(R.string.expected_price)
				)
			)
		}
	}
}


@Composable
private fun DryCoconutDetails(dryCoconut: DryCoconut){
	Column {
		if (dryCoconut.numberOfTrees != null) {
			CropDetailHolder(
				cropDetail = CropDetail(
					label = "${dryCoconut.numberOfTrees} " + stringResource(R.string.trees),
					subHeading = stringResource(R.string.no_of_coconut_trees)
				)
			)
		}
		
		if (dryCoconut.variety.isNullOrBlank()) {
			CropDetailHolder(
				cropDetail = CropDetail(
					label = "${dryCoconut.variety}",
					subHeading = stringResource(R.string.variety_of_dc)
				)
			)
		}
		
		if (dryCoconut.numberOfNutsAvailable != null){
			CropDetailHolder(
				cropDetail = CropDetail(
					label = "${dryCoconut.numberOfNutsAvailable} " + stringResource(R.string.nuts),
					subHeading = stringResource(R.string.nuts_from_last_harvest)
				)
			)
		}

		if (dryCoconut.price != null){
			CropDetailHolder(
				cropDetail = CropDetail(
					label = "₹${dryCoconut.price} / ${getPriceUnit(CropTypes.DRY_COCONUT)}",
					subHeading = stringResource(R.string.expected_price)
				)
			)
		}
	}
}

@Composable
private fun TurmericDetails(turmeric: Turmeric){
	fun getQty(qty: Float): String {
		return when {
			(qty < 0.0) -> { "${qty * 100} Kg" }
			qty in 0.0..10.0 -> { "${qty * 100} Quintal" }
			qty > 10 -> { "${qty / 10} Tonne" }
			else -> { "--" }
		}
	}
	Column {
		
		if (turmeric.fingerQuantity != null) {
			CropDetailHolder(
				cropDetail = CropDetail(
					label = getQty(turmeric.fingerQuantity),
					subHeading = stringResource(R.string.fingers_quantity)
				)
			)
		}
		
		if (turmeric.bulbQuantity != null) {
			CropDetailHolder(
				cropDetail = CropDetail(
					label = getQty(turmeric.bulbQuantity),
					subHeading = stringResource(R.string.bulb_quantity)
				)
			)
		}
		
		if (!turmeric.turmericType.isNullOrBlank()) {
			CropDetailHolder(
				cropDetail = CropDetail(
					label = turmeric.turmericType,
					subHeading = stringResource(R.string.turmeric_type)
				)
			)
		}
		
		if (!turmeric.polishType.isNullOrBlank()) {
			CropDetailHolder(
				cropDetail = CropDetail(
					label = turmeric.polishType,
					subHeading = stringResource(R.string.polish_type_of_turmeric)
				)
			)
		}

		if (turmeric.price != null){
			CropDetailHolder(
				cropDetail = CropDetail(
					label = "₹${turmeric.price} / ${getPriceUnit(CropTypes.TURMERIC)}",
					subHeading = stringResource(R.string.expected_price)
				)
			)
		}
	}
}

@Composable
private fun BananaDetails(banana: Banana){
	Column {
		if (banana.numberOfTrees != null) {
			CropDetailHolder(
				cropDetail = CropDetail(
					label = "${banana.numberOfTrees} " + stringResource(R.string.plants),
					subHeading = stringResource(R.string.no_of_banana_plants)
				)
			)
		}
		
		if (!banana.variety.isNullOrBlank()) {
			CropDetailHolder(
				cropDetail = CropDetail(
					label = banana.variety,
					subHeading = stringResource(R.string.variety_of_banana)
				)
			)
		}
		
		if (!banana.cutType.isNullOrBlank()) {
			CropDetailHolder(
				cropDetail = CropDetail(
					label = banana.cutType,
					subHeading = stringResource(R.string.cut_type)
				)
			)
		}
		
		if (banana.cutCount != null){
			CropDetailHolder(
				cropDetail = CropDetail(
					label = "${banana.cutCount} " + stringResource(R.string.plants),
					subHeading = stringResource(R.string.cut_count)
				)
			)
		}
		
		if (!banana.tarShape.isNullOrBlank()){
			CropDetailHolder(
				cropDetail = CropDetail(
					label = banana.tarShape,
					subHeading = stringResource(R.string.tar_shape)
				)
			)
		}
		
		if (banana.tarWeight != null) {
			CropDetailHolder(
				cropDetail = CropDetail(
					label = "${banana.tarWeight} Kg",
					subHeading = stringResource(R.string.tar_weight)
				)
			)
		}

		if (banana.price != null){
			CropDetailHolder(
				cropDetail = CropDetail(
					label = "₹${banana.price} / ${getPriceUnit(CropTypes.BANANA)}",
					subHeading = stringResource(R.string.expected_price)
				)
			)
		}
	}
}

@Composable
private fun MaizeDetails(maize: Maize){
	Column {
		if (!maize.variety.isNullOrBlank()) {
			CropDetailHolder(
				cropDetail = CropDetail(
					label = maize.variety,
					subHeading = stringResource(R.string.variety_of_maize)
				)
			)
		}

		if (maize.willYouDryIt != null) {
			CropDetailHolder(
				cropDetail = CropDetail(
					label = if (maize.willYouDryIt) stringResource(R.string.yes) else stringResource(R.string.no),
					subHeading = stringResource(R.string.will_he_dry_it_and_give)
				)
			)
		}

		if (maize.price != null){
			CropDetailHolder(
				cropDetail = CropDetail(
					label = "₹${maize.price} / ${getPriceUnit(CropTypes.MAIZE)}",
					subHeading = stringResource(R.string.expected_price)
				)
			)
		}

        if (maize.moisturePercent != null) {
            CropDetailHolder(
                cropDetail = CropDetail(
                    label = "${maize.moisturePercent}%",
                    subHeading = stringResource(R.string.moisture_label)
                )
            )
        }
	}
}

@Composable
private fun SunflowerDetails(sunflower: Sunflower){
	Column {
		if (!sunflower.variety.isNullOrBlank()) {
			CropDetailHolder(
				cropDetail = CropDetail(
					label = sunflower.variety,
					subHeading = stringResource(R.string.variety_of_sunflower)
				)
			)
		}

		if (sunflower.price != null){
			CropDetailHolder(
				cropDetail = CropDetail(
					label = "₹${sunflower.price} / ${getPriceUnit(CropTypes.SUNFLOWER)}",
					subHeading = stringResource(R.string.expected_price)
				)
			)
		}
	}
}

@Preview
@Composable
fun FarmPagePreview() {
	FarmPage(
		id = "",
		cropType = CropTypes.TENDER_COCONUT,
		getCropById = {a,b -> },
		cropState = GetCropState(),
		modifier = Modifier,
		callState = CreateCallState(),
		createCall = { a, b -> },
		clearCallState = {  },
	)
}