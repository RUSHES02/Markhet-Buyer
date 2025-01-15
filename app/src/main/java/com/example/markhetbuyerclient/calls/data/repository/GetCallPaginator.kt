package com.example.markhetbuyerclient.calls.data.repository

import com.example.markhetbuyerclient.calls.domain.modal.Call
import com.example.markhetbuyerclient.core.domain.util.NetworkError
import com.example.markhetbuyerclient.core.domain.util.Result
import com.example.markhetbuyerclient.home.domain.Paginator
import com.example.markhetbuyerclient.home.domain.modal.Crop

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