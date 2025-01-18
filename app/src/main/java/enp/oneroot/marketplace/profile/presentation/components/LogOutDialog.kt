package enp.oneroot.marketplace.profile.presentation.components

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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import enp.oneroot.marketplace.R
import enp.oneroot.marketplace.core.presentation.components.ButtonType
import enp.oneroot.marketplace.core.presentation.components.CustomButton
import enp.oneroot.marketplace.ui.theme.greyPrimary1
import enp.oneroot.marketplace.ui.theme.greyPrimary3
import enp.oneroot.marketplace.ui.theme.greySecondary4
import enp.oneroot.marketplace.ui.theme.surfaceColor

@Composable
fun LogOutDialog(
	onDismiss: () -> Unit,
	logout: () -> Unit,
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
		) {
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
			
			Row(
				modifier = Modifier
					.fillMaxWidth()
			) {
				Text(
					text = stringResource(R.string.logout_heading),
					color = greyPrimary1,
					style = MaterialTheme.typography.headlineMedium
				)
			}
			
			Row(
				modifier = Modifier
					.fillMaxWidth()
			) {
				Text(
					text = stringResource(R.string.logout_subheading),
					color = greySecondary4,
					style = MaterialTheme.typography.headlineSmall
				)
				
			}
			
			Row(
				horizontalArrangement = Arrangement.spacedBy(16.dp)
			) {
				CustomButton(
					text = stringResource(R.string.logout),
					onClick = {
						logout()
					},
					buttonType = ButtonType.SECONDARY,
					modifier = Modifier
						.weight(1f)
				)
				
				CustomButton(
					text = stringResource(R.string.cancel),
					onClick = {
						onDismiss()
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
private fun LogOutDialogPreview() {
	LogOutDialog(
		onDismiss = {},
		logout = {},
	)
}