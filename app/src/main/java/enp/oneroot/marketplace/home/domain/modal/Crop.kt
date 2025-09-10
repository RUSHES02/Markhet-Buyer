package enp.oneroot.marketplace.home.domain.modal

import android.content.Context
import enp.oneroot.marketplace.core.presentation.mapper.CropTransformer
import enp.oneroot.marketplace.core.presentation.modal.CropOverviewUi
import enp.oneroot.marketplace.home.presentation.modals.CropOptHolderUi
import enp.oneroot.marketplace.home.presentation.modals.MapMarkerUi

sealed class Crop{
	abstract val cropId: String
	abstract val farmer: Farmer
	abstract val variety: String?
	abstract val isReadyToHarvest: Boolean
	abstract val nextHarvestDate: String?
	abstract val score: Int
	abstract val distance: Double
	abstract val isVerified: Boolean
	abstract val isPremium: Boolean?
	abstract val measure: String?
	abstract val price: Int?
	abstract val quantity: Float?
	abstract val cropReportedType: CropReportedType?
	abstract val cropCoordinates: Coordinates?
	abstract val createdAt: String?
	abstract val images: List<String>
	abstract val isImageVarified: Boolean
	abstract val infoTags: List<String>
	abstract fun setDistance(distance: Double): Crop
	abstract fun setScore(): Crop
}

fun Crop.toCropOverviewUi(context: Context): CropOverviewUi {
	if (this is CropTransformer) {
		return this.toCropOverviewUi(context)
	} else {
		throw UnsupportedOperationException("Transformation not implemented for ${this::class.simpleName}")
	}
}

fun Crop.toCropHolderUi(context: Context): CropOptHolderUi {
	if (this is CropTransformer) {
		return this.toCropHolderUi(context)
	} else {
		throw UnsupportedOperationException("Transformation not implemented for ${this::class.simpleName}")
	}
}

fun Crop.toMapMarkerUi(context: Context): MapMarkerUi {
	if (this is CropTransformer) {
		return this.toMapMarkerUi(context)
	} else {
		throw UnsupportedOperationException("Transformation not implemented for ${this::class.simpleName}")
	}
}