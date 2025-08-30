package enp.oneroot.marketplace.home.presentation.components

import androidx.compose.foundation.Image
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
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
import coil3.compose.AsyncImage
import coil3.request.ImageRequest
import enp.oneroot.marketplace.R
import enp.oneroot.marketplace.core.domain.modal.UserPlan
import enp.oneroot.marketplace.core.presentation.components.CropOverview
import enp.oneroot.marketplace.core.presentation.components.Tag
import enp.oneroot.marketplace.core.presentation.modal.CropOverviewUi
import enp.oneroot.marketplace.home.domain.modal.CropReportedType
import enp.oneroot.marketplace.home.presentation.modals.CropOptHolderUi
import enp.oneroot.marketplace.ui.theme.accentColor1
import enp.oneroot.marketplace.ui.theme.accentColor2
import enp.oneroot.marketplace.ui.theme.farmerSaidColor
import enp.oneroot.marketplace.ui.theme.greyPrimary2
import enp.oneroot.marketplace.ui.theme.greySecondary2
import enp.oneroot.marketplace.ui.theme.primaryColor1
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
	onClick: (String) -> Unit,
	createCall: (String, String) -> Unit,
	userPlan: UserPlan = UserPlan.FREE,
) {
	val isLocked = (userPlan == UserPlan.PREMIUM && cropOptHolderUi.crop.isPremium ?: false)
	Column(
		modifier = Modifier
			.fillMaxWidth(),
		verticalArrangement = Arrangement.spacedBy(4.dp)
	) {
		Row(
			modifier = Modifier
				.fillMaxWidth()
				.height(IntrinsicSize.Min),
			horizontalArrangement = Arrangement.SpaceBetween,
			verticalAlignment = Alignment.CenterVertically
		) {
			if (cropOptHolderUi.crop.isNew) {
				Image(
					painter = painterResource(R.drawable.tag_new),
					contentDescription = "New",
					contentScale = ContentScale.Fit,
					modifier = Modifier
						.padding(8.dp)
				)
			}

			Spacer(modifier = Modifier.weight(1f))
			
			if (cropOptHolderUi.crop.price != null) {
				Text(
					text = "₹ ${cropOptHolderUi.crop.price}",
					style = MaterialTheme.typography.bodySmall,
					color = greyPrimary2,
					modifier = Modifier
						.clip(RoundedCornerShape(20f))
						.background(secondaryColor2Trans2)
						.padding(4.dp)
				)
			}
		}
		Column(
			modifier = modifier
				.clip(RoundedCornerShape(20f))
				.background(primaryColor1)
				.clickable {
					onClick(cropOptHolderUi.crop.cropId)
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
				when (cropOptHolderUi.crop.cropReportedType) {
					CropReportedType.MAYBE_READY -> {
						Tag(
							bgColor = accentColor1,
							text = stringResource(R.string.may_be_ready)
						)
					}

					CropReportedType.PAKKA_READY -> {
						Tag(
							bgColor = accentColor2,
							text = stringResource(R.string.pakka_ready)
						)
					}

					CropReportedType.FARMER_SAID -> {
						Tag(
							bgColor = farmerSaidColor,
							text = stringResource(R.string.ready_now)
						)
					}

					null -> {}
				}

				Spacer(modifier = Modifier.weight(1f))

				if (cropOptHolderUi.crop.isPremium != null) {
					if (isLocked) {
						Image(
							painter = painterResource(R.drawable.ic_locked),
							contentDescription = "Locked",
							contentScale = ContentScale.Fit,
							modifier = Modifier
								.padding(8.dp)
								.size(20.dp)
						)
					}else {
						Image(
							painter = painterResource(R.drawable.ic_unlocked),
							contentDescription = "Locked",
							contentScale = ContentScale.Fit,
							modifier = Modifier
								.size(20.dp)
						)
					}
				}
			}

			Row(
				modifier = Modifier
					.fillMaxWidth()
					.height(IntrinsicSize.Min),
				horizontalArrangement = Arrangement.spacedBy(8.dp),
				verticalAlignment = Alignment.CenterVertically
			) {

//				if (cropOptHolderUi.crop.image != null) {
					Box(
						modifier = Modifier
							.weight(0.4f)
							.aspectRatio(0.8f)
					) {
						AsyncImage(
							model = ImageRequest.Builder(LocalContext.current)
								.data(cropOptHolderUi.crop.image)
								.build(),
							contentDescription = null,
							placeholder = painterResource(R.drawable.ic_no_crop), // local drawable
							error = painterResource(R.drawable.ic_no_crop), // optional error image
							contentScale = ContentScale.Crop,
							modifier = modifier
								.align(Alignment.Center)
								.fillMaxHeight()
						)

						// distance text
						Text(
							text = cropOptHolderUi.crop.distance,
							style = MaterialTheme.typography.titleMedium,
							color = greySecondary2,
							overflow = TextOverflow.Ellipsis,
							maxLines = 1,
							modifier = Modifier
								.fillMaxWidth()
								.align(Alignment.BottomEnd)
								.background(accentColor1)
								.padding(2.dp)
						)
					}
//				}

				// basic info of the crop
				CropOverview(
					modifier = Modifier
						.weight(1f)
						.fillMaxHeight(),
					cropOverviewUi = cropOptHolderUi.crop
				)

				Column(
					modifier = Modifier
						.fillMaxHeight(),
					verticalArrangement = Arrangement.Center,
					horizontalAlignment = Alignment.End
				) {
					// call button
					IconButton(
						modifier = Modifier
							.clip(CircleShape)
							.background(secondaryColor2Trans1),
						onClick = {
							createCall(
								cropOptHolderUi.farmerId,
								cropOptHolderUi.crop.cropId
							)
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
                price = "30-35",
                image = "TODO()",
            ),
            farmerId = "TODO()"
        ),
        onClick = {  },
        createCall = { a, b -> },
    )
}