package com.example.markhetbuyerclient.profile.data.remote.networking

import com.example.markhetbuyerclient.authentication.data.remote.dto.AuthenticateDto
import com.example.markhetbuyerclient.authentication.data.remote.mapper.toAuth
import com.example.markhetbuyerclient.authentication.domain.modal.Auth
import com.example.markhetbuyerclient.core.data.networking.constructUrl
import com.example.markhetbuyerclient.core.data.networking.safeCall
import com.example.markhetbuyerclient.core.domain.util.NetworkError
import com.example.markhetbuyerclient.core.domain.util.Result
import com.example.markhetbuyerclient.core.domain.util.map
import io.ktor.client.HttpClient
import io.ktor.client.request.patch
import io.ktor.client.request.setBody

class ProfileDataSource(
	private val httpClient: HttpClient
) {
	val TAG = "ProfileDataSource"
	
	suspend fun updatePhoneNumber(mobileNumber: String, id: String): Result<Auth, NetworkError> {
		return safeCall<AuthenticateDto> {
			httpClient.patch(
				urlString = constructUrl("/users/${id}")
			){
				setBody(
					mapOf("mobileNumber" to mobileNumber)
				)
			}
		}.map { it.toAuth() }
	}
	
	suspend fun updatePrice(price: Double, id: String): Result<Auth, NetworkError> {
		return safeCall<AuthenticateDto> {
			httpClient.patch(
				urlString = constructUrl("/users/${id}")
			){
				setBody(
					mapOf("price" to price)
				)
			}
		}.map { it.toAuth() }
	}
	
	suspend fun updateLanguage(language: String, id: String): Result<Auth, NetworkError> {
		return safeCall<AuthenticateDto> {
			httpClient.patch(
				urlString = constructUrl("/users/${id}")
			){
				setBody(
					mapOf("language" to language)
				)
			}
		}.map { it.toAuth() }
	}
}