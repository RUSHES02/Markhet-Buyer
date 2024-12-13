package com.example.markhetbuyerclient.home.domain

import androidx.paging.PagingData
import com.example.markhetbuyerclient.core.domain.modal.Buyer
import com.example.markhetbuyerclient.core.domain.util.NetworkError
import com.example.markhetbuyerclient.core.domain.util.Result
import com.example.markhetbuyerclient.home.domain.modal.Crop
import com.example.markhetbuyerclient.home.domain.modal.TenderCoconut
import kotlinx.coroutines.flow.Flow

interface HomeRepository {
	suspend fun getTenderCoconuts(): Flow<PagingData<Crop>>
	suspend fun getDryCoconuts(page: Int, limit: Int): Result<TenderCoconut, NetworkError>
	suspend fun getBanana(page: Int, limit: Int): Result<TenderCoconut, NetworkError>
	suspend fun getTurmeric(page: Int, limit: Int): Result<TenderCoconut, NetworkError>
	suspend fun getBuyerDetails(): Flow<Buyer>
}