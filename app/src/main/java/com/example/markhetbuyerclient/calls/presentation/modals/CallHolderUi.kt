package com.example.markhetbuyerclient.calls.presentation.modals

import com.example.markhetbuyerclient.calls.domain.modal.CallType
import com.example.markhetbuyerclient.core.domain.CropTypes
import java.time.LocalDate

data class CallHolderUi(
	val name: String,
	val qty: String,
	val village: String = "",
	val distance: String = "",
	val callType: CallType,
	val timeStamp: String,
	val date: LocalDate?,
	val cropId: String,
	val cropType: CropTypes,
	val farmerId: String
)