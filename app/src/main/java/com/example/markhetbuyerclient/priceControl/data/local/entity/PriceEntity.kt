package com.example.markhetbuyerclient.priceControl.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "price")
data class PriceEntity(
	@PrimaryKey
	val id: String,
	val cropName: String,
	val cropVariety: String,
	val price: Double,
)
