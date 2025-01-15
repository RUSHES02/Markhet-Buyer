package com.example.markhetbuyerclient.calls.domain.modal

import com.example.markhetbuyerclient.core.domain.CropTypes
import com.example.markhetbuyerclient.home.domain.modal.Coordinates
import com.example.markhetbuyerclient.home.domain.modal.Crop

data class Call<crop: Crop>(
	val from: Caller = Caller(),
	val to: Caller = Caller(),
	val cropId: String = "",
	val distance: Double = 0.0,
	val cropType: CropTypes = CropTypes.TENDER_COCONUT,
	val farmCoords: Coordinates = Coordinates(0.0, 0.0),
	val answered: Boolean = false,
	val callId: String? = null,
	val createdAt: String? = null,
	val endStamp: String? = null,
	val id: String? = null,
	val callType: CallType = CallType.MISSED,
	val crop: crop? = null
)
