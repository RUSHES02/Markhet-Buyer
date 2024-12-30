package com.example.markhetbuyerclient.spalsh.data.repository

import com.example.markhetbuyerclient.core.domain.util.NetworkError
import com.example.markhetbuyerclient.core.domain.util.Result
import com.example.markhetbuyerclient.spalsh.data.networking.SplashDataSource
import com.example.markhetbuyerclient.spalsh.domain.SplashRepository

class SplashRepositoryImpl(
	private val splashDataSource: SplashDataSource
): SplashRepository {
	override suspend fun verifyToken(): Result<Unit, NetworkError> {
		val response = splashDataSource.verifyToken()
		return response
	}
}