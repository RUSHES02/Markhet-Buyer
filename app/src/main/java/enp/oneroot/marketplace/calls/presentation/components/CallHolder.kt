package enp.oneroot.marketplace.calls.presentation.components

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import enp.oneroot.marketplace.R
import enp.oneroot.marketplace.authentication.presentation.components.CropTile
import enp.oneroot.marketplace.calls.domain.modal.CallType
import enp.oneroot.marketplace.calls.presentation.modals.CallHolderUi
import enp.oneroot.marketplace.core.domain.CropTypes
import enp.oneroot.marketplace.core.presentation.components.CircularCropTile
import enp.oneroot.marketplace.ui.theme.dangerColor
import enp.oneroot.marketplace.ui.theme.greyPrimary3
import enp.oneroot.marketplace.ui.theme.greySecondary2
import enp.oneroot.marketplace.ui.theme.greySecondary4
import enp.oneroot.marketplace.ui.theme.secondaryColor1
import enp.oneroot.marketplace.ui.theme.secondaryColor2Trans1
import enp.oneroot.marketplace.ui.theme.secondaryColor2Trans2

@Composable
fun CallHolder(
	modifier: Modifier = Modifier,
	callHolderUi: CallHolderUi,
	createCall: (String, CropTypes, String) -> Unit,
) {
	val nameTextColor = if (callHolderUi.callType == CallType.MISSED) dangerColor else greyPrimary3
	
	Row(
		modifier = modifier
			.height(IntrinsicSize.Min),
		verticalAlignment = Alignment.CenterVertically,
		horizontalArrangement = Arrangement.spacedBy(4.dp)
	) {
		Log.d("Call, Holder", "CallHolder: ${callHolderUi.cropType}")
		CircularCropTile(
            onClick = {  },
            selected = true,
            cropType = callHolderUi.cropType
        )
		
		Column(
			modifier = Modifier
				.weight(1f),
			verticalArrangement = Arrangement.spacedBy(4.dp)
		){
			Row(
				modifier = Modifier
					.height(IntrinsicSize.Min),
				horizontalArrangement = Arrangement.spacedBy(4.dp),
				verticalAlignment = Alignment.CenterVertically
			) {
				Text(
					text = callHolderUi.name,
					style = MaterialTheme.typography.labelMedium,
					color = nameTextColor
				)
				if (callHolderUi.qty.isNotEmpty()) {
					VerticalDivider(
						thickness = 2.dp,
						color = nameTextColor,
					)
					Text(
						text = callHolderUi.qty,
						style = MaterialTheme.typography.titleMedium,
						color = nameTextColor
					)
				}
			}
			
			Row(
				modifier = Modifier
					.height(IntrinsicSize.Min),
				horizontalArrangement = Arrangement.spacedBy(4.dp),
				verticalAlignment = Alignment.CenterVertically
			) {
				Text(
					text = callHolderUi.village,
					style = MaterialTheme.typography.titleMedium,
					color = greySecondary2
				)
//
//				Box(
//					modifier = Modifier
//						.padding(horizontal = 2.dp)
//						.size(3.dp)
//						.background(color = greySecondary2, shape = CircleShape)
//				)
				
//				Text(
//					text = callHolderUi.distance,
//					style = MaterialTheme.typography.titleMedium,
//					color = greySecondary2
//				)
			}
			
			Row(
				modifier = Modifier
					.height(IntrinsicSize.Min),
				horizontalArrangement = Arrangement.spacedBy(4.dp),
				verticalAlignment = Alignment.CenterVertically
			) {
				CallTag(
					callType = callHolderUi.callType,
				)
				
				Text(
					text = callHolderUi.timeStamp,
					style = MaterialTheme.typography.bodySmall,
					color = greySecondary4
				)
			}
		}
		
		Column (
			modifier = Modifier
				.fillMaxHeight(),
			verticalArrangement = Arrangement.Center,
			horizontalAlignment = Alignment.CenterHorizontally
		){
			IconButton(
				modifier = Modifier
					.clip(CircleShape)
					.background(secondaryColor2Trans1),
				onClick = {
					createCall(
						callHolderUi.farmerId,
						callHolderUi.cropType,
						callHolderUi.cropId
					)
				}
			) {
				Icon(
					imageVector = ImageVector.vectorResource(id = R.drawable.ic_call),
					contentDescription = "Call",
					tint = secondaryColor1
				)
			}
			
			callHolderUi.duration?.let {
				Text(
					text = it,
					style = MaterialTheme.typography.bodyLarge,
					color = greySecondary4
				)
			}
		}
	}
}

@Preview
@Composable
private fun CallHolderPreview() {
	CallHolder(
		callHolderUi = CallHolderUi(
			name = "Abhijaan",
			qty = "500 Trees",
			village = "Village",
			distance = "26 km",
			callType = CallType.MISSED,
			timeStamp = "55:55:55",
			cropId = "TODO()",
			cropType = CropTypes.DRY_COCONUT,
			farmerId = "TODO()",
			date = null
		),
		createCall = {b, c, d -> },
	)
}