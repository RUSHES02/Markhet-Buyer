package com.example.markhetbuyerclient.home.domain.modal

import android.content.Context
import com.example.markhetbuyerclient.R
import com.example.markhetbuyerclient.core.presentation.mapper.CropTransformer
import com.example.markhetbuyerclient.core.presentation.modal.CropOverviewUi
import com.example.markhetbuyerclient.home.presentation.modals.FarmOptHolderUi
import com.example.markhetbuyerclient.home.presentation.modals.MapMarkerUi

data class Banana(
	override val cropId: String,
	override val isReadyToHarvest: Boolean = false,
	override val variety: String? = null,
	override val farmer: Farmer,
	override val distance: Double = 0.0,
	override val score: Int = 0,
	val cutCount: Int? = null,
	val cutType: String? = null,
	val generalHarvestCycleInDays: Int? = null,
	val isVerified: Boolean = false,
	val numberOfTrees: Int? = null,
	val numberOfTreesRTH: Int? = null,
	val readyToHarvestDate: String? = null,
	val tarShape: String? = null,
	val tarWeight: Double? = null,
	val infoTags: List<String>? = emptyList<String>(),
):Crop(), CropTransformer{
	override fun setDistance(distance: Double): Banana = copy(distance = distance)
	
	override fun setScore(): Banana {
		val distanceScore = 10 - (distance / 100 * 10).toInt()
		return copy(
			score = (distanceScore + score)
		)
	}
	
	override fun toCropOverviewUi(context: Context): CropOverviewUi {
		return CropOverviewUi(
			name = extractName(),
			isFarmVerified = farmer.isFarmVerified,
			qty = if (numberOfTreesRTH != null) "$numberOfTreesRTH " + context.getString(R.string.plants)
			else "--",
			subHeading = subHeadingList(variety),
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
			qty = if (numberOfTreesRTH != null) "$numberOfTreesRTH " + context.getString(R.string.plants)
			else "--",
			cropId = cropId
		)
	}
	
	private fun extractName(): String {
		return farmer.farmerName.split(" ")[0]
	}
	
	private fun subHeadingList(variety: String?): List<String> {
		val subHeadingList = mutableListOf<String>()
		variety?.let { subHeadingList.add(it) }
		return subHeadingList
	}
}
