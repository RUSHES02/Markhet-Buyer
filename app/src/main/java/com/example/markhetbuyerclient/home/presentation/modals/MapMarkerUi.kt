package com.example.markhetbuyerclient.home.presentation.modals

data class MapMarkerUi(
	val cropId: String,
	val latitude: Double,
	val longitude: Double,
	val distance: String,
	val qty: String = "----"
)
