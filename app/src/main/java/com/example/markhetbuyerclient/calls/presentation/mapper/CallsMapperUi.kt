package com.example.markhetbuyerclient.calls.presentation.mapper

import android.content.Context
import com.example.markhetbuyerclient.R
import com.example.markhetbuyerclient.calls.domain.modal.Call
import com.example.markhetbuyerclient.calls.domain.modal.CallType
import com.example.markhetbuyerclient.calls.presentation.modals.CallHolderUi
import com.example.markhetbuyerclient.home.domain.modal.Banana
import com.example.markhetbuyerclient.home.domain.modal.Crop
import com.example.markhetbuyerclient.home.domain.modal.DryCoconut
import com.example.markhetbuyerclient.home.domain.modal.TenderCoconut
import com.example.markhetbuyerclient.home.domain.modal.Turmeric
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

fun Call<Crop>.toCallHolderUi(context: Context): CallHolderUi {
	fun extractName(): String {
		return when(callType){
			CallType.MISSED -> from.name?.split("")[0] ?: "--"
			CallType.DIALED -> to.name?.split("")[0] ?: "--"
			CallType.RECEIVED -> from.name?.split("")[0] ?: "--"
		}
	}
	fun getQty(): String {
		return when(crop){
			is Banana -> {
				if (crop.numberOfTreesRTH != null) "${crop.numberOfTreesRTH} " + context.getString(R.string.plants)
				else "--"
			}
			is DryCoconut -> {
				if (crop.isHarvested) "${crop.numberOfNutsAvailable} "+ context.getString(R.string.nuts)
				else if (crop.numberOfTrees != null) "${crop.numberOfTrees} " + context.getString(R.string.trees)
				else "--"
			}
			is TenderCoconut -> {
				if (crop.numberOfTrees != null) {
					"${crop.numberOfTrees} " + context.getString(R.string.trees)
				} else if (crop.numberOfNuts != null) {
					"${crop.numberOfNuts} " + context.getString(R.string.nuts)
				} else {
					"----"
				}
			}
			is Turmeric -> {
				when {
					crop.totalQuantity == null -> "----"
					(crop.totalQuantity < 0.0) -> "${crop.totalQuantity * 100} Kg"
					crop.totalQuantity in 0.0..10.0 -> "${crop.totalQuantity * 100} Quintal"
					crop.totalQuantity > 10 -> "${crop.totalQuantity / 10} Tonne"
					else -> "--"
				}
			}
			null -> "--"
		}
	}
	fun getVillage(): String {
		return when(callType){
			CallType.MISSED -> from.village.split("")[0]
			CallType.DIALED -> to.village.split("")[0]
			CallType.RECEIVED -> from.village.split("")[0]
		}
	}
	fun getTimestamp(): String {
		val dateFormat = SimpleDateFormat("MMMM dd, yyyy, h:mm a", Locale.getDefault())
		return dateFormat.format(Date(createdAt))
	}
	fun getFarmerId(): String {
		return when(callType){
			CallType.MISSED -> from.id
			CallType.DIALED -> to.id
			CallType.RECEIVED -> from.id
		}
	}
	return CallHolderUi(
		name = extractName(),
		qty = getQty(),
		village = getVillage(),
		distance = "",
		callType = callType,
		timeStamp = getTimestamp(),
		cropId = cropId,
		cropType = cropType,
		farmerId = getFarmerId()
	)
}