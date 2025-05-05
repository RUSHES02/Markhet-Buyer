package enp.oneroot.marketplace.home.domain.modal

import android.content.Context
import enp.oneroot.marketplace.R
import enp.oneroot.marketplace.core.presentation.mapper.CropTransformer
import enp.oneroot.marketplace.core.presentation.modal.CropOverviewUi
import enp.oneroot.marketplace.home.presentation.modals.CropOptHolderUi
import enp.oneroot.marketplace.home.presentation.modals.MapMarkerUi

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
		val distanceScore = if (isHarvested && isVerified){
			(100 - (distance / 100 * 100).toInt())
		} else if (isHarvested && !isVerified){
			(100 - (distance / 100 * 60).toInt())
		} else {
			(100 - (distance / 100 * 25).toInt())
		}
		return copy(
			score = ((if (distanceScore > 0) distanceScore else 0) + score)
		)
	}
	
	override fun toCropOverviewUi(context: Context): CropOverviewUi {
		return CropOverviewUi(
			name = extractName(),
			isVerified = isVerified,
			qty = if (isHarvested) "$numberOfNutsAvailable "+ context.getString(R.string.nuts)
			else if (numberOfTrees != null) "$numberOfTrees " + context.getString(R.string.trees)
			else "--" + context.getString(R.string.nuts),
			subHeading = subHeadingList(),
			location = farmer.village,
			distance = "$distance km",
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
	
	override fun toCropHolderUi(context: Context): CropOptHolderUi {
		return CropOptHolderUi(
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
			else "--" + context.getString(R.string.nuts),
			cropId = cropId,
			farmerId = farmer.farmerId
		)
	}
}
