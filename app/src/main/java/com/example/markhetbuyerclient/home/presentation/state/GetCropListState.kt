package com.example.markhetbuyerclient.home.presentation.state

import com.example.markhetbuyerclient.home.domain.modal.Crop

data class GetCropListState<crop: Crop> (
	val loading: Boolean = false,
	val success: Boolean = false,
	val crops: List<crop> = emptyList(),
	val isLoading: Boolean = false,
	val error: String? = null,
	val endReached: Boolean = false,
	val page: Int = 1
)