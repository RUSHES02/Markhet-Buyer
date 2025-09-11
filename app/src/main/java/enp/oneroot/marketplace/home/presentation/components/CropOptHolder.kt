package enp.oneroot.marketplace.home.presentation.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.FlowRowOverflow
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import coil3.request.ImageRequest
import enp.oneroot.marketplace.R
import enp.oneroot.marketplace.core.domain.CropTypes
import enp.oneroot.marketplace.core.domain.modal.UserPlan
import enp.oneroot.marketplace.core.presentation.components.Tag
import enp.oneroot.marketplace.core.presentation.modal.CropOverviewUi
import enp.oneroot.marketplace.core.presentation.utils.getPriceUnit
import enp.oneroot.marketplace.home.domain.modal.CropReportedType
import enp.oneroot.marketplace.home.presentation.modals.CropOptHolderUi
import enp.oneroot.marketplace.ui.theme.accentColor1
import enp.oneroot.marketplace.ui.theme.accentColor2
import enp.oneroot.marketplace.ui.theme.farmerSaidColor
import enp.oneroot.marketplace.ui.theme.greyPrimary2
import enp.oneroot.marketplace.ui.theme.greyPrimary3
import enp.oneroot.marketplace.ui.theme.greySecondary2
import enp.oneroot.marketplace.ui.theme.greySecondary4
import enp.oneroot.marketplace.ui.theme.primaryColor1
import enp.oneroot.marketplace.ui.theme.primaryColor3
import enp.oneroot.marketplace.ui.theme.secondaryColor1
import enp.oneroot.marketplace.ui.theme.secondaryColor2
import enp.oneroot.marketplace.ui.theme.secondaryColor2Trans1
import enp.oneroot.marketplace.ui.theme.secondaryColor2Trans2

