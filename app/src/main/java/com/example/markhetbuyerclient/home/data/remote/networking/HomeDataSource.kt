package com.example.markhetbuyerclient.home.data.remote.networking

import com.example.markhetbuyerclient.core.data.networking.constructUrl
import com.example.markhetbuyerclient.core.data.networking.safeCall
import com.example.markhetbuyerclient.core.domain.util.NetworkError
import com.example.markhetbuyerclient.core.domain.util.Result
import com.example.markhetbuyerclient.home.data.remote.dto.GetTenCoDto
import com.example.markhetbuyerclient.home.data.remote.dto.GetTenCoListDto
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.request.header
import io.ktor.client.request.headers
import io.ktor.client.request.parameter

class HomeDataSource(
	private val httpClient: HttpClient
) {
	
	private val TAG = "HomeDataSource"
	suspend fun getTenderCoconut(
		page: Int,
		limit: Int
	): Result<GetTenCoListDto, NetworkError> {
		return safeCall<GetTenCoListDto> {
			httpClient.get(
				urlString = constructUrl("/crops")
			){
				parameter("cropName", "Tender Coconut")
				parameter("page", page)
				parameter("limit", limit)
				headers{
					append("Accept-Language", "en")
				}
			}
		}
	}
	
	suspend fun getTenderCoconutById(
		id: String,
	): Result<GetTenCoDto, NetworkError> {
		return safeCall<GetTenCoDto> {
			httpClient.get(
				urlString = constructUrl("/crops/$id")
			){
				parameter("cropName", "Tender Coconut")
			}
		}
	}
}