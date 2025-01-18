package enp.oneroot.marketplace.calls.data.repository

import android.util.Log
import androidx.appcompat.app.AppCompatDelegate
import enp.oneroot.marketplace.calls.data.remote.mapper.toCall
import enp.oneroot.marketplace.calls.data.remote.networking.CallDataSource
import enp.oneroot.marketplace.calls.data.remote.request.CreateCallRequest
import enp.oneroot.marketplace.calls.domain.CallsRepository
import enp.oneroot.marketplace.calls.domain.modal.Call
import enp.oneroot.marketplace.core.domain.CropTypes
import enp.oneroot.marketplace.core.domain.util.NetworkError
import enp.oneroot.marketplace.core.domain.util.Result
import enp.oneroot.marketplace.core.domain.util.map
import enp.oneroot.marketplace.core.presentation.utils.getCropName
import enp.oneroot.marketplace.home.domain.modal.Crop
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