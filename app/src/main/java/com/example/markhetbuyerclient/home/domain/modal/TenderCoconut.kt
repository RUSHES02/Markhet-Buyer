package com.example.markhetbuyerclient.home.domain.modal

import com.example.markhetbuyerclient.core.presentation.mapper.CropTransformer
import com.example.markhetbuyerclient.core.presentation.modal.CropOverviewUi
import com.example.markhetbuyerclient.home.presentation.modals.FarmOptHolderUi
import com.example.markhetbuyerclient.home.presentation.modals.MapMarkerUi

data class TenderCoconut(
	override val cropId: String,
	val ageOfTree: Int? = null,
	val chutePercentage: Int? = null,
	val generalHarvestCycleInDays: Int? = null,
	val heightOfTree: Int? = null,
	val images: List<String>? = emptyList<String>(),
	override val isReadyToHarvest: Boolean = false,
	val isCropVerified: Boolean = false,
	val lastHarvestDate: String? = null,
	val nextHarvestDate: String? = null,
	val numberOfNuts: Int? = null,
	val numberOfTrees: Int? = null,
	val nutsFromLastHarvest: Int? = null,
	val infoTags: List<String>? = emptyList<String>(),
	override val score: Int = 0,
	override val variety: String? = null,
	override val farmer: Farmer,
): Crop(), CropTransformer {
	override fun toCropOverviewUi(): CropOverviewUi {
		return CropOverviewUi(
			name = extractName(farmer.farmerName),
			isFarmVerified = farmer.isFarmVerified,
			qty = if (numberOfTrees != null) {
				"$numberOfTrees Trees"
			} else if (numberOfNuts != null)  {
				"$numberOfNuts Nuts"
			} else {
				"--"
			},
			subHeading = subHeadingList(heightOfTree),
			village = farmer.village,
			distance = "0.3 km",
			info = infoTags,
			cropId = cropId
		)
	}
	
	private fun extractName(name: String): String {
		return name.split(" ")[0]
	}
	
	private fun subHeadingList(treeHeight: Int?): List<String> {
		val subHeadingList = mutableListOf<String>()
		if (treeHeight != null) {
			subHeadingList.add("Ht. $treeHeight ft")
		}
		return subHeadingList
	}
	
	private fun calculateDistance(lat1: Double, lon1: Double, lat2: Double, lon2: Double): String{
		return "0.3 km"
	}
	
	override fun toCropHolderUi(): FarmOptHolderUi {
		return FarmOptHolderUi(
			readyToHarvest = isReadyToHarvest,
			distress = true,
			crop = toCropOverviewUi(),
			farmerId = farmer.farmerId
		)
	}
	
	override fun toMapMarkerUi(): MapMarkerUi {
		return MapMarkerUi(
			latitude = farmer.coordinates.latitude,
			longitude = farmer.coordinates.longitude,
			distance = "2.6 km",
			qty = if (numberOfTrees != null) {
				"$numberOfTrees Trees"
			} else if (numberOfNuts != null) {
				"$numberOfNuts Nuts"
			} else {
				"----"
			},
			cropId = cropId
		)
	}
}