package enp.oneroot.marketplace.home.domain.modal

import android.content.Context
import android.util.Log
import enp.oneroot.marketplace.core.domain.CropTypes
import enp.oneroot.marketplace.core.presentation.mapper.CropTransformer
import enp.oneroot.marketplace.core.presentation.modal.CropOverviewUi
import enp.oneroot.marketplace.home.presentation.modals.CropOptHolderUi
import enp.oneroot.marketplace.home.presentation.modals.MapMarkerUi
import java.time.Instant
import java.time.temporal.ChronoUnit

data class TenderCoconut(
    override val cropId: String,
    override val isReadyToHarvest: Boolean = false,
    override val nextHarvestDate: String? = null,
    override val variety: String? = null,
    override val farmer: Farmer,
    override val distance: Double = 0.0,
    override val score: Int = 0,
    override val isVerified: Boolean = false,
    override val isPremium: Boolean?,
    override val measure: String?,
    override val price: Int?,
    override val quantity: Float?,
    override val cropReportedType: CropReportedType? = null,
    override val cropCoordinates: Coordinates? = null,
    override val createdAt: String?,
    override val images: List<String> = emptyList(),
    override val infoTags: List<String> = emptyList(),
    override val isImageVarified: Boolean = false,

    val hasSpots: Boolean? = null,
    val ageOfTree: Float? = null,
    val chutePercentage: Float? = null,
    val generalHarvestCycleInDays: Int? = null,
    val heightOfTree: Float? = null,
    val lastHarvestDate: String? = null,
    val numberOfNuts: Int? = null,
    val numberOfTrees: Int? = null,
    val nutsFromLastHarvest: Int? = null,
): Crop(), CropTransformer {
	override fun setDistance(distance: Double): TenderCoconut = copy(distance = distance)
	
	override fun setScore(): TenderCoconut {

		val distanceScore = when(cropReportedType){
            CropReportedType.MAYBE_READY -> 100 - (distance / 100 * 100).toInt()
            CropReportedType.PAKKA_READY -> ((100 - distance) / 4).toInt()
            CropReportedType.FARMER_REPORTED -> ((100 - distance) / 4).toInt()
            null -> 0
        }
//		val distanceScore = (100 - (distance / 100 * 100).toInt())
		Log.d("distanceScore", "${farmer.farmerName} || $score || $distanceScore || $isReadyToHarvest || $isVerified")
		return copy(
			score = ((if (distanceScore > 0) distanceScore else 0) + score)
		)
	}
	
	override fun toCropOverviewUi(context: Context): CropOverviewUi {
		return CropOverviewUi(
            name = extractName(),
            isVerified = isVerified,
            qty = "${quantity?.toInt() ?: "--"} ${measure ?: ""}",
            subHeading = subHeadingList(variety),
            location = "${farmer.village}, ${farmer.taluk}",
            distance = "$distance",
            info = infoTags,
            cropId = cropId,
            isNew = !isOlderThan7Days(createdAt!!),
            cropReportedType = if (isReadyToHarvest) cropReportedType else null,
            price = price,
//            images = if (isImageVarified) images else emptyList(),
            images = images,
			isPremium = isPremium,
            cropType = CropTypes.TENDER_COCONUT
        )
	}
	
	override fun toCropHolderUi(context: Context): CropOptHolderUi {
		return CropOptHolderUi(
			crop = toCropOverviewUi(context),
			farmerId = farmer.farmerId
		)
	}
	
	override fun toMapMarkerUi(context: Context): MapMarkerUi {
		return MapMarkerUi(
            latitude = farmer.actualCoordinates?.latitude ?: farmer.coordinates.latitude,
            longitude = farmer.actualCoordinates?.longitude ?: farmer.coordinates.longitude,
            distance = "$distance km",
            qty = "${quantity?.toInt() ?: "--"} ${measure ?: ""}",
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

	fun isOlderThan7Days(createdAt: String): Boolean {
		val parsedInstant = Instant.parse(createdAt) // Parses ISO-8601 format
		val now = Instant.now()
		val daysDiff = ChronoUnit.DAYS.between(parsedInstant, now)
		return daysDiff > 7
	}
}