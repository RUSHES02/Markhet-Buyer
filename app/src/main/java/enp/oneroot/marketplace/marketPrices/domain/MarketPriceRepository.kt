package enp.oneroot.marketplace.marketPrices.domain

import enp.oneroot.marketplace.core.domain.CropTypes
import enp.oneroot.marketplace.core.domain.util.NetworkError
import enp.oneroot.marketplace.core.domain.util.Result
import enp.oneroot.marketplace.marketPrices.domain.modals.Market

interface MarketPriceRepository {
	suspend fun fetchMarkets(cropTypes: CropTypes): Result<List<Market>, NetworkError>
}