package enp.oneroot.marketplace.home.data.remote.networking

import enp.oneroot.marketplace.core.data.networking.constructUrl
import enp.oneroot.marketplace.core.data.networking.cropJson
import enp.oneroot.marketplace.core.data.networking.safeCall
import enp.oneroot.marketplace.core.domain.util.NetworkError
import enp.oneroot.marketplace.core.domain.util.Result
import enp.oneroot.marketplace.core.domain.util.map
import enp.oneroot.marketplace.home.data.remote.dto.GetCropDto
import enp.oneroot.marketplace.home.data.remote.dto.GetCropsListDto
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.request.headers
import io.ktor.client.request.parameter

class HomeDataSource(
	private val httpClient: HttpClient
) {
	
	private val TAG = "HomeDataSource"
	suspend fun getCropsList(
		crop: String,
		page: Int,
		limit: Int,
		language: String
	): Result<GetCropsListDto, NetworkError> {
		return safeCall<String> {
			httpClient.get(
				urlString = constructUrl("/crops")
			){
				parameter("cropName", crop)
				parameter("page", page)
				parameter("limit", limit)
				headers{
					append("Accept-Language", language)
				}
			}
		}.map {
			cropJson.decodeFromString(GetCropsListDto.serializer(), it)
		}
	}
	
	suspend fun getCropById(
		crop: String,
		id: String,
		language: String
	): Result<GetCropDto, NetworkError> {
		return safeCall<String> {
			httpClient.get(
				urlString = constructUrl("/crops/$id")
			){
				parameter("cropName", crop)
				headers{
					append("Accept-Language", language)
				}
			}
		}.map {
			cropJson.decodeFromString(GetCropDto.serializer(), it)
		}
	}
}