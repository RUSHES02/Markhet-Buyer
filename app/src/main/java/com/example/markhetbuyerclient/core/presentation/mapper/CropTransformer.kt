package com.example.markhetbuyerclient.core.presentation.mapper

import android.content.Context
import com.example.markhetbuyerclient.core.presentation.modal.CropOverviewUi
import com.example.markhetbuyerclient.home.presentation.modals.FarmOptHolderUi
import com.example.markhetbuyerclient.home.presentation.modals.MapMarkerUi

interface CropTransformer {
	fun toCropOverviewUi(context: Context): CropOverviewUi
	fun toCropHolderUi(context: Context): FarmOptHolderUi
	fun toMapMarkerUi(context: Context): MapMarkerUi
}