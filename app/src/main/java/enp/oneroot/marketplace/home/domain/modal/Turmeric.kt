package enp.oneroot.marketplace.home.domain.modal

import android.content.Context
import enp.oneroot.marketplace.core.presentation.mapper.CropTransformer
import enp.oneroot.marketplace.core.presentation.modal.CropOverviewUi
import enp.oneroot.marketplace.home.presentation.modals.CropOptHolderUi
import enp.oneroot.marketplace.home.presentation.modals.MapMarkerUi

data class Turmeric(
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

	val bulbQuantity: Double? = null,
	val fingerQuantity: Double? = null,
	val totalQuantity: Double? = null,
	val images: List<String>? = null,
	val polishType: String? = null,
	val turmericType: String? = null,
	val region: String? = null,
	val generalHarvestCycleInDays: Int? = null,
	val readyToHarvestDate: String? = null,
	val infoTags: List<String>? = emptyList<String>(),
): Crop(), CropTransformer{
	override fun setDistance(distance: Double): Turmeric = copy(distance = distance)
	
	override fun setScore(): Turmeric {
		val distanceScore = if (isReadyToHarvest && isVerified){
			(100 - (distance / 100 * 100).toInt())
		} else if (isReadyToHarvest && !isVerified){
			((100 - distance) / 4).toInt()
		} else {
			0
		}
		return copy(
			score = ((if (distanceScore > 0) distanceScore else 0) + score)
		)
	}
	
	override fun toCropOverviewUi(context: Context): CropOverviewUi {
		return CropOverviewUi(
			name = extractName(),
			isVerified = isVerified,
			qty = getQty(),
			subHeading = subHeadingList(),
			location = farmer.village,
			distance = "$distance km",
			info = infoTags,
			cropId = cropId
		)
	}
	
	override fun toCropHolderUi(context: Context): CropOptHolderUi {
		return CropOptHolderUi(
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
			cropId = cropId,
			farmerId = farmer.farmerId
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
			(totalQuantity == null || totalQuantity == 0.0) -> { "-- Tonne" }
			(totalQuantity < 0.0) -> { "${totalQuantity * 100} Kg" }
			totalQuantity in 0.0..10.0 -> { "${totalQuantity} Quintal" }
			totalQuantity > 10 -> { "${totalQuantity / 10} Tonne" }
			else -> { "-- Tonne" }
		}
	}
}
