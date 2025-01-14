package com.example.markhetbuyerclient.home.domain

import com.example.markhetbuyerclient.core.domain.modal.Buyer
import com.example.markhetbuyerclient.core.domain.util.NetworkError
import com.example.markhetbuyerclient.core.domain.util.Result
import com.example.markhetbuyerclient.home.domain.modal.Crop
import kotlinx.coroutines.flow.Flow

interface HomeRepository {
	suspend fun getCropList(page: Int, limit: Int): Result<List<Crop>, NetworkError>
	suspend fun getBuyerDetails(): Flow<Buyer>
	suspend fun getCropById(id: String): Result<Crop, NetworkError>
}