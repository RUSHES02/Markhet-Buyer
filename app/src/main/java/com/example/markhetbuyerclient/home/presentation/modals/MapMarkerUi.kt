package com.example.markhetbuyerclient.home.presentation.modals

data class MapMarkerUi(
	val latitude: Double,
	val longitude: Double,
	val distance: String,
	val qty: String = "----"
)
