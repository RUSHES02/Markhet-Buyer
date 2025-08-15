package enp.oneroot.marketplace.home.domain.modal

import android.content.Context
import android.util.Log
import enp.oneroot.marketplace.core.presentation.mapper.CropTransformer
import enp.oneroot.marketplace.core.presentation.modal.CropOverviewUi
import enp.oneroot.marketplace.home.presentation.modals.CropOptHolderUi
import enp.oneroot.marketplace.home.presentation.modals.MapMarkerUi
import enp.oneroot.marketplace.R

data class TenderCoconut(
	override val cropId: String,
	override val isReadyToHarvest: Boolean = false,
	override val variety: String? = null,
	override val farmer: Farmer,
	override val distance: Double = 0.0,
	override val score: Int = 0,
	override val isVerified: Boolean = false,
	override val isPremium: Boolean?,
	override val measure: String?,
	override val price: String?,
	override val quantity: Int?,
	override val cropReportedType: CropReportedType? = null,
	override val cropCoordinates: Coordinates? = null,

	val hasSpots: Boolean? = null,
	val isImageVarified: Boolean? = null,
	val ageOfTree: Int? = null,
	val chutePercentage: Int? = null,
	val generalHarvestCycleInDays: Int? = null,
	val heightOfTree: Int? = null,
	val images: List<String>? = emptyList<String>(),
	val lastHarvestDate: String? = null,
	val nextHarvestDate: String? = null,
	val numberOfNuts: Int? = null,
	val numberOfTrees: Int? = null,
	val nutsFromLastHarvest: Int? = null,
	val infoTags: List<String>? = emptyList<String>(),
): Crop(), CropTransformer {
	override fun setDistance(distance: Double): TenderCoconut = copy(distance = distance)
	
	override fun setScore(): TenderCoconut {
		val distanceScore = if (isReadyToHarvest && isVerified){
			(100 - (distance / 100 * 100).toInt())
		} else if (isReadyToHarvest && !isVerified){
			((100 - distance) / 4).toInt()
		} else {
			0
		}
//		val distanceScore = (100 - (distance / 100 * 100).toInt())
		Log.d("distanceScore", "${farmer.farmerName} || ${score} || ${distanceScore} || ${isReadyToHarvest} || ${isVerified}")
		return copy(
			score = ((if (distanceScore > 0) distanceScore else 0) + score)
		)
	}
	
	override fun toCropOverviewUi(context: Context): CropOverviewUi {
		return CropOverviewUi(
			name = extractName(),
			isVerified = isVerified,
			qty = if (numberOfNuts != null && numberOfNuts != 0) {
				"$numberOfNuts " + context.getString(R.string.nuts)
			} else if (numberOfTrees != null && numberOfTrees != 0)  {
				"$numberOfTrees " + context.getString(R.string.trees)
			} else {
				"--" + context.getString(R.string.trees)
			},
			subHeading = subHeadingList(variety),
			location = farmer.taluk,
			distance = "$distance km",
			info = infoTags,
			cropId = cropId
		)
	}
	
	override fun toCropHolderUi(context: Context): CropOptHolderUi {
		return CropOptHolderUi(
			readyToHarvest = isReadyToHarvest,
//			distress = numberOfNuts != null,
			crop = toCropOverviewUi(context),
			farmerId = farmer.farmerId
		)
	}
	
	override fun toMapMarkerUi(context: Context): MapMarkerUi {
		return MapMarkerUi(
			latitude = farmer.coordinates.latitude,
			longitude = farmer.coordinates.longitude,
			distance = "$distance km",
			qty = if (numberOfTrees != null) {
				"$numberOfTrees " + context.getString(R.string.trees)
			} else if (numberOfNuts != null) {
				"$numberOfNuts " + context.getString(R.string.nuts)
			} else {
				"--" + context.getString(R.string.trees)
			},
			cropId = cropId,
			farmerId = farmer.farmerId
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