/**
 * A composable function that displays a card-like holder of the crop information.
 *
 * This function renders a visually appealing card containing information about a specific crop
 * and its optimization status, such as whether it's ready for harvest, in distress, etc.
 * It also provides an action button to initiate a call related to the farm. This is used in the home
 * tab to display the list of crops with basic info so the buyer can make a choice to proceed further.
 *
 * @param modifier Modifier to be applied to the container.
 * @param cropOptHolderUi Data class holding the information to be displayed about the farm optimization.
 * It includes details about the crop, its status,
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun CropOptHolder(
	modifier: Modifier = Modifier,
	cropOptHolderUi: CropOptHolderUi,
	onClick: (String, CropTypes) -> Unit,
	createCall: (String, String) -> Unit,
	userPlan: UserPlan = UserPlan.FREE,
) {
	val isLocked = (userPlan == UserPlan.FREE && (cropOptHolderUi.crop.isPremium ?: false))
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

	val unitMap = mapOf(
		CropTypes.TENDER_COCONUT to "nut",
		CropTypes.DRY_COCONUT to "kg",
		CropTypes.TURMERIC to "kg",
		CropTypes.BANANA to "kg",
		CropTypes.MAIZE to "quintal",
		CropTypes.SUNFLOWER to "quintal",
		CropTypes.OTHER to "kg",
	)

	val cropOverviewUi = cropOptHolderUi.crop
	Column(
		modifier = Modifier
			.fillMaxWidth(),
		verticalArrangement = Arrangement.spacedBy(4.dp)
	) {
		Column(
			modifier = modifier
				.clip(RoundedCornerShape(20f))
				.background(primaryColor3)
				.clickable {
					if (isLocked) {
						proPlanDialog = true
					} else {
						onClick(cropOverviewUi.cropId, cropOverviewUi.cropType)
					}
				}
				.border(
					width = 1.dp,
					color = secondaryColor2,
					shape = RoundedCornerShape(20f)
				)
				.padding(
					horizontal = 16.dp,
					vertical = 8.dp
				),
			verticalArrangement = Arrangement.spacedBy(4.dp)
		) {
			Row(
				horizontalArrangement = Arrangement.SpaceBetween,
				verticalAlignment = Alignment.CenterVertically,
				modifier = Modifier
					.height(IntrinsicSize.Min)
			) {
				when (cropOverviewUi.cropReportedType) {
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

				Spacer(modifier = Modifier.weight(1f))

				if (cropOverviewUi.isNew) {
					Image(
						painter = painterResource(R.drawable.tag_new),
						contentDescription = "New",
						contentScale = ContentScale.Fit,
						modifier = Modifier
							.padding(2.dp)
							.size(40.dp)
					)
				}
			}

			Row(
				modifier = Modifier
					.fillMaxWidth()
					.height(IntrinsicSize.Min),
				horizontalArrangement = Arrangement.spacedBy(8.dp),
				verticalAlignment = Alignment.CenterVertically
			) {

				// basic info of the crop
				Column (
					modifier = Modifier
						.weight(1f),
					verticalArrangement = Arrangement.spacedBy(4.dp)
				){
					if (cropOverviewUi.qty != null) {
						Text(
							text = cropOverviewUi.qty,
							style = MaterialTheme.typography.labelLarge.copy(fontSize = 24.sp),
							color = greyPrimary3,
							lineHeight = 24.sp,
							overflow = TextOverflow.Ellipsis,
							maxLines = 1
						)
					}

					FlowRow  (
						modifier = Modifier
							.height(IntrinsicSize.Min),
						horizontalArrangement = Arrangement.spacedBy(4.dp),
						verticalArrangement = Arrangement.spacedBy(4.dp),
						overflow = FlowRowOverflow.Clip
					) {
						// if the sub-heading is not empty display the list. The content varies with crop type
						cropOverviewUi.subHeading.forEachIndexed { i, subHeading ->
							Row(
								modifier = Modifier
									.height(IntrinsicSize.Min),
								verticalAlignment = Alignment.CenterVertically,
								horizontalArrangement = Arrangement.spacedBy(4.dp)
							) {
								Text(
									text = subHeading,
									style = MaterialTheme.typography.titleMedium,
									color = greyPrimary3
								)
								// display the divider after each sub-heading except the last one
								if (i != cropOverviewUi.subHeading.lastIndex) {
									VerticalDivider(
										thickness = 2.dp,
										color = greyPrimary3,
									)
								}
							}
						}
					}

					Row(
						horizontalArrangement = Arrangement.spacedBy(4.dp),
						verticalAlignment = Alignment.CenterVertically
					) {
						cropOverviewUi.images.forEach { image ->
							AsyncImage(
								model = ImageRequest.Builder(LocalContext.current)
									.data(image)
									.build(),
								contentDescription = null,
								placeholder = painterResource(R.drawable.ic_no_crop), // local drawable
								error = painterResource(R.drawable.ic_no_crop), // optional error image
								contentScale = ContentScale.Crop,
								modifier = Modifier
									.height(40.dp)
									.aspectRatio(1f)
							)
						}
					}

					if (cropOptHolderUi.crop.price != null) {
						Row(
							horizontalArrangement = Arrangement.spacedBy(4.dp),
							verticalAlignment = Alignment.CenterVertically
						) {
							Text(
								text = stringResource(R.string.expected_price),
								style = MaterialTheme.typography.labelSmall,
								color = greySecondary4
							)

							Text(
								text = "₹",
								style = MaterialTheme.typography.labelMedium,
								color = greyPrimary3
							)

							Text(
								text = cropOptHolderUi.crop.price.toString(),
								style = MaterialTheme.typography.bodySmall,
								color = greyPrimary2,
								modifier = Modifier
									.clip(RoundedCornerShape(20f))
									.background(secondaryColor2Trans2)
									.padding(4.dp)
							)

							Text(
								text = "/",
								style = MaterialTheme.typography.labelMedium,
								color = greyPrimary3
							)

							Text(
								text = getPriceUnit(cropOptHolderUi.crop.cropType),
								style = MaterialTheme.typography.bodySmall,
								color = greyPrimary2,
								modifier = Modifier
									.clip(RoundedCornerShape(20f))
									.background(secondaryColor2Trans2)
									.padding(4.dp)
							)
						}
					}
				}

				Column(
					modifier = Modifier
						.fillMaxHeight(),
					verticalArrangement = Arrangement.Top,
					horizontalAlignment = Alignment.CenterHorizontally
				) {
					Box(
						modifier = Modifier
							.wrapContentSize()
							.clip(CircleShape)
							.background(primaryColor1)
							.padding(4.dp)
					){
						Image(
							painter = if (isLocked) { painterResource(R.drawable.ic_locked) } else { painterResource(R.drawable.ic_unlocked) },
							contentDescription = "Locked",
							contentScale = ContentScale.Fit,
							modifier = Modifier
								.size(20.dp)
						)
					}
				}
			}

			HorizontalDivider(
				thickness = 1.dp,
				color = secondaryColor2Trans2
			)

			Row (
				modifier = Modifier
					.fillMaxWidth()
					.height(IntrinsicSize.Min),
				horizontalArrangement = Arrangement.SpaceBetween,
				verticalAlignment = Alignment.CenterVertically
			) {
				Column(
					modifier = Modifier
						.weight(1f),
					verticalArrangement = Arrangement.spacedBy(4.dp)
				) {
					Row(
						modifier = Modifier,
						horizontalArrangement = Arrangement.spacedBy(4.dp),
						verticalAlignment = Alignment.CenterVertically
					) {
						// Name of the farmer
						Text(
							text = cropOverviewUi.name,
							style = MaterialTheme.typography.titleMedium,
							color = greyPrimary2
						)
						if (cropOverviewUi.isVerified) { // if the farmer is verified
							Icon(
								imageVector = ImageVector.vectorResource(id = R.drawable.ic_verify),
								contentDescription = "Verified Farmer",
								tint = secondaryColor1
							)
						}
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
							text = cropOverviewUi.location,
							style = MaterialTheme.typography.titleMedium,
							color = greySecondary2,
							overflow = TextOverflow.Ellipsis,
							maxLines = 1
						)
					}
					Text(
						text = "${cropOptHolderUi.crop.distance} ${stringResource(R.string.km_away)}",
						style = MaterialTheme.typography.labelSmall,
						color = greyPrimary2,
						overflow = TextOverflow.Ellipsis,
						maxLines = 1,
						modifier = Modifier
							.fillMaxWidth()
					)
				}

				Column(
					modifier = Modifier
						.fillMaxHeight(),
					horizontalAlignment = Alignment.End,
					verticalArrangement = Arrangement.Center
				) {
					// call button
					IconButton(
						modifier = Modifier
							.clip(CircleShape)
							.background(secondaryColor2Trans1),
						onClick = {
							if (!isLocked) {
								createCall(
									cropOptHolderUi.farmerId,
									cropOptHolderUi.crop.cropId
								)
							} else {
								proPlanDialog = true
							}
						}
					) {
						Icon(
							imageVector = ImageVector.vectorResource(id = R.drawable.ic_call),
							contentDescription = "Call",
							tint = secondaryColor1
						)
					}
				}
			}
		}
	}
}

@Preview
@Composable
private fun FarmOptHolderPreview() {
	CropOptHolder(
        cropOptHolderUi = CropOptHolderUi(
            crop = CropOverviewUi(
                name = "Abhijaan",
                qty = "5000 Nuts",
                subHeading = listOf(
                    "Info1",
                    "Info2",
                    "Info3",
                ),
                cropId = "",
                distance = "0.3",
                location = "Allahabad",
                info = listOf(
                    "Info1",
                    "Info2",
                    "Info3"
                ),
                isVerified = true,
                isNew = true,
                isPremium = true,
                cropReportedType = CropReportedType.MAYBE_READY,
                price = 30,
                images = listOf(
					"https://www.google.com/",
					"https://www.google.com/",
					"https://www.google.com/",
				),
				cropType = CropTypes.TENDER_COCONUT
            ),
            farmerId = "TODO()"
        ),
        onClick = {a, b ->  },
        createCall = { a, b -> },
    )
}

//Box(
//modifier = Modifier
//.weight(0.4f)
//.aspectRatio(0.8f)
//) {
//	AsyncImage(
//		model = ImageRequest.Builder(LocalContext.current)
//			.data(cropOptHolderUi.crop.image)
//			.build(),
//		contentDescription = null,
//		placeholder = painterResource(R.drawable.ic_no_crop), // local drawable
//		error = painterResource(R.drawable.ic_no_crop), // optional error image
//		contentScale = ContentScale.Crop,
//		modifier = modifier
//			.align(Alignment.Center)
//			.fillMaxHeight()
//	)
//
//	// distance text
//	Text(
//		text = cropOptHolderUi.crop.distance,
//		style = MaterialTheme.typography.titleMedium,
//		color = greySecondary2,
//		overflow = TextOverflow.Ellipsis,
//		maxLines = 1,
//		modifier = Modifier
//			.fillMaxWidth()
//			.align(Alignment.BottomEnd)
//			.background(accentColor1)
//			.padding(2.dp)
//	)
//}

//
//Row(
//modifier = Modifier
//.fillMaxWidth()
//.height(IntrinsicSize.Min),
//horizontalArrangement = Arrangement.SpaceBetween,
//verticalAlignment = Alignment.CenterVertically
//) {
//
//
//	Spacer(modifier = Modifier.weight(1f))
//
//	if (cropOptHolderUi.crop.price != null) {
//		Text(
//			text = "₹ ${cropOptHolderUi.crop.price}",
//			style = MaterialTheme.typography.bodySmall,
//			color = greyPrimary2,
//			modifier = Modifier
//				.clip(RoundedCornerShape(20f))
//				.background(secondaryColor2Trans2)
//				.padding(4.dp)
//		)
//	}
//}