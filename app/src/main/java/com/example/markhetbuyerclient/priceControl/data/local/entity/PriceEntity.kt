package com.example.markhetbuyerclient.priceControl.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "price")
data class PriceEntity(
	@PrimaryKey
	val cropVariety: String,
	val id: String,
	val cropName: String,
	val price: Double,
)
