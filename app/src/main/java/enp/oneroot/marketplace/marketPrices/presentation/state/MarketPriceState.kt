package enp.oneroot.marketplace.marketPrices.presentation.state

import enp.oneroot.marketplace.marketPrices.domain.modals.Market

data class MarketPriceState(
    val loading: Boolean = true,
    val success: Boolean = false,
    val marketList: List<Market> = emptyList(),
)