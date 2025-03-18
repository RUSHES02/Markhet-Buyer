package enp.oneroot.marketplace.calls.data.repository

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

class CallsRepositoryImpl(
	private val callDataSource: CallDataSource
): CallsRepository {
	override suspend fun createCall(
		fromId: String,
		toId: String,
		cropType: CropTypes,
		cropId: String,
		serviceNumber: String
	): Result<Call<out Crop>, NetworkError> {
		val response = callDataSource.createCall(
			request = CreateCallRequest(
				fromId = fromId,
				toId = toId,
				cropName = getCropName(cropType),
				cropId = cropId,
				serviceNumber = serviceNumber
			)
		).map { it.data.toCall() }
		return response
	}
	
	override suspend fun getCallRecords(page: Int, limit: Int): Result<List<Call<out Crop>>, NetworkError> {
		val response = callDataSource
			.getCallLogs(page, limit)
			.map { it.data
				.map { it.toCall() }}
		return response
	}
	
	override suspend fun getServiceNumber(): Result<String, NetworkError> {
		val response = callDataSource.getServiceNumber()
		return response
	}
}