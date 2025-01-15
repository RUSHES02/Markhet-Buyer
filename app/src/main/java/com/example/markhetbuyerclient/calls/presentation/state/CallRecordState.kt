package com.example.markhetbuyerclient.calls.presentation.state

import com.example.markhetbuyerclient.calls.domain.modal.Call
import com.example.markhetbuyerclient.home.domain.modal.Crop

data class CallRecordState(
	val loading: Boolean = false,
	val success: Boolean = false,
	val calls: List<Call<Crop>> = emptyList(),
	val isLoading: Boolean = false,
	val error: String? = null,
	val endReached: Boolean = false,
	val page: Int = 1
)
