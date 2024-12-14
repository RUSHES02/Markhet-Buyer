package com.example.markhetbuyerclient.authentication.domain.modal

import com.example.markhetbuyerclient.authentication.data.remote.dto.PincodeDto

data class PincodeInfoList(
	val message: String,
	val data: List<PincodeInfo>,
	val status: String
)
