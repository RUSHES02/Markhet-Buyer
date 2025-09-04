package enp.oneroot.marketplace.marketPrices.presentation.mapper

import android.content.Context
import enp.oneroot.marketplace.R
import enp.oneroot.marketplace.core.domain.CropTypes
import enp.oneroot.marketplace.core.presentation.utils.DateCalculator
import enp.oneroot.marketplace.marketPrices.domain.modals.Market
import enp.oneroot.marketplace.marketPrices.domain.modals.MarketPrice
import enp.oneroot.marketplace.marketPrices.presentation.modals.MarketPriceUi
import enp.oneroot.marketplace.marketPrices.presentation.modals.MarketUi

fun Market.toMarketUi(context: Context): MarketUi {
	
	fun setLastUpdated(context: Context): String {
		return if(marketPrices.isEmpty()) {
			""
		}else {
			val days = DateCalculator.daysBefore(marketPrices.sortedByDescending { it.updatedAt }[0].updatedAt)
			context.getString(R.string.updated_days_ago, days)
		}
	}
	
	return MarketUi(
		marketId = id,
		name = name,
		lastUpdated = setLastUpdated(context),
		marketPrices = marketPrices.map { it.toMarketPriceUi() },
	)
}

fun MarketPrice.toMarketPriceUi(): MarketPriceUi {
	fun setPrice(): String {
		val unitMap = mapOf(
			CropTypes.TENDER_COCONUT to "nut",
			CropTypes.DRY_COCONUT to "kg",
			CropTypes.TURMERIC to "kg",
			CropTypes.BANANA to "kg",
			CropTypes.MAIZE to "quintal",
			CropTypes.SUNFLOWER to "quintal",
			CropTypes.OTHER to "kg",
		)
		return "₹ $price/${unitMap[cropType]}"
	}
	
	return MarketPriceUi(
		cropVariety = cropVariety,
		price = setPrice(),
		marketPriceId = id,
		cropType = cropType,
	)
}

