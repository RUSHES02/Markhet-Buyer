package com.example.markhetbuyerclient.spalsh.domain

import com.example.markhetbuyerclient.core.domain.util.NetworkError
import com.example.markhetbuyerclient.core.domain.util.Result

interface SplashRepository {
	suspend fun verifyToken(): Result<Unit, NetworkError>
}