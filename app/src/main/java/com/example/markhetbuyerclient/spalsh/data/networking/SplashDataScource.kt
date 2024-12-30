package com.example.markhetbuyerclient.spalsh.data.networking

import com.example.markhetbuyerclient.core.data.networking.constructUrl
import com.example.markhetbuyerclient.core.data.networking.safeCall
import com.example.markhetbuyerclient.core.domain.util.NetworkError
import com.example.markhetbuyerclient.core.domain.util.Result
import io.ktor.client.HttpClient
import io.ktor.client.request.post

class SplashDataSource(
	private val httpClient: HttpClient,
) {
	private val TAG = "Splash Data Source"
	
	suspend fun verifyToken(): Result<Unit, NetworkError> {
		return safeCall {
			httpClient.post(
				urlString = constructUrl("/auth/verify-token")
			)
		}
	}
}