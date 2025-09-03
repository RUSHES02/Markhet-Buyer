package enp.oneroot.marketplace.marketPrices.presentation.components

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import enp.oneroot.marketplace.core.domain.CropTypes
import enp.oneroot.marketplace.marketPrices.presentation.modals.MarketPriceUi
import enp.oneroot.marketplace.marketPrices.presentation.modals.MarketUi
import enp.oneroot.marketplace.ui.theme.greyPrimary1
import enp.oneroot.marketplace.ui.theme.greyPrimary3
import enp.oneroot.marketplace.ui.theme.greySecondary2
import enp.oneroot.marketplace.ui.theme.infoColor
import enp.oneroot.marketplace.ui.theme.primaryColor1

@Composable
fun MarketHolder(
	modifier: Modifier = Modifier,
	marketUi: MarketUi,
	cropType: CropTypes
) {
	Log.d("MarketPriceRHolder", "prices: $marketUi")
	Column (
		modifier = modifier
			.clip(RoundedCornerShape(20f))
			.background(primaryColor1)
			.padding(
				horizontal = 16.dp,
				vertical = 8.dp
			),
		verticalArrangement = Arrangement.spacedBy(4.dp),
	){
		Row {
			Spacer(modifier = Modifier.weight(1f))
			
			Text(
				modifier = Modifier
					.clip(RoundedCornerShape(50f))
					.background(infoColor)
					.padding(8.dp),
				text = marketUi.lastUpdated,
				color = greyPrimary3,
				style = MaterialTheme.typography.bodyLarge
			)
		}
		
		Row {
			Text(
				text = marketUi.name,
				color = greyPrimary3,
				style = MaterialTheme.typography.labelMedium
			)
		}
		
		marketUi.marketPrices.forEach {
			if (it.cropType == cropType) {
				MarketPriceHolder(
					modifier = Modifier
						.fillMaxWidth(),
					marketPriceUi = it
				)
			}
		}
	}
}

@Composable
private fun MarketPriceHolder(
	modifier: Modifier = Modifier,
	marketPriceUi: MarketPriceUi
){
	Log.d("MarketPriceRow", "prices: $marketPriceUi")
	Row(
		modifier = modifier,
		horizontalArrangement = Arrangement.SpaceBetween
	) {
		Text(
			text = marketPriceUi.cropVariety,
			color = greySecondary2,
			style = MaterialTheme.typography.labelMedium
		)
		
		Text(
			text = marketPriceUi.price,
			color = greyPrimary1,
			style = MaterialTheme.typography.labelMedium
		)
	}
}

@Preview
@Composable
private fun MarketHolderPreview(){
	MarketHolder(
		marketUi = MarketUi(
			marketId = "TODO()",
			name = "Markhet",
			lastUpdated = "Updated 2 days ago",
			marketPrices = listOf(
				MarketPriceUi(
					cropVariety = "Var1",
					price = "26 / nut",
					marketPriceId = "TODO()",
					cropType = CropTypes.TENDER_COCONUT
				),
				MarketPriceUi(
					cropVariety = "Var1",
					price = "26 / nut",
					marketPriceId = "TODO()",
					cropType = CropTypes.TENDER_COCONUT
				),
				MarketPriceUi(
					cropVariety = "Var1",
					price = "26 / nut",
					marketPriceId = "TODO()",
					cropType = CropTypes.TENDER_COCONUT
				)
			)
		),
		cropType = CropTypes.TENDER_COCONUT,
	)
}