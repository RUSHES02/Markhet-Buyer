package com.example.markhetbuyerclient.priceControl.domain

import com.example.markhetbuyerclient.core.domain.util.NetworkError
import com.example.markhetbuyerclient.core.domain.util.Result
import com.example.markhetbuyerclient.priceControl.domain.modal.Price
import com.example.markhetbuyerclient.priceControl.domain.modal.PriceList
import com.example.markhetbuyerclient.priceControl.domain.modal.PriceUpdate
import kotlinx.coroutines.flow.Flow

interface PriceRepository {
	suspend fun createDailyPrice(cropName: String, cropVariety: String, price: Double): Result<PriceUpdate, NetworkError>
	suspend fun getDailyPrice(): Result<List<Price>, NetworkError>
	suspend fun updatePrice(id: String, price: Double): Result<PriceUpdate, NetworkError>
	suspend fun upsertPriceLocal(price: Price)
	suspend fun getDailyPriceFromLocal(): Result<List<Price>, NetworkError>
	suspend fun getPriceByVariety(variety: String): Price?
}