package com.example.markhetbuyerclient.home.domain.modal

import android.content.Context
import com.example.markhetbuyerclient.R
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
	
	override fun toCropOverviewUi(context: Context): CropOverviewUi {
		return CropOverviewUi(
			name = extractName(),
			isFarmVerified = farmer.isFarmVerified,
			qty = if (isHarvested) "$numberOfNutsAvailable "+ context.getString(R.string.nuts)
			else if (numberOfTrees != null) "$numberOfTrees " + context.getString(R.string.trees)
			else "--",
			subHeading = subHeadingList(),
			village = farmer.village,
			distance = "$distance " + context.getString(R.string.km_away),
			info = infoTags,
			cropId = cropId
		)
	}
	
	private fun extractName(): String {
		return farmer.farmerName.split(" ")[0]
	}
	
	private fun subHeadingList(): List<String> {
		val subHeadingList = mutableListOf<String>()
		variety?.let { subHeadingList.add(it) }
		return subHeadingList
	}
	
	override fun toCropHolderUi(context: Context): FarmOptHolderUi {
		return FarmOptHolderUi(
			readyToHarvest = isHarvested,
			distress = false,
			crop = toCropOverviewUi(context),
			farmerId = farmer.farmerId
		)
	}
	
	override fun toMapMarkerUi(context: Context): MapMarkerUi {
		return MapMarkerUi(
			latitude = farmer.coordinates.latitude,
			longitude = farmer.coordinates.longitude,
			distance = "$distance km",
			qty = if (isHarvested) "$numberOfNutsAvailable "+ context.getString(R.string.nuts)
			else if (numberOfTrees != null) "$numberOfTrees " + context.getString(R.string.trees)
			else "--",
			cropId = cropId
		)
	}
}
