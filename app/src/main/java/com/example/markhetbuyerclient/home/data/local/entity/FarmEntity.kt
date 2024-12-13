package com.example.markhetbuyerclient.home.data.local.entity

import androidx.room.Embedded
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "farm")
data class FarmEntity(
	@PrimaryKey val farmId: String,
	@Embedded val coordinates: CoordinatesEntity,
	@Embedded val user: FarmerEntity,
	val district: String? = null,
	val farmIsVerified: Boolean? = null,
	val lastWeatherUpdateAt: String? = null,
	val taluk: String? = null,
	val village: String? = null,
	val weather: String? = null
)
