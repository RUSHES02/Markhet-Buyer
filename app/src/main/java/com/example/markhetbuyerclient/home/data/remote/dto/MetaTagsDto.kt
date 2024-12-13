package com.example.markhetbuyerclient.home.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class MetaTagsDto(
	val key: String,
	val value: String,
)
