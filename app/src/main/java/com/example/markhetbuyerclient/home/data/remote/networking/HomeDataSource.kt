package com.example.markhetbuyerclient.home.data.remote.networking

import com.example.markhetbuyerclient.core.data.networking.constructUrl
import com.example.markhetbuyerclient.core.data.networking.cropJson
import com.example.markhetbuyerclient.core.data.networking.safeCall
import com.example.markhetbuyerclient.core.domain.util.NetworkError
import com.example.markhetbuyerclient.core.domain.util.Result
import com.example.markhetbuyerclient.core.domain.util.map
import com.example.markhetbuyerclient.home.data.remote.dto.GetCropDto
import com.example.markhetbuyerclient.home.data.remote.dto.GetCropsListDto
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
		limit: Int
	): Result<GetCropsListDto, NetworkError> {
		return safeCall<String> {
			httpClient.get(
				urlString = constructUrl("/crops")
			){
				parameter("cropName", crop)
				parameter("page", page)
				parameter("limit", limit)
				headers{
					append("Accept-Language", "en")
				}
			}
		}.map {
			cropJson.decodeFromString(GetCropsListDto.serializer(), it)
		}
	}
	
	suspend fun getCropById(
		crop: String,
		id: String,
	): Result<GetCropDto, NetworkError> {
		return safeCall<String> {
			httpClient.get(
				urlString = constructUrl("/crops/$id")
			){
				parameter("cropName", crop)
				headers{
					append("Accept-Language", "en")
				}
			}
		}.map {
			cropJson.decodeFromString(GetCropDto.serializer(), it)
		}
	}
}