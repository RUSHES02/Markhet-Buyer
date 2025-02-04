package enp.oneroot.marketplace.home.presentation.components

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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import enp.oneroot.marketplace.core.presentation.components.ButtonType
import enp.oneroot.marketplace.core.presentation.components.CustomButton
import enp.oneroot.marketplace.ui.theme.greyPrimary3
import enp.oneroot.marketplace.ui.theme.secondaryColor1
import enp.oneroot.marketplace.ui.theme.surfaceColor
import enp.oneroot.marketplace.R

@Composable
fun LocationAlterDialog(
	onDismiss: () -> Unit
) {
	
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
		){
			Row {
				Spacer(modifier = Modifier.weight(1f))
				
				Icon(
					modifier = Modifier
						.size(24.dp)
						.clickable {
							onDismiss()
						},
					imageVector = Icons.Default.Close,
					contentDescription = "Close",
					tint = greyPrimary3
				)
			}
			
			Icon(
				modifier = Modifier
					.size(50.dp),
				imageVector = ImageVector.vectorResource(R.drawable.ic_location_alert),
				contentDescription = "Success",
				tint = secondaryColor1
			)
			Text(
				text = stringResource(R.string.location_is_turned_off_please_turn_on_your_location),
				style = MaterialTheme.typography.bodyMedium,
				textAlign = TextAlign.Center,
				color = greyPrimary3
			)
			
			CustomButton(
				text = stringResource(R.string.turn_on),
				modifier = Modifier
					.fillMaxWidth(),
				onClick = {  },
			)
			
			CustomButton(
				text = stringResource(R.string.cancel),
				modifier = Modifier
					.fillMaxWidth(),
				onClick = {
				
				},
				buttonType = ButtonType.SECONDARY
			)
		}
	}
}