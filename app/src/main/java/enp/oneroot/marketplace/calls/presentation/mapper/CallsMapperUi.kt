package enp.oneroot.marketplace.calls.presentation.mapper

import android.content.Context
import enp.oneroot.marketplace.R
import enp.oneroot.marketplace.calls.domain.modal.Call
import enp.oneroot.marketplace.calls.domain.modal.CallType
import enp.oneroot.marketplace.calls.presentation.modals.CallHolderUi
import enp.oneroot.marketplace.home.domain.modal.Banana
import enp.oneroot.marketplace.home.domain.modal.Crop
import enp.oneroot.marketplace.home.domain.modal.DryCoconut
import enp.oneroot.marketplace.home.domain.modal.Maze
import enp.oneroot.marketplace.home.domain.modal.OtherCrop
import enp.oneroot.marketplace.home.domain.modal.Sunflower
import enp.oneroot.marketplace.home.domain.modal.TenderCoconut
import enp.oneroot.marketplace.home.domain.modal.Turmeric
import java.text.SimpleDateFormat
import java.time.LocalDate
import java.time.ZonedDateTime
import java.util.Locale
import java.util.TimeZone

fun Call<Crop>.toCallHolderUi(context: Context): CallHolderUi {
	fun extractName(): String {
		return farmer.name?.split(" ")[0] ?: "--"
	}
//	fun getQty(): String {
//		return when(crop){
//			is Banana -> {
//				if (crop.numberOfTreesRTH != null) "${crop.numberOfTreesRTH} " + context.getString(R.string.plants)
//				else "--"
//			}
//			is DryCoconut -> {
//				if (crop.isHarvested) "${crop.numberOfNutsAvailable} "+ context.getString(R.string.nuts)
//				else if (crop.numberOfTrees != null) "${crop.numberOfTrees} " + context.getString(R.string.trees)
//				else "--"
//			}
//			is TenderCoconut -> {
//				if (crop.numberOfTrees != null) {
//					"${crop.numberOfTrees} " + context.getString(R.string.trees)
//				} else if (crop.numberOfNuts != null) {
//					"${crop.numberOfNuts} " + context.getString(R.string.nuts)
//				} else {
//					"----"
//				}
//			}
//			is Turmeric -> {
//				when {
//					crop.totalQuantity == null -> "----"
//					(crop.totalQuantity < 0.0) -> "${crop.totalQuantity * 100} Kg"
//					crop.totalQuantity in 0.0..10.0 -> "${crop.totalQuantity * 100} Quintal"
//					crop.totalQuantity > 10 -> "${crop.totalQuantity / 10} Tonne"
//					else -> "--"
//				}
//			}
//			null -> "--"
//            is Maze -> TODO()
//            is OtherCrop -> TODO()
//            is Sunflower -> TODO()
//        }
//	}
	fun getVillage(): String {
		return farmer.village
	}
	fun getTimestamp(): String {
		val inputDateFormat = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.getDefault())
		inputDateFormat.timeZone = TimeZone.getTimeZone("UTC")
		val outputDateFormat = SimpleDateFormat("h:mm a", Locale.getDefault())
		return try {
			val date = inputDateFormat.parse(createdAt!!) ?: return "Invalid Date"
			outputDateFormat.format(date)
		} catch (e: Exception) {
			"Invalid Date"
		}
	}
	fun getFarmerId(): String {
		return farmer.id
	}
	fun parseToLocalDate(): LocalDate? {
		return try {
			val zonedDateTime = ZonedDateTime.parse(createdAt)
			zonedDateTime.toLocalDate()
		} catch (e: Exception) {
			null
		}
	}
	fun duration(): String? {
		return duration?.let {
			"${it / 60}:${it % 60}"
		}
	}
	return CallHolderUi(
		name = extractName(),
		qty = "${crop?.quantity ?: ""} ${crop?.measure ?: ""}",
		village = getVillage(),
		distance = "$distance km",
		callType = callType,
		date = parseToLocalDate(),
		timeStamp = getTimestamp(),
		duration = duration(),
		cropId = cropId,
		cropType = cropType,
		farmerId = getFarmerId()
	)
}