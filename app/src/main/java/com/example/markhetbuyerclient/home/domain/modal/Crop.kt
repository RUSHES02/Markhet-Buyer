package com.example.markhetbuyerclient.home.domain.modal

import android.content.Context
import com.example.markhetbuyerclient.core.presentation.mapper.CropTransformer
import com.example.markhetbuyerclient.core.presentation.modal.CropOverviewUi
import com.example.markhetbuyerclient.home.presentation.modals.FarmOptHolderUi
import com.example.markhetbuyerclient.home.presentation.modals.MapMarkerUi

sealed class Crop{
	abstract val cropId: String
	abstract val farmer: Farmer
	abstract val variety: String?
	abstract val isReadyToHarvest: Boolean
	abstract val score: Int
	abstract val distance: Double
	
	abstract fun setDistance(distance: Double): Crop
	abstract fun setScore(): Crop
}

fun Crop.toCropOverviewUi(context: Context): CropOverviewUi {
	if (this is CropTransformer) {
		return this.toCropOverviewUi(context)
	} else {
		throw UnsupportedOperationException("Transformation not implemented for ${this::class.simpleName}")
	}
}

fun Crop.toCropHolderUi(context: Context): FarmOptHolderUi {
	if (this is CropTransformer) {
		return this.toCropHolderUi(context)
	} else {
		throw UnsupportedOperationException("Transformation not implemented for ${this::class.simpleName}")
	}
}

fun Crop.toMapMarkerUi(context: Context): MapMarkerUi {
	if (this is CropTransformer) {
		return this.toMapMarkerUi(context)
	} else {
		throw UnsupportedOperationException("Transformation not implemented for ${this::class.simpleName}")
	}
}