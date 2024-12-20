package com.example.markhetbuyerclient.home.presentation.state

import com.example.markhetbuyerclient.home.domain.modal.Crop

data class GetCropState<crop: Crop> (
	val loading: Boolean = false,
	val success: Boolean = false,
	val crop: crop? = null
)