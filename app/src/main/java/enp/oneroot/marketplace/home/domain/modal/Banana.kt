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

/**
 * Represents a Banana crop with detailed information.
 *
 * This data class encapsulates information about a specific banana crop,
 * including its growth characteristics, harvest status, farmer details,
 * geographical location, and various quality indicators. It also provides
 * methods to transform the banana data into different UI representations
 * and to calculate relevant scores.
 *
 * It inherits the `Crop` class and implements the `CropTransformer` interface.
 */
data class Banana(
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

    val cutCount: Int? = null,
    val cutType: String? = null,
    val generalHarvestCycleInDays: Int? = null,
    val numberOfTrees: Int? = null,
    val numberOfTreesRTH: Int? = null,
    val readyToHarvestDate: String? = null,
    val tarShape: String? = null,
    val tarWeight: Float? = null,
):Crop(), CropTransformer{
	
	/**
	 * Sets the distance of the Banana.
	 *
	 * This function creates a new Banana object with the specified distance, leaving the original Banana unchanged.
	 *
	 * @param distance The new distance value to set for the Banana.
	 * @return A new Banana object with the updated distance.
	 */
	override fun setDistance(distance: Double): Banana = copy(distance = distance)
	
	/**
	 * Sets the score of the crop which will help in the sorting of the crops in the list.
	 * Higher the score higher is the priority of the crop. The general score is send from
	 * the server based on various params, in the app the score is updated by adding the score
	 * of the distance.
	 * For banana the score is calculated as for 100km radius. The lesser the distance higher will
	 * be the score. The distance score will be only be assigned if the the distance is less than 100km.
	 * @return a new Banana object with the updated score.
	 */
	override fun setScore(): Banana {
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
	
	/**
	 * Transforms the Banana data into a CropOverviewUi object. The overview details of the banana
	 * to be shown in the ui
	 */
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
			images = if (isImageVarified) images else emptyList(),
			isPremium = isPremium,
			cropType = CropTypes.BANANA
		)
	}
	
	/**
	 * Transforms the Banana data into a CropOptHolderUi object. The holder details of the banana
	 * to be shown in the ui
	 */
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