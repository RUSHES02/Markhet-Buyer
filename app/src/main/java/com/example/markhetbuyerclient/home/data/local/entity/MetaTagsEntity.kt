package com.example.markhetbuyerclient.home.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class MetaTagsEntity(
	@PrimaryKey val id: Int = 0,
	val key: String,
	val value: String,
)
