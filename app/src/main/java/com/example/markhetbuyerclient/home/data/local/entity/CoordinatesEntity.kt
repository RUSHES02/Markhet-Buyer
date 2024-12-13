package com.example.markhetbuyerclient.home.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "coordinates")
data class CoordinatesEntity(
	@PrimaryKey
	val i: Int = 0,
	val latitude: Double,
	val longitude: Double,
	val type: String
)