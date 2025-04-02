package enp.oneroot.marketplace.calls.domain

import enp.oneroot.marketplace.calls.domain.modal.Call
import enp.oneroot.marketplace.core.domain.CropTypes
import enp.oneroot.marketplace.core.domain.util.NetworkError
import enp.oneroot.marketplace.core.domain.util.Result
import enp.oneroot.marketplace.home.domain.modal.Crop

interface CallsRepository {
	suspend fun createCall(
		fromId: String,
		toId: String,
		cropType: CropTypes,
		cropId: String,
		serviceNumber: String
	): Result<Call<out Crop>, NetworkError>
	
	suspend fun getCallRecords(page: Int, limit: Int): Result<List<Call<out Crop>>, NetworkError>
	
	suspend fun getServiceNumber(): Result<String, NetworkError>
}