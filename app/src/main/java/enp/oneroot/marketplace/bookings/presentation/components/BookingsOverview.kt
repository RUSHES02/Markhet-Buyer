package enp.oneroot.marketplace.bookings.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import enp.oneroot.marketplace.R
import enp.oneroot.marketplace.bookings.presentation.modals.BookingUi
import enp.oneroot.marketplace.core.domain.CropTypes
import enp.oneroot.marketplace.core.presentation.components.CropOverview
import enp.oneroot.marketplace.core.presentation.components.Tag
import enp.oneroot.marketplace.core.presentation.modal.CropOverviewUi
import enp.oneroot.marketplace.ui.theme.greySecondary2

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun BookingsOverview(
	modifier: Modifier = Modifier,
	bookingUi : BookingUi
) {
	
	Column (
		modifier = modifier,
		verticalArrangement = Arrangement.spacedBy(8.dp)
	){
		FlowRow (
			modifier = Modifier
				.fillMaxWidth(),
			verticalArrangement = Arrangement.spacedBy(4.dp),
			horizontalArrangement = Arrangement.spacedBy(4.dp)
		) {
			Text(
				text = stringResource(R.string.booking_for),
				style = MaterialTheme.typography.bodySmall,
				color = greySecondary2
			)
			
			Row (
				horizontalArrangement = Arrangement.spacedBy(8.dp)
			) {
				Tag(
					text = bookingUi.reservationDate
				)
				
				Tag(
 					text = bookingUi.price
				)
			}
		}
		
		bookingUi.crop.let { crop ->
			CropOverview(
				modifier = Modifier
					.weight(1f),
				cropOverviewUi = crop ?: CropOverviewUi(
					name = "",
					qty = "",
					cropId = "",
					cropType = CropTypes.TENDER_COCONUT
				)
			)
		}
		
	}
}

@Preview
@Composable
private fun BookingsHolderPreview() {
	BookingsOverview(
		modifier = TODO(),
		bookingUi = TODO()
	)
}