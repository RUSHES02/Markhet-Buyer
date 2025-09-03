package enp.oneroot.marketplace.marketPrices.data.repository

import android.util.Log
import enp.oneroot.marketplace.marketPrices.data.remote.networking.MarketPricesDataSource
import enp.oneroot.marketplace.core.domain.CropTypes
import enp.oneroot.marketplace.core.domain.util.NetworkError
import enp.oneroot.marketplace.core.domain.util.Result
import enp.oneroot.marketplace.core.presentation.utils.getCropName
import enp.oneroot.marketplace.marketPrices.domain.MarketPriceRepository
import enp.oneroot.marketplace.marketPrices.domain.modals.Market

class MarketPriceRepositoryImpl (
	private val marketPricesDataSource: MarketPricesDataSource
): MarketPriceRepository {
	override suspend fun fetchMarkets(cropTypes: CropTypes): Result<List<Market>, NetworkError> {
		val response = marketPricesDataSource
			.fetchMarketPrices(
				crop = getCropName(cropTypes)
			)

		Log.d("MarketPriceRepo", "prices: $response")
		return response
	}
}