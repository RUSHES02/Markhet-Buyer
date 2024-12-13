package com.example.markhetbuyerclient.core.presentation.mapper

import com.example.markhetbuyerclient.core.presentation.modal.CropOverviewUi
import com.example.markhetbuyerclient.home.presentation.modals.FarmOptHolderUi
import com.example.markhetbuyerclient.home.presentation.modals.MapMarkerUi

interface CropTransformer {
	fun toCropOverviewUi(): CropOverviewUi
	fun toCropHolderUi(): FarmOptHolderUi
	fun toMapMarkerUi(): MapMarkerUi
}