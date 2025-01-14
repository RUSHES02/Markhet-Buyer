package com.example.markhetbuyerclient.home.domain.modal

import android.content.Context
import com.example.markhetbuyerclient.R
import com.example.markhetbuyerclient.core.presentation.mapper.CropTransformer
import com.example.markhetbuyerclient.core.presentation.modal.CropOverviewUi
import com.example.markhetbuyerclient.home.presentation.modals.FarmOptHolderUi
import com.example.markhetbuyerclient.home.presentation.modals.MapMarkerUi

data class Turmeric(
	override val cropId: String,
	override val isReadyToHarvest: Boolean = false,
	override val variety: String? = null,
	override val farmer: Farmer,
	override val distance: Double = 0.0,
	override val score: Int = 0,
	val bulbQuantity: Double? = null,
	val fingerQuantity: Double? = null,
	val totalQuantity: Double? = null,
	val images: List<String>? = null,
	val polishType: String? = null,
	val turmericType: String? = null,
	val region: String? = null,
	val isVerified: Boolean = false,
	val generalHarvestCycleInDays: Int? = null,
	val readyToHarvestDate: String? = null,
	val infoTags: List<String>? = emptyList<String>(),
): Crop(), CropTransformer{
	override fun setDistance(distance: Double): Turmeric = copy(distance = distance)
	
	override fun setScore(): Turmeric {
		val distanceScore = 10 - (distance / 100 * 10).toInt()
		return copy(
			score = (distanceScore + score)
		)
	}
	
	override fun toCropOverviewUi(context: Context): CropOverviewUi {
		return CropOverviewUi(
			name = extractName(),
			isFarmVerified = farmer.isFarmVerified,
			qty = getQty(),
			subHeading = subHeadingList(),
			village = farmer.village,
			distance = "$distance " + context.getString(R.string.km_away),
			info = infoTags,
			cropId = cropId
		)
	}
	
	override fun toCropHolderUi(context: Context): FarmOptHolderUi {
		return FarmOptHolderUi(
			readyToHarvest = isReadyToHarvest,
			crop = toCropOverviewUi(context),
			farmerId = farmer.farmerId
		)
	}
	
	override fun toMapMarkerUi(context: Context): MapMarkerUi {
		return MapMarkerUi(
			latitude = farmer.coordinates.latitude,
			longitude = farmer.coordinates.longitude,
			distance = "$distance km",
			qty = getQty(),
			cropId = cropId
		)
	}
	
	private fun extractName(): String {
		return farmer.farmerName.split(" ")[0]
	}
	
	private fun subHeadingList(): List<String> {
		val subHeadingList = mutableListOf<String>()
		variety?.let { subHeadingList.add(it) }
		polishType?.let { subHeadingList.add(it) }
		return subHeadingList
	}
	
	private fun getQty(): String {
		return when {
			totalQuantity == null -> { "----" }
			(totalQuantity < 0.0) -> { "${totalQuantity * 100} Kg" }
			totalQuantity in 0.0..10.0 -> { "${totalQuantity * 100} Quintal" }
			totalQuantity > 10 -> { "${totalQuantity / 10} Tonne" }
			else -> { "--" }
		}
	}
}
