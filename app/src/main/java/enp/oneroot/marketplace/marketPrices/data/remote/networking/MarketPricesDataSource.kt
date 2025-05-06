package enp.oneroot.marketplace.marketPrices.data.remote.networking

import enp.oneroot.marketplace.core.data.networking.constructUrl
import enp.oneroot.marketplace.core.data.networking.safeCall
import enp.oneroot.marketplace.core.domain.util.map
import enp.oneroot.marketplace.core.domain.util.NetworkError
import enp.oneroot.marketplace.core.domain.util.Result
import enp.oneroot.marketplace.marketPrices.data.remote.dto.MarketResponse
import enp.oneroot.marketplace.marketPrices.data.remote.mapper.toMarket
import enp.oneroot.marketplace.marketPrices.domain.modals.Market
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.request.parameter

class MarketPricesDataSource(
	private val httpClient: HttpClient
) {
	
	suspend fun fetchMarketPrices(crop: String): Result<List<Market>, NetworkError> {
		return safeCall<MarketResponse> {
			httpClient.get(
				urlString = constructUrl("/markets")
			){
				parameter("page", 1)
				parameter("limit", 100)
				parameter("cropNames__contains[]", crop)
				parameter("origin", "BUYER")
			}
		}.map { it.data.map { it.toMarket() } }
	}
}