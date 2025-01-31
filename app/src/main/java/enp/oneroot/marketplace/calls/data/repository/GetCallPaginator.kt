package enp.oneroot.marketplace.calls.data.repository

import enp.oneroot.marketplace.calls.domain.modal.Call
import enp.oneroot.marketplace.core.domain.util.NetworkError
import enp.oneroot.marketplace.core.domain.util.Result
import enp.oneroot.marketplace.home.domain.Paginator
import enp.oneroot.marketplace.home.domain.modal.Crop

class GetCallPaginator<Key, Item>(
	private val initialKey: Key,
	private val onLoadUpdated: (Boolean) -> Unit,
	private val onRequest: suspend (nextKey: Key) -> Result<List<Call<Crop>>, NetworkError>,
	private val getNextKey: suspend (List<Call<Crop>>) -> Key,
	private val onResult: suspend (Result<List<Call<Crop>>, NetworkError>) -> Unit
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