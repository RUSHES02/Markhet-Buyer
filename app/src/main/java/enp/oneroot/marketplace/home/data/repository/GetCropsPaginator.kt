package enp.oneroot.marketplace.home.data.repository

import enp.oneroot.marketplace.core.domain.util.NetworkError
import enp.oneroot.marketplace.core.domain.util.Result
import enp.oneroot.marketplace.home.domain.Paginator
import enp.oneroot.marketplace.home.domain.modal.Crop

/**
 * A paginator implementation specifically designed for fetching and managing a list of `Crop` items
 * from a remote source. This class handles loading data in pages, managing loading states, and
 * updating the key for the next page request.
 *
 * @param Key The type of the key used for pagination.
 * @param Item The type of items being paginated. In this case, it's not used but declared because this extends from Paginator interface
 * @param initialKey The starting key for the first page request.
 * @param onLoadUpdated A callback function invoked to notify about changes in the loading state.
 *                      It receives a boolean: `true` when loading, `false` when not loading.
 * @param onRequest A suspend function responsible for making the network request to fetch a page of `Crop` items.
 *                  It takes the `nextKey` as a parameter and returns a `Result` containing either a
 *                  list of `Crop` items on success or a `NetworkError` on failure.
 * @param getNextKey A suspend function that determines the key for the next page based on the items
 *                   received from the current request. It receives the list of fetched `Crop` items
 *                   and returns the key for the next page.
 * @param onResult A suspend callback function to handle the result of each network request.
 *                 It receives a `Result` containing either a list of `Crop` items or a `NetworkError`.
 */
class GetCropsPaginator<Key, Item>(
	private val initialKey: Key,
	private val onLoadUpdated: (Boolean) -> Unit,
	private val onRequest: suspend (nextKey: Key) -> Result<List<Crop>, NetworkError>,
	private val getNextKey: suspend (List<Crop>) -> Key,
	private val onResult: suspend (Result<List<Crop>, NetworkError>) -> Unit
): Paginator<Key, Item> {
	
	private var currentKey = initialKey
	private var isMakingRequest = false
	
	override suspend fun loadNextItems() {
		if(isMakingRequest) {
			return
		}
		isMakingRequest = true
		onLoadUpdated(true)
		val result = onRequest(currentKey)
		isMakingRequest = false
		
		onResult(result)
		when (result) {
			is Result.Success -> {
				currentKey = getNextKey(result.data)
			}
			is Result.Error -> {
				// Handle the error case
			}
		}

		onLoadUpdated(false)
	}
	
	override fun reset() {
		currentKey = initialKey
	}
}