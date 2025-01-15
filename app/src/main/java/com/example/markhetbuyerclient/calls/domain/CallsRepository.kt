package com.example.markhetbuyerclient.calls.domain

import com.example.markhetbuyerclient.calls.domain.modal.Call
import com.example.markhetbuyerclient.core.domain.CropTypes
import com.example.markhetbuyerclient.core.domain.util.NetworkError
import com.example.markhetbuyerclient.core.domain.util.Result
import com.example.markhetbuyerclient.home.domain.modal.Crop

interface CallsRepository {
	suspend fun createCall(
		fromId: String,
		toId: String,
		cropType: CropTypes,
		cropId: String
	): Result<Call<out Crop>, NetworkError>
	
	suspend fun getCallRecords(page: Int, limit: Int): Result<List<Call<out Crop>>, NetworkError>
	
	suspend fun getServiceNumber(): Result<String, NetworkError>
}