package com.example.markhetbuyerclient.home.data.remote.networking

import com.example.markhetbuyerclient.core.data.networking.constructUrl
import com.example.markhetbuyerclient.core.data.networking.safeCall
import com.example.markhetbuyerclient.core.domain.util.NetworkError
import com.example.markhetbuyerclient.core.domain.util.Result
import com.example.markhetbuyerclient.home.data.remote.dto.GetCropsDto
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.request.parameter

class HomeDataSource(
	private val httpClient: HttpClient
) {
	
	private val TAG = "HomeDataSource"
	suspend fun getCrops(
		crop: String,
		page: Int,
		limit: Int
	): Result<GetCropsDto, NetworkError>{
		return safeCall<GetCropsDto> {
			httpClient.get(
				urlString = constructUrl("/crops")
			){
				parameter("crop", crop)
				parameter("page", page)
				parameter("limit", limit)
			}
		}
	}
}