package com.example.markhetbuyerclient.home.domain.modal

import com.example.markhetbuyerclient.core.presentation.mapper.CropTransformer
import com.example.markhetbuyerclient.core.presentation.modal.CropOverviewUi
import com.example.markhetbuyerclient.home.presentation.modals.FarmOptHolderUi
import com.example.markhetbuyerclient.home.presentation.modals.MapMarkerUi

data class DryCoconut(
	override val cropId: String,
	override val isReadyToHarvest: Boolean = false,
	override val variety: String? = null,
	override val farmer: Farmer,
	override val distance: Double = 0.0,
	override val score: Int = 0,
	val generalHarvestCycleInDays: Int? = null,
	val images: List<String> = emptyList<String>(),
	val isHarvested: Boolean = false,
	val isOnTree: Boolean = false,
	val isVerified: Boolean = false,
	val isWithHusk: Boolean = false,
	val isWithSemiHusk: Boolean = false,
	val numberOfNutsAvailable: Int? = null,
	val numberOfTrees: Int? = null,
	val readyToHarvestDate: String? = "",
	val infoTags: List<String>? = emptyList<String>(),
): Crop(), CropTransformer{
	override fun setDistance(distance: Double): DryCoconut = copy(distance = distance)
	
	override fun setScore(): DryCoconut {
		val distanceScore = 10 - (distance / 100 * 10).toInt()
		return copy(
			score = (distanceScore + score)
		)
	}
	
	override fun toCropOverviewUi(): CropOverviewUi {
		return CropOverviewUi(
			name = extractName(farmer.farmerName),
			isFarmVerified = farmer.isFarmVerified,
			qty = if (isHarvested) "$numberOfNutsAvailable Nuts"
			else if (numberOfTrees != null) "$numberOfTrees Trees"
			else "--",
			subHeading = subHeadingList(),
			village = farmer.village,
			distance = "$distance km Away",
			info = infoTags,
			cropId = cropId
		)
	}
	
	private fun extractName(name: String): String {
		return name.split(" ")[0]
	}
	
	private fun subHeadingList(): List<String> {
		val subHeadingList = mutableListOf<String>()
		if (isHarvested) {
			subHeadingList.add("Harvested")
		}
		return subHeadingList
	}
	
	override fun toCropHolderUi(): FarmOptHolderUi {
		return FarmOptHolderUi(
			readyToHarvest = isHarvested,
			distress = false,
			crop = toCropOverviewUi(),
			farmerId = farmer.farmerId
		)
	}
	
	override fun toMapMarkerUi(): MapMarkerUi {
		return MapMarkerUi(
			latitude = farmer.coordinates.latitude,
			longitude = farmer.coordinates.longitude,
			distance = "$distance km",
			qty = if (isHarvested) "$numberOfNutsAvailable Nuts"
			else if (numberOfTrees != null) "$numberOfTrees Trees"
			else "--",
			cropId = cropId
		)
	}
}
