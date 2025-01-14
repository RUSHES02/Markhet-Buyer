package com.example.markhetbuyerclient.home.domain.modal

import android.content.Context
import com.example.markhetbuyerclient.core.presentation.mapper.CropTransformer
import com.example.markhetbuyerclient.core.presentation.modal.CropOverviewUi
import com.example.markhetbuyerclient.home.presentation.modals.FarmOptHolderUi
import com.example.markhetbuyerclient.home.presentation.modals.MapMarkerUi
import com.example.markhetbuyerclient.R

data class TenderCoconut(
	override val cropId: String,
	override val isReadyToHarvest: Boolean = false,
	override val variety: String? = null,
	override val farmer: Farmer,
	override val distance: Double = 0.0,
	override val score: Int = 0,
	val ageOfTree: Int? = null,
	val chutePercentage: Int? = null,
	val generalHarvestCycleInDays: Int? = null,
	val heightOfTree: Int? = null,
	val images: List<String>? = emptyList<String>(),
	val isCropVerified: Boolean = false,
	val lastHarvestDate: String? = null,
	val nextHarvestDate: String? = null,
	val numberOfNuts: Int? = null,
	val numberOfTrees: Int? = null,
	val nutsFromLastHarvest: Int? = null,
	val infoTags: List<String>? = emptyList<String>(),
): Crop(), CropTransformer {
	override fun setDistance(distance: Double): TenderCoconut = copy(distance = distance)
	
	override fun setScore(): TenderCoconut {
		val distanceScore = 10 - (distance / 100 * 10).toInt()
		return copy(
			score = (distanceScore + score)
		)
	}
	
	override fun toCropOverviewUi(context: Context): CropOverviewUi {
		return CropOverviewUi(
			name = extractName(),
			isFarmVerified = farmer.isFarmVerified,
			qty = if (numberOfNuts != null) {
				"$numberOfNuts " + context.getString(R.string.nuts)
			} else if (numberOfTrees != null)  {
				"$numberOfTrees " + context.getString(R.string.trees)
			} else {
				"--"
			},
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
			distress = numberOfNuts != null,
			crop = toCropOverviewUi(context),
			farmerId = farmer.farmerId
		)
	}
	
	override fun toMapMarkerUi(context: Context): MapMarkerUi {
		return MapMarkerUi(
			latitude = farmer.coordinates.latitude,
			longitude = farmer.coordinates.longitude,
			distance = "$distance " + context.getString(R.string.km_away),
			qty = if (numberOfTrees != null) {
				"$numberOfTrees " + context.getString(R.string.trees)
			} else if (numberOfNuts != null) {
				"$numberOfNuts " + context.getString(R.string.nuts)
			} else {
				"----"
			},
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