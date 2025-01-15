package com.example.markhetbuyerclient.calls.data.repository

import android.util.Log
import androidx.appcompat.app.AppCompatDelegate
import com.example.markhetbuyerclient.calls.data.remote.mapper.toCall
import com.example.markhetbuyerclient.calls.data.remote.networking.CallDataSource
import com.example.markhetbuyerclient.calls.data.remote.request.CreateCallRequest
import com.example.markhetbuyerclient.calls.domain.CallsRepository
import com.example.markhetbuyerclient.calls.domain.modal.Call
import com.example.markhetbuyerclient.core.domain.CropTypes
import com.example.markhetbuyerclient.core.domain.util.NetworkError
import com.example.markhetbuyerclient.core.domain.util.Result
import com.example.markhetbuyerclient.core.domain.util.map
import com.example.markhetbuyerclient.core.presentation.utils.getCropName
import com.example.markhetbuyerclient.home.domain.modal.Crop
import io.ktor.http.ContentType

class CallsRepositoryImpl(
	private val callDataSource: CallDataSource
): CallsRepository {
	private val TAG = "CallsRepository"
	override suspend fun createCall(
		fromId: String,
		toId: String,
		cropType: CropTypes,
		cropId: String
	): Result<Call<out Crop>, NetworkError> {
		val response = callDataSource.createCall(
			request = CreateCallRequest(
				fromId = fromId,
				toId = toId,
				cropName = getCropName(cropType),
				cropId = cropId
			)
		).map { it.data.toCall() }
		Log.d(TAG, "createCall: $response")
		return response
	}
	
	override suspend fun getCallRecords(page: Int, limit: Int): Result<List<Call<out Crop>>, NetworkError> {
		val language = AppCompatDelegate.getApplicationLocales().toLanguageTags()
		val response = callDataSource
			.getCallLogs(page, limit, language = language)
			.map { it.data
				.map { it.toCall() }}
		return response
	}
	
	override suspend fun getServiceNumber(): Result<String, NetworkError> {
		val response = callDataSource.getServiceNumber()
		Log.d(TAG, "getServiceNumber: $response")
		return response
	}
}