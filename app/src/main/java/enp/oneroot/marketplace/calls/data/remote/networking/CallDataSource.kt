package enp.oneroot.marketplace.calls.data.remote.networking

import android.util.Log
import enp.oneroot.marketplace.calls.data.remote.dto.CallRecordResponse
import enp.oneroot.marketplace.calls.data.remote.dto.CreateCallResponse
import enp.oneroot.marketplace.calls.data.remote.dto.GetServiceNumResponse
import enp.oneroot.marketplace.calls.data.remote.request.CreateCallRequest
import enp.oneroot.marketplace.core.data.networking.constructUrl
import enp.oneroot.marketplace.core.data.networking.cropJson
import enp.oneroot.marketplace.core.data.networking.safeCall
import enp.oneroot.marketplace.core.domain.util.NetworkError
import enp.oneroot.marketplace.core.domain.util.Result
import enp.oneroot.marketplace.core.domain.util.map
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.request.headers
import io.ktor.client.request.parameter
import io.ktor.client.request.post
import io.ktor.client.request.setBody

class CallDataSource(
	private val httpClient: HttpClient
) {
	
	private val TAG = "CallDataSource"
	
	suspend fun createCall(request: CreateCallRequest): Result<CreateCallResponse, NetworkError> {
		Log.d(TAG, "createCall")
		return safeCall<String> {
			httpClient.post(
				urlString = constructUrl("/calls")
			){
				setBody(request)
			}
		}.map {
			cropJson.decodeFromString(CreateCallResponse.serializer(), it)
		}
	}
	
	suspend fun getCallLogs(page: Int, limit: Int, language: String): Result<CallRecordResponse, NetworkError> {
		Log.d(TAG, "getCall")
		
		return safeCall<String> {
			httpClient.get(
				urlString = constructUrl("/calls")
			){
//				parameter("callType", "dialed")
				parameter("page", page)
				parameter("limit", limit)
				headers{
					append("Accept-Language", language)
				}
			}
		}.map {
			cropJson.decodeFromString(CallRecordResponse.serializer(), it)
		}
	}
	
	suspend fun getServiceNumber(): Result<String, NetworkError> {
		return safeCall<GetServiceNumResponse> {
			httpClient.get(
				urlString = constructUrl("/calls/service-number")
			)
		}.map { it.data }
	}
}