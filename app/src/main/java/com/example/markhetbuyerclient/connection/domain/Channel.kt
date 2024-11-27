package com.example.markhetbuyerclient.connection.domain

data class Channel(
	val description: String,
	val id: String,
	val members: List<String>,
	val name: String,
	val type: String
)
