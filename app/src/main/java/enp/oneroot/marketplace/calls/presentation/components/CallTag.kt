package enp.oneroot.marketplace.calls.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.unit.dp
import enp.oneroot.marketplace.R
import enp.oneroot.marketplace.calls.domain.modal.CallType
import enp.oneroot.marketplace.ui.theme.dangerColor
import enp.oneroot.marketplace.ui.theme.greySecondary1
import enp.oneroot.marketplace.ui.theme.secondaryColor1

@Composable
fun CallTag(
	callType: CallType,
) {
	val text = when(callType){
		CallType.MISSED -> stringResource(R.string.missed)
		CallType.DIALED -> stringResource(R.string.outgoing)
		CallType.RECEIVED -> stringResource(R.string.incoming)
	}
	val icon = when(callType){
		CallType.MISSED -> R.drawable.ic_missed
		CallType.DIALED -> R.drawable.ic_outgoing
		CallType.RECEIVED -> R.drawable.ic_incoming
	}
	val color = when(callType){
		CallType.MISSED -> dangerColor
		CallType.DIALED -> secondaryColor1
		CallType.RECEIVED -> greySecondary1
	}
	
	Row(
		verticalAlignment = Alignment.CenterVertically,
		horizontalArrangement = Arrangement.spacedBy(4.dp)
	) {
		Icon(
			modifier = Modifier
				.size(12.dp),
			imageVector = ImageVector.vectorResource(icon),
			contentDescription = "",
			tint = color
		)
		Text(
			text = text,
			color = color,
			style = MaterialTheme.typography.bodySmall
		)
	}
}