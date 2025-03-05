package enp.oneroot.marketplace.home.presentation.state

import enp.oneroot.marketplace.priceControl.domain.modal.Price

/**
 * Represents the state of fetching daily price data.
 *
 * This data class encapsulates the different states that can occur when attempting to retrieve a list of daily prices.
 * It includes flags to indicate whether the data is currently loading, whether the operation was successful,
 * and the list of prices if the operation succeeded.
 *
 * @property loading `true` if the daily price data is currently being loaded, `false` otherwise. Defaults to `false`.
 * @property success `true` if the daily price data was successfully loaded, `false` otherwise. Defaults to `false`.
 * @property priceList The list of [Price] objects representing the daily price data. If `success` is `false`, this list is typically empty. Defaults to an empty list.
 */
data class GetDailyPriceState(
	val loading: Boolean = false,
	val success: Boolean = false,
	val priceList: List<Price> = emptyList()
)
